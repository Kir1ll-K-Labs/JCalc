package com.kir1llklabs.jcalc.inputbuffer;

import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;

public final class CharListBuffer implements InputBuffer {

    private final char[] innerString;
    public CharListBuffer(String text){
        this.innerString=text.toCharArray();
    }
    @Override
    public InputBuffer substring(Integer start) {
        return substring(start, this.innerString.length);
    }
    @Override
    public InputBuffer substring(Integer start, Integer end) {
        return new InputBufferSlice(this,start,end);
    }

    @Override
    public Integer length() {
        return this.innerString.length;
    }

    @Override
    public Character charAt(Integer idx) {
        return this.innerString[idx];
    }

    @Override
    public Integer indexOf(String text) {
        return this.indexOf(text, 0);
    }

    @Override
    public Integer indexOf(String text, Integer start) {
        char[] targetChars = text.toCharArray();
        for (int i = start;i<length()-targetChars.length;i++){
            boolean found=true;
            for (int j = 0;j<targetChars.length;j++){
                if (charAt(i+j)!=targetChars[j]){
                    found=false;
                    break;
                }
            }
            if (found) return i;
        }
        return -1;
    }

    @Override
    public String substringOrigin(Integer start) {
        return substringOrigin(start,this.innerString.length);
    }

    @Override
    public String substringOrigin(Integer start, Integer end) {
        StringBuilder builder = new StringBuilder();
        for (int i = start;i<end;i++){
            builder.append(this.innerString[i]);
        }
        return builder.toString();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (Character c:this.innerString){
            builder.append(c);
        }
        return builder.toString();
    }
}
