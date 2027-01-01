package com.kir1llklabs.jcalc.formula.registry;

import java.util.ArrayList;

public class FormulaCollisionInfoBuilder {

    private ArrayList<FormulaCollisionNode> nodes;

    private String originFormulaName=null;

    public FormulaCollisionInfoBuilder setOriginFormulaName(String name){
        this.originFormulaName=name;
        return this;
    }

    public String getOriginFormulaName(){
        return this.originFormulaName;
    }

    public FormulaCollisionInfoBuilder(){
        this.nodes=new ArrayList<>();
    }

    public FormulaCollisionInfoBuilder addNode(FormulaCollisionNode node){
        this.nodes.add(node);
        return this;
    }

    public ArrayList<FormulaCollisionNode> getNodes(){
        return this.nodes;
    }


    public FormulaCollisionInfo build(){
        FormulaCollisionInfo formulaCollisionInfo = new FormulaCollisionInfo(this);
        return formulaCollisionInfo;
    }
}
