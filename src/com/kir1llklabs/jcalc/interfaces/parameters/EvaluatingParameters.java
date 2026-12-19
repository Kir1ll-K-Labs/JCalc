package com.kir1llklabs.jcalc.interfaces.parameters;
import com.kir1llklabs.jcalc.emitter.FunctionEmitter;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

public interface EvaluatingParameters {

    public FunctionEmitter<String,AbstractNumber> getVarsListener();
    public FunctionEmitter<FunctionInvokeData,AbstractNumber> getFunctionsListener();

    public default AbstractNumber on_add(AbstractNumber a, AbstractNumber b) {
        try {
            return a.add(b);
        } catch (Throwable th) {
            return b.add(a);
        }
    }

    public default AbstractNumber on_divide(AbstractNumber a, AbstractNumber b) {
        try {
            return a.divide(b);
        } catch (Throwable th) {
            return b.divide_reverse(a);
        }
    }

    public default AbstractNumber on_multiply(AbstractNumber a, AbstractNumber b) {
        try {
            return a.multiply(b);
        } catch (Throwable th) {
            return b.multiply(a);
        }
    }

    public default AbstractNumber on_subtract(AbstractNumber a, AbstractNumber b) {
        try {
            return a.subtract(b);
        } catch (Throwable th) {
            return b.subtract_reverse(a);
        }
    }

    public default AbstractNumber on_pow(AbstractNumber a, AbstractNumber b) {
        try {
            return a.pow(b);
        } catch (Throwable th) {
            return b.pow_reverse(a);
        }
    }

    public default AbstractNumber on_percent(AbstractNumber a, AbstractNumber b) {
        try {
            return a.percent(b);
        } catch (Throwable th) {
            return b.percent_reverse(a);
        }
    }
}
