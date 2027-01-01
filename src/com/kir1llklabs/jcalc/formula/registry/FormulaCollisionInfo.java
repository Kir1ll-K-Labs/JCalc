package com.kir1llklabs.jcalc.formula.registry;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.exceptions.formula.FormulaCollisionWalkException;

public class FormulaCollisionInfo {
    private ArrayList<FormulaCollisionNode> nodes;
    private String originFormulaName=null;
    FormulaCollisionInfo(FormulaCollisionInfoBuilder builder){
        this.nodes=builder.getNodes();
        this.originFormulaName=builder.getOriginFormulaName();
    }

    public ArrayList<FormulaCollisionNode> getNodes(){
        return this.nodes;
    }

    public String getOriginFormulaName(){
        return this.originFormulaName;
    }

    public void walk(Consumer<FormulaCollisionNode> consumer){
        for (FormulaCollisionNode node:nodes){
            try {
                consumer.accept(node);
            }catch (RuntimeException exception){
                FormulaCollisionWalkException formulaCollisionWalkException =  new FormulaCollisionWalkException(exception.getMessage());
                formulaCollisionWalkException.setInnerException(exception);
                throw formulaCollisionWalkException;
            }
        }
    }
}
