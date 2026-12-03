package ru.noir.dialogue_system;

import ru.noir.model.Item.Item;
import ru.noir.model.city.CityMap;
import ru.noir.model.city.Location;
import ru.noir.model.entities.Detective;
import ru.noir.model.entities.DialogResult;
import ru.noir.model.entities.NPC;
import ru.noir.model.entities.NpcNotebookPage;

public class NPCDialogScript {

    public DialogResult talk(NPC npc, Detective detective){
        String greeting = npc.getName() + ": Приветствую. Чем могу помочь?";
        String alibi = npc.getAlibiText();

        NpcNotebookPage page = detective.getOrCreatePage(npc.getId(), npc.getName());
        page.setAbilityLine(alibi);

        Item clue = npc.getRewardClue();
        String message = greeting + "\n" + npc.getName() + ": " + alibi;
        if(clue != null){
            message += "\n [Найдена улика: ]" + clue.name() + "}";
        }

        return new DialogResult(message, false, clue);
    }

    public DialogResult askNpcAboutOtherNpc(
            NPC resident,
            NPC targetNPC,
            Location location,
            CityMap cityMap,
            Detective detective)
    {
        boolean wasActuallyHere = wasNpcActuallyAtLocation(targetNPC, location,  cityMap);

        NpcNotebookPage residentPage = detective.getOrCreatePage(resident.getId(), resident.getName());
        residentPage.setAbilityLine(resident.getAlibiText());
        residentPage.recordQuestionAbout(targetNPC.getId(), targetNPC.getName(), wasActuallyHere);

        NpcNotebookPage targetPage =  detective.getOrCreatePage(targetNPC.getId(), targetNPC.getName());
        targetPage.setAbilityLine(resident.getAlibiText());

        if(wasActuallyHere){
            targetPage.applyMark('+');
            String reply = resident.getName() + ": Да, " + targetNPC.getName() + " тут был";
            return new DialogResult(reply, false, null);
        } else {
            targetPage.applyMark('?');
            String reply = resident.getName() + ": Нет, " + targetNPC.getName() + " тут не был";
            return new DialogResult(reply, true, null);
        }
    }

    private Item takeRewardClue(NPC npc) {
        Item clue = npc.getRewardClue();
        if (clue == null) {
            return null;
        }
        npc.setRewardClue(null);
        return clue;
    }

    private boolean wasNpcActuallyAtLocation(NPC npc, Location location, CityMap cityMap){
        if(npc == null || location == null || cityMap == null){
            return false;
        }

        if(cityMap.getNPCById(npc.getId()) == null){
            return false;
        }

        if(npc.equals(location.getPermanentResident())){
            return true;
        }

        return cityMap.getLocationById(npc.getActualLocationId()).equals(location);
//        return location.getVisitors() != null && location.getVisitors().contains(npc);
    }
}
