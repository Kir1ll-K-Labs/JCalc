package com.kir1llklabs.jcalc.formula.registry;

public class FormulaCollisionNode {
    private String formulaName;
    public FormulaCollisionNode(String formulaName){
        this.formulaName=formulaName;
    }
    public String getFormulaName(){
        return this.formulaName;
    }
}
