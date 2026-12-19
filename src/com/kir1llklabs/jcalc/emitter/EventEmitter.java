package com.kir1llklabs.jcalc.emitter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.formula.AbstractFormula;

public class EventEmitter<T> {
    private List<Consumer<T>> listeners = Collections.EMPTY_LIST;

    public void bind(Consumer<T> consumer){
        if (this.listeners==Collections.EMPTY_LIST){
            this.listeners=new ArrayList<>();
        }
        this.listeners.add(consumer);
    }

    public void call(T data){
        for (Consumer<T> listener:this.listeners){
            listener.accept(data);
        }
    }
}
