package com.kir1llklabs.jcalc.exceptions.vars;

import com.kir1llklabs.jcalc.exceptions.JCalcException;

public class VarNotFoundException extends JCalcException {

    public VarNotFoundException(String message) {
        super(message);
    }
    
}
