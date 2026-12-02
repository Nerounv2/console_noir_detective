package ru.noir.model.entities;

import ru.noir.model.city.LocationEnum;
import ru.noir.model.investigation.Clue;

import java.util.*;

public class Detective {
    public int x, y;
    private final Map<Integer, NpcNotebookPage> pagesByNpcId = new LinkedHashMap<>();



    public Detective(int x, int y){
            this.x = x;
            this.y = y;
    }

    public void move(int dx,int dy){
        this.x += dx;
        this.y += dy;
    }

    public NpcNotebookPage getOrCreatePage(int npcId, String npcName){
        NpcNotebookPage page = pagesByNpcId.get(npcId);
        if(page == null){
            page = new NpcNotebookPage(npcId, npcName);
            pagesByNpcId.put(npcId, page);
        }
        return page;
    }

    public NpcNotebookPage getPage(int npcId){
        return pagesByNpcId.get(npcId);
    }

    public Map<Integer, NpcNotebookPage> getPagesByNpcId(){
        return pagesByNpcId;
    }


    public String formaNotebook(){
        if(pagesByNpcId.isEmpty()){
            return "Записей нет";
        }

        StringBuilder sb = new StringBuilder();
        for(NpcNotebookPage page : pagesByNpcId.values()){
            sb.append(page.formatPage()).append("\n\n");
        }

        return sb.toString().trim();
    }
}