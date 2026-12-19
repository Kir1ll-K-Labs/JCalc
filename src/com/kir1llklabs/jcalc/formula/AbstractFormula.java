package com.kir1llklabs.jcalc.formula;
import java.util.HashMap;


import com.kir1llklabs.jcalc.emitter.EventEmitter;
import com.kir1llklabs.jcalc.interfaces.formattable.string.StringFormattable;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.interfaces.parameters.ParsingParameters;
import com.kir1llklabs.jcalc.tree.nodes.TreeNode;
import com.kir1llklabs.jcalc.tree.nodes.VariableNode;
public abstract class AbstractFormula implements StringFormattable {

    public abstract void parse(String text,ParsingParameters parameters);

    public abstract TreeNode getAST();

    public final EventEmitter<AbstractFormula> onBeforeRun=new EventEmitter<>();
    public final EventEmitter<AbstractFormula> onAfterRun=new EventEmitter<>();

    public HashMap<String,Integer> getInnerVars(){
        HashMap<String,Integer> map=new HashMap<>();
        getAST().walkTree(
            (TreeNode node)->{
                if (node instanceof VariableNode){
                    VariableNode variableNode = (VariableNode) node;
                    map.put(variableNode.name,map.getOrDefault(variableNode.name,0)+1);
                }
            }
        );
        return map;
    }

    protected abstract AbstractNumber doRun(EvaluatingParameters parameters);

    public final AbstractNumber run(EvaluatingParameters parameters){
        onBeforeRun.call(this);
        AbstractNumber result =  doRun(parameters);
        onAfterRun.call(this);
        return result;
    }

    @Override
    public String toString() {
        return getAST().toString();
    }
}