package ru.noir.model.entities;

import ru.noir.model.Item.Item;
import ru.noir.model.city.Location;

import java.util.Objects;

public class NPC {
    private final int id;
    private final String name;
    private NPCRole role;
    private final boolean isHost;            // Хозяин локации или нет
    private int actualLocationId;     // Где реально был нпс в момент преступления
    private int claimedLocationId;    // То что нпс говорит при разговоре
    private String alibiText;                //
    private boolean isKiller;
    private boolean isVictim;
    private Item rewardClue;       // Улика, которую может отдать

    //Builder
    private NPC(Builder builder) {
        this.id = builder.id;
        this.name =  builder.name;
        this.role =  builder.role;
        this.isHost =  builder.isHost;
        this.actualLocationId = builder.actualLocationId;
        this.claimedLocationId =  builder.claimedLocationId;
        this.alibiText = builder.alibiText;
        this.isKiller =  builder.isKiller;
        this.isVictim =  builder.isVictim;
        this.rewardClue =  builder.rewardClue;
    }

    public static final class Builder{
        private final int id;
        private final String name;

        private NPCRole role;
        private boolean isHost;
        private int actualLocationId;
        private int claimedLocationId;
        private String alibiText;
        private boolean isKiller;
        private boolean isVictim;
        private Item rewardClue;

        public Builder(int id, String name) {
                                //только из пробелов или невидимых символов
            if(name == null || name.isBlank()){
                throw new IllegalArgumentException("Имя не может быть null или невидимым");
            }

            this.id = id;
            this.name = name;
        }

        public Builder role(NPCRole role){
            this.role = role;
            return this;
        }

        public Builder isHost(boolean isHost){
            this.isHost = isHost;
            return this;
        }

        public Builder claimedLocationId(int claimedLocationId){
            this.claimedLocationId = claimedLocationId;
            return this;
        }

        public Builder actualLocationId(int actualLocationId){
            this.actualLocationId = actualLocationId;
            return this;
        }

        public Builder alibiText(String alibiText){
            this.alibiText = alibiText;
            return this;
        }

        public Builder isKiller(boolean isKiller){
            this.isKiller = isKiller;
            return this;
        }

        public Builder isVictim(boolean isVictim){
            this.isVictim = isVictim;
            return this;
        }

        public Builder rewardClue(Item rewardClue){
            this.rewardClue = rewardClue;
            return this;
        }

        public NPC build(){
            if(isKiller && isVictim){
                throw new IllegalArgumentException("Самоубийство не проработано)");
            }

            if(this.alibiText == null && this.role != null){
                this.alibiText = this.role.getAlibi();
            }

            return new NPC(this);
        }
    }

    public void setActualLocationId(int actualLocationId){
        this.actualLocationId = actualLocationId;
    }

    public void setClaimedLocationId(int claimedLocationId){
        this.claimedLocationId = claimedLocationId;
    }

    public void setAlibiText( String alibiText ) {
        this.alibiText = alibiText;
    }

    public void setKiller( boolean killer ) {
        isKiller = killer;
    }

    public void setRole(NPCRole role){
        this.role = role;
    }

    public void setRewardClue(Item rewardClue) {
        this.rewardClue = rewardClue;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public NPCRole getRole() {
        return role;
    }

    public boolean isHost() {
        return isHost;
    }

    public int getActualLocationId() {
        return actualLocationId;
    }

    public int getClaimedLocationId() {
        return claimedLocationId;
    }

    public String getAlibiText() {
        return alibiText;
    }

    public boolean isKiller() {
        return isKiller;
    }

    public Item getRewardClue() {
        return rewardClue;
    }

    public boolean isVictim() {
        return isVictim;
    }

    public void setVictim( boolean victim ) {
        isVictim = victim;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof NPC)) return false;
        return id == ((NPC) o).getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "NPC {" +
                "id=" + id +
                ", имя=" + name +
                ", role=" + role +
                ", ActualLocationId= " + actualLocationId +
                ", ClaimedLocationId= " + claimedLocationId +
                "}";

    }
}
