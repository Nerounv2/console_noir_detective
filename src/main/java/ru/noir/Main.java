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
            System.out.println("Жертва: " + newCrimeCase.getVictim() + " ");
            System.out.println("Локация преступления: " + newCrimeCase.getMurderyLocation().getName());
            System.out.println("Убийца: " + newCrimeCase.getKiller());

            // 4. Выводим результаты расследования
            System.out.println("\n[Сгенерированное дело]");



            System.out.println("Выполнение какого-то действия (130 минут)");
            timeManager.changeTimeLeftInMinutes(130);
            System.out.println(timeManager);

            System.out.println("Разговор с NPC");
            Scanner sc = new Scanner(System.in);

            System.out.println("Введите id жителя у которого будем спрашивать: ");
            int id_npc = sc.nextInt();

            System.out.println(newCrimeCase.getSuspectByID(id_npc));

            System.out.print("Введите id подозреваемого для разговора: ");
            int id_suspect = sc.nextInt();
            System.out.println(newCrimeCase.getSuspectByID(id_suspect));



            sc.close();


            if(id_suspect <= newCrimeCase.getSuspects().size()){
                Detective detective = new Detective(1, 1);

                NPCDialogScript talk = new NPCDialogScript();

                System.out.println(talk.talk(newCrimeCase.getSuspectByID(id_suspect), detective));

                System.out.println("Разговор с барменом насчет человека с id " + id_suspect);
//              Проверка просто на клуб потому что только там пока что есть постоянный нпс
                talk.askNpcAboutOtherNpc(
                        newCrimeCase.getSuspectByID(id_npc),
                        newCrimeCase.getSuspectByID(id_suspect),
                        newCrimeCase.getLocationById( newCrimeCase.getSuspectByID(id_npc).getClaimedLocationId()),
                        newCrimeCase.getCityMap(),
                        detective);


                System.out.println(detective.formaNotebook());
            }




        } catch (Exception e) {
            System.err.println("Ошибка при генерации дела: " + e.getMessage());
        }


    }
}