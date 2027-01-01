package com.kir1llklabs.jcalc.exceptions.formula;

import com.kir1llklabs.jcalc.exceptions.JCalcException;

public class FormulaCollisionWalkException extends JCalcException{

    private RuntimeException innerException=null;


    public FormulaCollisionWalkException setInnerException(RuntimeException exception){
        this.innerException=exception;
        return this;
    }

    public RuntimeException getInnerException(){
        return this.innerException;
    }
    public FormulaCollisionWalkException(String message) {
        super(message);
    }
}
