package ru.noir;

import ru.noir.dialogue_system.NPCDialogScript;
import ru.noir.engine.TimeManager;
import ru.noir.model.city.Location;
import ru.noir.model.entities.Detective;
import ru.noir.model.entities.NPC;
import ru.noir.model.investigation.CrimeCase;

import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        CrimeCase newCrimeCase = new CrimeCase(10, 5);



        System.out.println("Начало дела:");

        TimeManager timeManager = new TimeManager();
        System.out.println(timeManager);

        System.out.println("=== ИНИЦИАЛИЗАЦИЯ ДЕЛА ===");

        try {
            System.out.println("список подозреваемых");
            for(NPC npc : newCrimeCase.getSuspects()){
                System.out.println("id: " + npc.getId()+ "; " + npc.getRole().getTitle() + "; "+ npc.getName() + ": " + npc.getAlibiText());
            }

            System.out.println("Длинна списка подозреваемых: " + newCrimeCase.getSuspects().size());

            System.out.println("----------------------------------------------");
            System.out.println("Карта города:");
            for(Location l : newCrimeCase.getLocations()){
                System.out.println("id: " + l.getId() + "; " + l.getName() + "; " + l.getPermanentResident() + "\n Посетители: " + l.getVisitors());
            }
            System.out.println("Жертва: " + newCrimeCase.getVictim());
            System.out.println("Локация преступления: " + newCrimeCase.getMurderyLocation().getName());
            System.out.println("Убийца: " + newCrimeCase.getKiller());

            // 4. Выводим результаты расследования
            System.out.println("\n[Сгенерированное дело]");



            System.out.println("Выполнение какого-то действия (130 минут)");
            timeManager.changeTimeLeftInMinutes(1000);
            System.out.println(timeManager);

            System.out.println("Разговор с NPC");
            Scanner sc = new Scanner(System.in);


            System.out.print("Введите id подозреваемого для разговора: ");
            int id = sc.nextInt();
            sc.close();

            if(id <= newCrimeCase.getSuspects().size()){
                Detective detective = new Detective(1, 1);

                NPCDialogScript talk = new NPCDialogScript();

                System.out.println(talk.talk(newCrimeCase.getSuspects().get(id), detective));

                System.out.println("Разговор с барменом насчет человека с id " + id);
//              Проверка просто на клуб потому что только там пока что есть постоянный нпс
                talk.askNpcAboutOtherNpc(
                        newCrimeCase.getSuspectByID(0),
                        newCrimeCase.getSuspectByID(id),
                        newCrimeCase.getLocationById(0),
                        newCrimeCase.getCityMap(),
                        detective);


                System.out.println(detective.formaNotebook());
            }




        } catch (Exception e) {
            System.err.println("Ошибка при генерации дела: " + e.getMessage());
        }


    }
}