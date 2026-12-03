package ru.noir.model.investigation;

import ru.noir.engine.CrimeGenerator;
import ru.noir.model.city.CityMap;
import ru.noir.model.city.Location;
import ru.noir.model.city.LocationEnum;
import ru.noir.model.entities.NPC;
import ru.noir.model.entities.NPCRole;
import ru.noir.model.entities.ResourceLoader;

import java.io.IOException;
import java.util.*;

//Возвращает готовое дело с участниками, локацией и списком подозреваемых

public class CrimeCase {

    private final CityMap cityMap = new CityMap();
    private final Location murderyLocation;
    private final NPC killer;
    private final NPC victim;

    public CrimeCase(int suspectsCount, int locationsCount)  throws IOException {

        if(suspectsCount < 4){
            throw new IllegalArgumentException("Недостаточное кол-во подозреваемых");
        }

        if(locationsCount < 4){
            throw new IllegalArgumentException("Недостаточное кол-во локаций");
        }

        Random random = new Random();

        ResourceLoader namesData = new ResourceLoader();

        List<String> names = namesData.getNames();
        List<String> surnames = namesData.getSurnames();


//      Добавление локации бара и назначение бармена в локацию
        this.cityMap.addLocation(
                new Location.Builder(0, 1, 1)
                        .fromPreset(LocationEnum.BLUE_BIRD_BAR)
                        .build()
        );


//      Вместо двух списков suspects и locations теперь будет класс CityMap

        this.cityMap.addNPC(
                new NPC.Builder(
                        0,  (names.get(random.nextInt(names.size())) + " " + surnames.get(random.nextInt(surnames.size()))))
                        .role(NPCRole.BARTENDER)
                        .isHost(true)
                        .claimedLocationId(0)
                        .actualLocationId(0)
                        .build());

        this.cityMap.getLocationById(0).setPermanentResident(this.cityMap.getNPCById(0));


        List<NPCRole> roleDeck = new ArrayList<>(List.of(NPCRole.values()));
        roleDeck.remove(NPCRole.BARTENDER);
        Collections.shuffle(roleDeck, random);
        int index = 0;


//      Создание списка рандомных NPC
        for(int i = 1; i <= suspectsCount; i++) {
            if(roleDeck.isEmpty()){
                roleDeck.addAll(List.of(NPCRole.values()));
                Collections.shuffle(roleDeck, random);
            }

            NPCRole randomRole =  roleDeck.removeLast();

            this.cityMap.addNPC(
                    new NPC.Builder(
                            i, (names.get(random.nextInt(names.size())) + " " + surnames.get(random.nextInt(surnames.size()))))
                            .role(randomRole)
                    .build()
            );
        }

//      Мапа для подсчета кол-ва одинаковых локаций, если их больше чем енамов
        Map<LocationEnum, Integer> typeCounter = new EnumMap<>(LocationEnum.class);
        typeCounter.put(LocationEnum.BLUE_BIRD_BAR, 1);

//      Список локаций чтобы сначала заполнять уникальными
        List<LocationEnum> deck = new ArrayList<>(Arrays.asList(LocationEnum.values()));
        deck.remove(LocationEnum.BLUE_BIRD_BAR);
        Collections.shuffle(deck, random);

        for(int i = 1; i <= locationsCount; i++){

//          Если уникальные закончились заполняем повторными локациями
            if(deck.isEmpty()){
                deck.addAll(List.of(LocationEnum.values()));
                Collections.shuffle(deck, random);
            }

            LocationEnum location = deck.removeLast();
            int countForPresets = typeCounter.merge(location, 1, Integer::sum);

            String locationName = countForPresets > 1
                    ? location.getName() + " #" + countForPresets
                    : location.getName();

            this.cityMap.addLocation(new Location.Builder(i, i, 0)
                            .fromPreset(location)
                            .name(locationName)
                            .build());
        }

//      Запуск генератора дела

        CrimeGenerator generator = new CrimeGenerator(this.cityMap);


        this.murderyLocation = generator.getMurderLocation();
        this.killer = generator.getKiller();
        this.victim = generator.getVictim();

        this.cityMap.distibuteNpcs();


    }




    public CityMap getCityMap() { return cityMap; }

    public List<NPC> getSuspects(){
        return this.cityMap.getNPCs();
    }

    public NPC getSuspectByID(int suspectID){
        return this.cityMap.getNPCById(suspectID);
    }

    public List<Location> getLocations(){
        return this.cityMap.getLocations();
    }

    public Location getLocationById(int locationID){
        return this.cityMap.getLocationById(locationID);
    }

    public NPC getKiller() {
        return killer;
    }

    public Location getMurderyLocation() {
        return murderyLocation;
    }


    public NPC getVictim() {
        return victim;
    }

}



