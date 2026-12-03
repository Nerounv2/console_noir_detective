package ru.noir.model.city;

import ru.noir.model.Item.Item;
import ru.noir.model.entities.NPC;
import ru.noir.model.entities.NPCRole;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Location {
    private final int id;
    private final String name;
    private final LocationType type;
    private final String description;
    private final int x;
    private final int y;
    private NPC permanentResident;
    private NPCRole permanentResidentRole;
    private final List<NPC> visitors;
    private Item hiddenClue;
    private boolean isSearched;

    private Location(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;
        this.description = builder.description;
        this.permanentResidentRole = builder.permanentResidentRole;
        this.x = builder.x;
        this.y = builder.y;
        this.permanentResident = builder.permanentResident;
        this.visitors =  new ArrayList<>(builder.visitors);
        this.hiddenClue = builder.hiddenClue;
        this.isSearched = builder.isSearched;
    }

    public static final class Builder {
        private final int id;
        private final int  x;
        private final int y;

        private String name;
        private LocationType type;
        private String description;
        private NPC permanentResident;
        private NPCRole permanentResidentRole;  //!!!!!!??????????!!!!!!!!!!!
        private final List<NPC> visitors = new ArrayList<>();
        private Item hiddenClue;
        private boolean isSearched;
        public Builder(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
        }

        public Builder fromPreset(LocationEnum preset) {
            Objects.requireNonNull(preset, "LocationEnum cannot be null");

            this.name = preset.getName();
            this.type = preset.getType();
            this.description = preset.getDescription();
            this.permanentResidentRole = preset.getNPCRole();
            applyNPCRole();
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder type(LocationType type) {
            this.type = type;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder permanentResident(NPC permanentResident) {
            this.permanentResident = permanentResident;
            applyNPCRole();
            return this;
        }



        private void applyNPCRole() {   //!!!!!!??????????!!!!!!!!!!!
            if(permanentResidentRole != null && permanentResident != null) {
                permanentResident.setRole(permanentResidentRole); //!!!!!!??????????!!!!!!!!!!!
            }
        }

        public Builder visitors(List<NPC> visitors) {
            this.visitors.addAll(visitors);
            return this;
        }

        public Builder hiddenClue(Item hiddenClue) {
            this.hiddenClue = hiddenClue;
            return this;
        }

        public Builder isSearched(boolean isSearched) {
            this.isSearched = isSearched;
            return this;
        }

        public Location build() {
            if(name == null || type == null || description == null) {
                throw new IllegalArgumentException("Name, type and description cannot be null");
            }

            return new Location(this);
        }

    }

//    Поиск улики
    public Item searchLocation() {
        if (!isSearched) {
            isSearched = true;
            Item clue = hiddenClue;
            hiddenClue = null;
            return clue;
        }
        return null;
    }

    public void setPermanentResident(NPC permanentResident) {
        this.permanentResident = permanentResident;
    }

    public void removeNPC(NPC npc){
        if(npc == null) return;

        if(npc.equals(this.permanentResident)) this.permanentResident = null;

        this.visitors.remove(npc);
    }

    public void addNPC(NPC npc){
        if(npc == null) return;
        if(npc.equals(this.permanentResident)) return;
        this.visitors.add(npc);
    }



    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }

    public LocationType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public NPC getPermanentResident() {
        return permanentResident;
    }

    public NPCRole getPermanentResidentRole() {
        return permanentResidentRole;
    }

    public List<NPC> getVisitors() {
        return visitors;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Location)) return false;
        return id == ((Location) o).getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


    public boolean isSearched() {
        return isSearched;
    }

    public void setHiddenClue(Item hiddenClue) {
        this.hiddenClue = hiddenClue;
    }
}
