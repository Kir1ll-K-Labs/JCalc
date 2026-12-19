package com.kir1llklabs.jcalc.inputbuffer;

import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;

public final class StringBuffer implements InputBuffer {

    private final String innerString;
    public StringBuffer(String text){
        this.innerString=text;
    }
    @Override
    public InputBuffer substring(Integer start) {
        return substring(start, this.innerString.length());
    }
    @Override
    public InputBuffer substring(Integer start, Integer end) {
        return new InputBufferSlice(this,start,end);
    }

    @Override
    public Integer length() {
        return this.innerString.length();
    }

    @Override
    public Character charAt(Integer idx) {
        return this.innerString.charAt(idx);
    }

    @Override
    public Integer indexOf(String text) {
        return this.innerString.indexOf(text);
    }

    @Override
    public Integer indexOf(String text, Integer start) {
        return this.innerString.indexOf(text,start);
    }

    @Override
    public String substringOrigin(Integer start) {
        return this.innerString.substring(start);
    }

    @Override
    public String substringOrigin(Integer start, Integer end) {
        return this.innerString.substring(start,end);
    }
    @Override
    public String toString() {
        return this.innerString.toString();
    }
}
