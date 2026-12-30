package com.kir1llklabs.jcalc.numbers;
import java.util.ArrayList;
import java.util.Iterator;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.number.groups.NumbersGroup;
import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.tree.nodes.ArrayNode;
public class ArrayNumber extends AbstractNumber implements NumbersGroup {
    private ArrayList<AbstractNumber> childs;

    public ArrayNumber(){
        this.childs=new ArrayList<>();
    }

    public ArrayNumber(ArrayNode node,EvaluatingParameters parameters){
        this();
        for (int i = 0;i<node.size();i++){
            AbstractNumber number = node.get(i).eval(parameters);
            if (number instanceof ArrayNumber){
                ArrayNumber an = (ArrayNumber) number;
                copyFrom(an);
                continue;
            }
            this.childs.add(node.get(i).eval(parameters));
        }
    }

    private void copyFrom(ArrayNumber arrayNumber){
        for (int i = 0;i<arrayNumber.size();i++){
            this.childs.add(arrayNumber.get(i));
        }
    }

    @Override
    public Integer size() {
        return this.childs.size();
    }

    @Override
    public void addNumber(AbstractNumber number) {
        this.childs.add(number);
    }

    @Override
    public AbstractNumber get(Integer idx) {
        return this.childs.get(idx);
    }

    @Override
    public AbstractNumber add(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).add(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).add(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber divide(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).divide(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).divide(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber multiply(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).multiply(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).multiply(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber percent(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).percent(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).percent(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber pow(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).pow(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).pow(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber subtract(AbstractNumber number) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (number instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) number;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(this.get(i).subtract(otherNumber.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(this.get(i).subtract(number));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber subtract_reverse(AbstractNumber other) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (other instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) other;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(otherNumber.get(i).subtract(this.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(other.subtract(this.get(i)));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber pow_reverse(AbstractNumber other) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (other instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) other;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(otherNumber.get(i).pow(this.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(other.pow(this.get(i)));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber divide_reverse(AbstractNumber other) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (other instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) other;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(otherNumber.get(i).divide(this.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(other.divide(this.get(i)));
        }
        return newArrayNumber;
    }

    @Override
    public AbstractNumber percent_reverse(AbstractNumber other) {
        ArrayNumber newArrayNumber = new ArrayNumber();
        if (other instanceof ArrayNumber){
            ArrayNumber otherNumber = (ArrayNumber) other;
            Integer tLength = Math.min(this.size(), otherNumber.size());
            for (int i = 0;i<tLength;i++){
                newArrayNumber.addNumber(otherNumber.get(i).percent(this.get(i)));
            }
            return newArrayNumber;
        }
        for (int i =0;i<this.size();i++){
            newArrayNumber.addNumber(other.percent(this.get(i)));
        }
        return newArrayNumber;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        if (this.size()==0){
            return "";
        }
        builder.append(get(0).toString());
        for (int i = 1;i<this.size();i++){
            builder.append(",");
            builder.append(get(i).toString());
        }
        return builder.toString();
    }

    @Override
    public String toPlainString() {
        StringBuilder builder = new StringBuilder();
        if (this.size()==0){
            return "";
        }
        builder.append(get(0).toPlainString());
        for (int i = 1;i<this.size();i++){
            builder.append(",");
            builder.append(get(i).toPlainString());
        }
        return builder.toString();
    }

    @Override
    public String formatString(StringFormatParameters parameters) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.childs.get(0).formatString(parameters));
        for (int idx=1;idx<this.childs.size();idx++){
            builder.append(",");
            builder.append(this.childs.get(idx));
        }
        return builder.toString();
    }
}
