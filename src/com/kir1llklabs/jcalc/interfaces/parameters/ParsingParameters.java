package com.kir1llklabs.jcalc.interfaces.parameters;

import java.util.function.Function;

import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;


public class ParsingParameters {
    public Function<String,AbstractNumber> onNumberParse;

    public ParsingParameters(){
        this.onNumberParse= (String text)->{
            return AbstractNumber.valueOf(text);
        };
    }
}
