package com.kir1llklabs.jcalc.formula.registry;

import java.util.ArrayList;
import java.util.HashMap;

public class CollisionDataSaver {

    public HashMap<String,String> collisionHistory;
    public ArrayList<String> stack;

    public String originFormulaName;

    public CollisionDataSaver(){
        collisionHistory = new HashMap<>();
        stack = new ArrayList<>();
        originFormulaName=null;
    }

    public Boolean hasCollision(String name){
        return collisionHistory.containsKey(name);
    }
    
}
