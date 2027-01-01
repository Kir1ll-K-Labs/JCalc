package com.kir1llklabs.jcalc.exceptions.formula;

import com.kir1llklabs.jcalc.exceptions.JCalcException;
import com.kir1llklabs.jcalc.formula.registry.FormulaCollisionInfo;

public class FormulaCollisionException extends JCalcException {
    private FormulaCollisionInfo formulaCollisionInfo=null;

    public FormulaCollisionException(String message) {
        super(message);
    }

    public FormulaCollisionInfo getCollisionInfo(){
        return this.formulaCollisionInfo;
    }

    public FormulaCollisionException setCollisionInfo(FormulaCollisionInfo formulaCollisionInfo){
        this.formulaCollisionInfo=formulaCollisionInfo;
        return this;
    }
    
}
