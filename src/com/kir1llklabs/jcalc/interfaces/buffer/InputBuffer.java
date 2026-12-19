package com.kir1llklabs.jcalc.interfaces.buffer;

public interface  InputBuffer {
    
    InputBuffer substring(Integer start);
    InputBuffer substring(Integer start,Integer end);
    Integer length();
    Character charAt(Integer idx);
    Integer indexOf(String text);

    Integer indexOf(String text,Integer start);

    String substringOrigin(Integer start);
    String substringOrigin(Integer start,Integer end);
}
