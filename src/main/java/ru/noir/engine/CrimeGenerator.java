package ru.noir.engine;

import ru.noir.model.city.CityMap;
import ru.noir.model.city.Location;
import ru.noir.model.entities.NPC;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class CrimeGenerator{
    private final NPC killer;
    private final NPC victim;
    private final Location murderLocation;


    public CrimeGenerator (CityMap cityMap){

        Random random = new Random();

        List<NPC> suspectsList = cityMap.getNPCs();
        Collections.shuffle(suspectsList, random);
        List<Location> locationsList = cityMap.getLocations();


        if(suspectsList.isEmpty() || locationsList.isEmpty()){
            throw new IllegalArgumentException("Списки не должны быть пустыми!");
        }

        if (suspectsList.size() < 2) {
            throw new IllegalArgumentException("Нужно минимум 2 NPC для выбора убийцы и жертвы!");
        }


        this.killer = suspectsList.stream()
                .filter(s -> !s.isKiller())
                .findAny()
                .orElse(null);

        this.killer.setKiller(true);



        this.victim = suspectsList.stream()
                .filter(s -> !s.isKiller())
                .findAny()
                .orElse(null);


        this.victim.setVictim(true);
        cityMap.removeNPC(this.victim);

        for(Location location : locationsList){
            location.removeNPC(this.victim);
        }


//        тут всегда выбирался один и тот же вариант
//        Location fakeLocation = locationsList.stream()
//                .findAny()
//                .orElse(null);
//
        Location fakeLocation = locationsList.isEmpty()
                ? null
                : locationsList.get(ThreadLocalRandom.current().nextInt(locationsList.size()));

        List<Location> availableLocations = locationsList.stream()
                .filter(loc -> !loc.equals(fakeLocation))
                .toList();

        this.murderLocation = availableLocations.isEmpty()
                ? null
                : availableLocations.get(ThreadLocalRandom.current().nextInt(availableLocations.size()));



//      Создание локации преступления
//        this.murderLocation = locationsList.stream()
//                .filter(l -> !fakeLocation.equals(l))
//                .findAny()
//                .orElse(null);


        cityMap.getNPCById(this.killer.getId()).setKiller(true);
        cityMap.getNPCById(this.killer.getId()).setActualLocationId(this.murderLocation.getId());
        cityMap.getNPCById(this.killer.getId()).setClaimedLocationId(fakeLocation.getId());;
        cityMap.getNPCById(this.killer.getId()).setAlibiText("Я был в " + fakeLocation.getName() + ". Меня там все видели.");
    }

    public NPC getKiller(){
        return this.killer;
    }

    public NPC getVictim(){
        return this.victim;
    }

    public Location getMurderLocation() {
        return this.murderLocation;
    }

    @Override
    public String toString() {
        return "Убийца: " + killer.getName() + "; Жертва: " + victim.getName() + "; Локация: " + murderLocation.getName();
    }
}
