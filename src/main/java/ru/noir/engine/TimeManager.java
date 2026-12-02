package ru.noir.engine;

import java.time.Duration;
import java.time.LocalTime;

//Полное управление временем
public class TimeManager {

    private LocalTime currentTime = LocalTime.of(9, 0);
    private Duration timeLeft = Duration.ofHours(48);
    private int currentDay = 1;

    public Duration getTimeLeft() {
        return timeLeft;
    }

    public int  getCurrentDay() {
        return currentDay;
    }

    public Duration getCurrentTime() {
        return timeLeft;
    }

    public long getTimeLeftMinutes() {
        return timeLeft.isNegative() ? 0L : timeLeft.toMinutes();
    }

    private void switchDay(){
        this.currentDay++;
    }

    public boolean isTimeOut(){
        return this.timeLeft.isZero() || this.timeLeft.isNegative();
    }

    public void changeTimeLeftInMinutes(int minutes){
        if(minutes < 0){
            throw new IllegalArgumentException("Время не должно быть отрицательным: " + minutes);
        }

        Duration duration = Duration.ofMinutes(minutes);
        long totalMinutesInCurrentDay = currentTime.getHour() * 60L + currentTime.getMinute() + duration.toMinutes();
        long daysPassed = totalMinutesInCurrentDay/(24L * 60L);

        for(long i = 0; i < daysPassed; i++){
            switchDay();
        }

        this.consumeMinutes(minutes);
        currentTime = currentTime.plus(duration);
    }

    public void consumeMinutes(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Minutes must be non-negative: " + minutes);
        }
        this.timeLeft = this.timeLeft.minus(Duration.ofMinutes(minutes));
    }



    @Override
    public String toString() {
        Duration safeLeft = this.timeLeft.isNegative() ? Duration.ZERO : this.timeLeft;
        long hoursLeft = safeLeft.toHours();
        long minutesLeft = safeLeft.minusHours(hoursLeft).toMinutes();
        return "День: " + this.currentDay + " "
                + String.format("%02d:%02d", this.currentTime.getHour(), this.currentTime.getMinute())
                + " Осталось времени: " + String.format("%02d:%02d", hoursLeft, minutesLeft);
    }
}
