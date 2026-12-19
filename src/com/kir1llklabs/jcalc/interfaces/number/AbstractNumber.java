package com.kir1llklabs.jcalc.interfaces.number;

import java.math.BigDecimal;
import java.math.BigInteger;

import com.kir1llklabs.jcalc.interfaces.formattable.string.StringFormattable;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.numbers.NotRational;

public abstract class AbstractNumber implements StringFormattable {
    public abstract AbstractNumber add(AbstractNumber number);

    public abstract AbstractNumber divide(AbstractNumber number);

    public abstract AbstractNumber multiply(AbstractNumber number);

    public abstract AbstractNumber percent(AbstractNumber number);

    public abstract AbstractNumber pow(AbstractNumber number);

    public abstract AbstractNumber subtract(AbstractNumber number);
    
    public Integer toInteger(){
        throw new RuntimeException(toString() + " не может быть преобразован в Integer");
    };

    public Long toLong(){
        throw new RuntimeException(toString() + " не может быть преобразован в Long");
    };

    public Double toDouble() {
        throw new RuntimeException(toString() + " не может быть преобразован в Double");
    }

    public Boolean toBoolean() {
        throw new RuntimeException(toString() + " не может быть преобразован в Boolean");
    }

    public BigDecimal toBigDecimal() {
        throw new RuntimeException(toString() + " не может быть преобразован в BigDecimal");
    }

    public AbstractNumber divide(int integer) {
        return divide(valueOf(integer));
    }

    public AbstractNumber divide(long long_val) {
        return divide(valueOf(long_val));
    }

    public AbstractNumber divide(double double_val) {
        return divide(valueOf(double_val));
    }

    public AbstractNumber divide(BigDecimal bigDecimal) {
        return divide(valueOf(bigDecimal));
    }

    public AbstractNumber divide(BigInteger bigInteger) {
        return divide(valueOf(bigInteger));
    }

    public AbstractNumber divide(String text) {
        return divide(valueOf(text));
    }

    public AbstractNumber multiply(int integer) {
        return multiply(valueOf(integer));
    }

    public AbstractNumber multiply(long long_val) {
        return multiply(valueOf(long_val));
    }

    public AbstractNumber multiply(double double_val) {
        return multiply(valueOf(double_val));
    }

    public AbstractNumber multiply(BigDecimal bigDecimal) {
        return multiply(valueOf(bigDecimal));
    }

    public AbstractNumber multiply(BigInteger bigInteger) {
        return multiply(valueOf(bigInteger));
    }

    public AbstractNumber multiply(String text) {
        return multiply(valueOf(text));
    }

    public AbstractNumber add(int integer) {
        return add(valueOf(integer));
    }

    public AbstractNumber add(long long_val) {
        return add(valueOf(long_val));
    }

    public AbstractNumber add(double double_val) {
        return add(valueOf(double_val));
    }

    public AbstractNumber add(BigDecimal bigDecimal) {
        return add(valueOf(bigDecimal));
    }

    public AbstractNumber add(BigInteger bigInteger) {
        return add(valueOf(bigInteger));
    }

    public AbstractNumber add(String text) {
        return add(valueOf(text));
    }

    public AbstractNumber subtract(int integer) {
        return subtract(valueOf(integer));
    }

    public AbstractNumber subtract(long long_val) {
        return subtract(valueOf(long_val));
    }

    public AbstractNumber subtract(double double_val) {
        return subtract(valueOf(double_val));
    }

    public AbstractNumber subtract(BigDecimal bigDecimal) {
        return subtract(valueOf(bigDecimal));
    }

    public AbstractNumber subtract(BigInteger bigInteger) {
        return subtract(valueOf(bigInteger));
    }

    public AbstractNumber subtract(String text) {
        return subtract(valueOf(text));
    }

    public AbstractNumber percent(int integer) {
        return percent(valueOf(integer));
    }

    public AbstractNumber percent(long long_val) {
        return percent(valueOf(long_val));
    }

    public AbstractNumber percent(double double_val) {
        return percent(valueOf(double_val));
    }

    public AbstractNumber percent(BigDecimal bigDecimal) {
        return percent(valueOf(bigDecimal));
    }

    public AbstractNumber percent(BigInteger bigInteger) {
        return percent(valueOf(bigInteger));
    }

    public AbstractNumber percent(String text) {
        return percent(valueOf(text));
    }

    public AbstractNumber pow(int integer) {
        return pow(valueOf(integer));
    }

    public AbstractNumber pow(long long_val) {
        return pow(valueOf(long_val));
    }

    public AbstractNumber pow(double double_val) {
        return pow(valueOf(double_val));
    }

    public AbstractNumber pow(BigDecimal bigDecimal) {
        return pow(valueOf(bigDecimal));
    }

    public AbstractNumber pow(BigInteger bigInteger) {
        return pow(valueOf(bigInteger));
    }

    public AbstractNumber pow(String text) {
        return pow(valueOf(text));
    }

    public AbstractNumber pow_reverse(AbstractNumber other) {
        throw new RuntimeException("Возведение " + other.toString() + " в степень " + toString() + " невозможно.");
    }

    public AbstractNumber percent_reverse(AbstractNumber other) {
        throw new RuntimeException("% " + toString() + " от " + other.toString() + " невозможен.");
    }

    public AbstractNumber divide_reverse(AbstractNumber other) {
        throw new RuntimeException("Деление " + other.toString() + " на " + toString() + " невозможно.");
    }

    public AbstractNumber subtract_reverse(AbstractNumber other) {
        throw new RuntimeException("Вычитание " + toString() + " из " + other.toString() + " невозможно.");
    }

    public int compareTo(AbstractNumber number) {
        return toBigDecimal().compareTo(number.toBigDecimal());
    }

    public String toPlainString() {
        return toString();
    }

    public String toEngineeringString() {
        return toString();
    }

    public static NotRational valueOf(BigDecimal bigDecimal) {
        return new NotRational(bigDecimal);
    }

    public static NotRational valueOf(BigInteger bigInteger) {
        return new NotRational(bigInteger);
    }

    public static AbstractNumber valueOf(String text) {
        return new NotRational(text);
    }

    public static NotRational valueOf(long long_val) {
        return new NotRational(Long.valueOf(long_val));
    }

    public static NotRational valueOf(double double_val) {
        return new NotRational(Double.valueOf(double_val));
    }

    public static NotRational valueOf(int integer) {
        return new NotRational(Integer.valueOf(integer));
    }

    public static AbstractNumber valueOf(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return new NotRational(bigDecimal).divide(new NotRational(bigDecimal2));
    }

    public static AbstractNumber valueOf(BigInteger bigInteger, BigInteger bigInteger2) {
        return new NotRational(bigInteger).divide(new NotRational(bigInteger2));
    }

    public static AbstractNumber valueOf(long long_val, long long_val2) {
        return new NotRational(Long.valueOf(long_val)).divide(new NotRational(Long.valueOf(long_val2)));
    }

    public static AbstractNumber valueOf(double double_val, double double_val2) {
        return new NotRational(Double.valueOf(double_val)).divide(new NotRational(Double.valueOf(double_val2)));
    }

    public static AbstractNumber valueOf(int integer, int integer2) {
        return new NotRational(Integer.valueOf(integer)).divide(new NotRational(Integer.valueOf(integer2)));
    }

    @Override
    public String toString() {
        return this.formatString(StringFormatParameters.getBuilder().build());
    }
}