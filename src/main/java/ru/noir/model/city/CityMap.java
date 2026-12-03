package ru.noir.model.city;

import ru.noir.model.entities.NPC;
import ru.noir.model.entities.NPCRole;

import java.util.*;

/**
 * Объект в котором хранятся 2 LinkedHashMap:
 * 1 - locationsById,
 * 2 - NPCsById
 */
public class CityMap {
    private final Map<Integer, Location> locationsById = new LinkedHashMap<>();
    private final Map<Integer, NPC>  npcsById = new LinkedHashMap<>();

    public void addLocation(Location location) {
        Objects.requireNonNull(location, "Локация не должна быть null");

        locationsById.put(location.getId(), location);
    }

    public void addNPC(NPC npc) {
        Objects.requireNonNull(npc, "NPC не должен быть null");
        npcsById.put(npc.getId(), npc);
    }

    public void removeNPC(int id) {
        npcsById.remove(id);
    }

    public void removeNPC(NPC npc) {
        if (npc == null) {
            return;
        }
        removeNPC(npc.getId());
    }



    public Location getLocationById(int id) {
        Location location = null;

        for(Location l : locationsById.values()){
            if(l.getId() == id){
                location = l;
                break;
            }
        }
        return location;
    }
    public NPC getNPCById(int id) {

        NPC npc = null;

        for(NPC n : npcsById.values()){
            if(n.getId() == id){
                npc = n;
                break;
            }
        }

        return npc;
    }

    public List<Location> getLocations() {
        return new ArrayList<>(locationsById.values());
    }

    public List<NPC> getNPCs() {
        return new ArrayList<>(npcsById.values());
    }

    public List<NPC> findNPCsByRole(NPCRole role){
        List<NPC> result = new ArrayList<>();

        for(NPC npc : npcsById.values()){
            if(npc.getRole() == role){
                result.add(npc);
            }
        }

        return result;
    }

//  Распределение NPC по локациям
    public void distibuteNpcs(){
        List<Location> allLocations= getLocations();
        if(allLocations.isEmpty()){
            return;
        }

//      Сэт уже проверенных NPC
        Set<Integer> assignedNpcsIds = new HashSet<>();
//      Подготовка объекта убийцы
        NPC killer = null;

        for(NPC npc : npcsById.values()){
            if(npc.isKiller()){
                killer = npc;
                assignedNpcsIds.add(npc.getId());
                break;
            }
        }

        for(Location l : allLocations){
            NPCRole role = l.getPermanentResidentRole();

            if(role == null){
                continue;
            }

            List<NPC> npcs = findNPCsByRole(role);
            for(NPC candidate : npcs){
                if(assignedNpcsIds.contains(candidate.getId())){
                    continue;
                }

                l.setPermanentResident(candidate);
                candidate.setActualLocationId(l.getId());
                candidate.setClaimedLocationId(l.getId());
                candidate.setAlibiText("Я был тут - в <<" + l.getName() + ">>.");
                assignedNpcsIds.add(candidate.getId());
                break;
            }
        }

        List<NPC> remainingVisitors = new ArrayList<>();
        for(NPC npc : npcsById.values()){
            if(!assignedNpcsIds.contains(npc.getId())){
                remainingVisitors.add(npc);
            }
        }

        for(int i = 0; i < remainingVisitors.size(); i++){
            NPC visitor = remainingVisitors.get(i);
            Location targetLocation = allLocations.get(i % allLocations.size()); //i % allLocations.size() — распределение по кругу (round-robin),
                                                                                 // т.е. если локаций 4, а NPC 7, то случайно 0, 1, 2, 3, 0, 1, 2

            targetLocation.addNPC(visitor);
            visitor.setClaimedLocationId(targetLocation.getId());
            visitor.setActualLocationId(targetLocation.getId());

            visitor.setAlibiText("В то время я был в <<" + targetLocation.getName() + ">>.");

            assignedNpcsIds.add(visitor.getId());
        }

        if (killer != null) {
            Location killerLocation = allLocations.get(killer.getClaimedLocationId());
            killerLocation.addNPC(killer);
        }


    }
}

