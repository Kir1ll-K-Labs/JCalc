package com.kir1llklabs.jcalc.interfaces.parameters;



import com.kir1llklabs.jcalc.emitter.FunctionEmitter;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

public class EvalParamImpl implements EvaluatingParameters {
    private final FunctionEmitter<String,AbstractNumber> fEmitterInner;
    private final FunctionEmitter<FunctionInvokeData,AbstractNumber> fFunEmitterInner;

    public EvalParamImpl(){
        this.fEmitterInner=new FunctionEmitter<>();
        this.fFunEmitterInner=new FunctionEmitter<>();
    }

    @Override
    public FunctionEmitter<String, AbstractNumber> getVarsListener() {
        return this.fEmitterInner;
    }
    
    @Override 
    public FunctionEmitter<FunctionInvokeData,AbstractNumber> getFunctionsListener(){
        return this.fFunEmitterInner;
    }
}
