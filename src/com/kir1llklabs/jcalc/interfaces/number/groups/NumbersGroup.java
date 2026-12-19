package com.kir1llklabs.jcalc.interfaces.number.groups;

import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

public interface NumbersGroup {
    void addNumber(AbstractNumber number);

    Integer size();

    AbstractNumber get(Integer idx);
}