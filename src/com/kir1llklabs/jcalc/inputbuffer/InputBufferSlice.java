package com.kir1llklabs.jcalc.inputbuffer;

import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;

public final class InputBufferSlice implements InputBuffer {
    private final InputBuffer buffer;
    private final Integer left;
    private final Integer right;
    InputBufferSlice(InputBuffer buffer){
        this(buffer, 0);
    }

    InputBufferSlice(InputBuffer buffer,Integer start){
        this(buffer, start, buffer.length());
    }

    InputBufferSlice(InputBuffer buffer,Integer start,Integer end){
        this.buffer=buffer;
        this.left=start;
        this.right=end;
    }

    @Override
    public InputBuffer substring(Integer start) {
        return substring(start, this.right-this.left);
    }

    @Override
    public InputBuffer substring(Integer start, Integer end) {
        return new InputBufferSlice(buffer,this.left+start, this.left+end);
    }

    @Override
    public Character charAt(Integer idx) {
        return this.buffer.charAt(this.left+idx);
    }

    @Override
    public Integer indexOf(String text) {
        return this.buffer.indexOf(text, this.left)-this.left;
    }

    @Override
    public Integer length() {
        return right-left;
    }

    @Override
    public String toString() {
        return this.buffer.substringOrigin(this.left,this.right);
    }

    @Override
    public String substringOrigin(Integer start) {
        return this.buffer.substringOrigin(this.left+start);
    }

    @Override
    public String substringOrigin(Integer start, Integer end) {
        return this.buffer.substringOrigin(this.left+start,this.left+end);
    }
    @Override
    public Integer indexOf(String text, Integer start) {
        return buffer.indexOf(text,start);
    }
}
