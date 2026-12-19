package com.kir1llklabs.jcalc.emitter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

public class FunctionEmitter<T,V> {
    private List<Function<T,V>> listeners = Collections.EMPTY_LIST;

    
    public void bind(Function<T,V> function){
        if (this.listeners==Collections.EMPTY_LIST){
            this.listeners=new ArrayList<>();
        }
        this.listeners.add(function);
    }

    public Integer size(){return listeners.size();}

    public Function<T,V> get(Integer idx){
        return listeners.get(idx);
    }

    public List<Function<T,V>> getList(){
        return this.listeners;
    }
}
