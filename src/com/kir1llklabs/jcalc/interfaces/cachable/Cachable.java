package com.kir1llklabs.jcalc.interfaces.cachable;

import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

public interface Cachable {
    public AbstractNumber getNumber();

    public void clearCachedNumber();
}
