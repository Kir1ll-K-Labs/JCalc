package com.kir1llklabs.jcalc.interfaces.tree;

import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;

public interface NodeInterface {
    public AbstractNumber eval(EvaluatingParameters parameters);
}
