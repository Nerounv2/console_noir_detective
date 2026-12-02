package ru.noir.model.entities;

import java.util.LinkedHashMap;
import java.util.Map;

public class NpcNotebookPage{
    private final int npcId;
    private final String npcName;
    private String abilityLine;
    private char mark; // изначально без метки, '+' - состыковка, '?' - несостыковка
    private final Map<Integer, String> questionsAboutOthers = new LinkedHashMap<>();

    public NpcNotebookPage(int npcId, String npcName) {
        this.npcId = npcId;
        this.npcName = npcName;
    }

    public int getNpcId() {
        return npcId;
    }
    public String getNpcName() {
        return npcName;
    }
    public void  setAbilityLine(String abilityLine) {
        if(this.abilityLine == null && abilityLine != null){
            this.abilityLine = abilityLine;
        }
    }

    public void applyMark(char mark){
        if(mark != '+' && mark != '?'){
            return;
        }

        if(this.mark == '?'){ //Если уже есть ? не затирать ее пометкой +
            return;
        }

        this.mark = mark;
    }

    public void recordQuestionAbout(int targetNpcId, String targetName, boolean confirmed){
        String answer = confirmed ? "Да, тут был " + targetName : "Нет, здесь " + targetName + " не видел";
        questionsAboutOthers.remove(targetNpcId);
        questionsAboutOthers.put(targetNpcId, targetName + ": " + answer);
    }

    public String formatPage(){
        StringBuilder sb = new StringBuilder();
        sb.append(npcName);
        if(abilityLine != null){
            sb.append(": ").append(abilityLine);
            if(mark != 0){
                sb.append(" ").append(mark);
            }
        }

        if(!questionsAboutOthers.isEmpty()){
            sb.append("\n   вопрос про: ");
            questionsAboutOthers.forEach((t, q) -> {sb.append("\n    ").append(t).append(": ").append(q);});
        }

        return sb.toString();
    }
}
