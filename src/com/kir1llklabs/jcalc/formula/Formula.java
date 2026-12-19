package com.kir1llklabs.jcalc.formula;

import java.util.ArrayList;

import com.kir1llklabs.jcalc.emitter.EventEmitter;
import com.kir1llklabs.jcalc.exceptions.JCalcException;
import com.kir1llklabs.jcalc.exceptions.evaluating.EvaluatingException;
import com.kir1llklabs.jcalc.exceptions.parsing.ParsingException;
import com.kir1llklabs.jcalc.interfaces.cachable.Cachable;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.interfaces.parameters.EvalParamImpl;
import com.kir1llklabs.jcalc.interfaces.parameters.ParsingParameters;

import com.kir1llklabs.jcalc.tree.CalcTree;
import com.kir1llklabs.jcalc.tree.nodes.BreaketNode;
import com.kir1llklabs.jcalc.tree.nodes.NumberNode;
import com.kir1llklabs.jcalc.tree.nodes.OperationNode;
import com.kir1llklabs.jcalc.tree.nodes.TreeNode;

public class Formula extends AbstractFormula implements Cachable {

    public static enum parseStrategy{
        WITH_RUN,
        WITHOUT_RUN
    }


    private AbstractNumber cachedNumber;
    private TreeNode node;
    private ParsingParameters parameters=null;
    private EvaluatingParameters evaluatingParameters=null;
    public final EventEmitter<Formula> onCacheNumberCleared=new EventEmitter<>();


    public ParsingParameters getParsingParameters(){
        if (this.parameters==null){
            this.parameters=new ParsingParameters();
        }
        return this.parameters;
    }
    public EvaluatingParameters getEvaluatingParameters(){
        if (this.evaluatingParameters==null){
            this.evaluatingParameters=new EvalParamImpl();
        }
        return this.evaluatingParameters;
    }

    public Formula(String text){
        this(text,new ParsingParameters());
    }

    public Formula(String text,ParsingParameters parameters){
        parse(text,parseStrategy.WITHOUT_RUN,parameters);
    }

    public void parse(String text){
        parse(text, getParsingParameters());
    }

    public void parse(String text,ParsingParameters parameters){
        parse(text, parseStrategy.WITH_RUN,parameters);
    }

    public void parse(AbstractNumber number){
        parse(number, getParsingParameters());
    }

    public void parse(AbstractNumber number,ParsingParameters parameters){
        parse(number, parseStrategy.WITH_RUN,parameters);
    }

    protected AbstractNumber doRun(EvaluatingParameters parameters) {
        if (parameters==null){
            parameters=new EvalParamImpl();
        }
        try {
            if (this.node==null){
                throw new ParsingException("Ошибка парсинга");
            }
            this.cachedNumber=CalcTree.evaluate(this.node,parameters);
        }
        catch (RuntimeException e) {
            if (e instanceof JCalcException){
                throw e;
            }
            throw new EvaluatingException(e.getMessage());
        }
        return this.cachedNumber;
    }

    
    public void parse(String text,parseStrategy strategy,ParsingParameters parameters){
        try {
            clearCachedNumber();
            this.node=null;

            CalcTree tree = new CalcTree(text);
            TreeNode responce = tree.make_tree(parameters);
            this.node=responce;
            if (strategy==parseStrategy.WITH_RUN){
                run(getEvaluatingParameters());
            }
        }
        catch (RuntimeException e){
            if (e instanceof JCalcException){
                throw e;
            }
            throw new ParsingException(e.getMessage());
        }
    }
    public void parse(AbstractNumber number,parseStrategy strategy,ParsingParameters parameters){
        this.node = new NumberNode(number);
        if (strategy==parseStrategy.WITH_RUN){
            this.run(evaluatingParameters);
        }
    }

    @Override
    public void clearCachedNumber() {
        this.cachedNumber=null;
        this.onCacheNumberCleared.call(this);
    }

    @Override
    public AbstractNumber getNumber() {
        if (this.cachedNumber==null){
            run(this.evaluatingParameters);
        }
        return cachedNumber;
    }

    @Override
    public TreeNode getAST() {
        return this.node;
    }
    private void toPostfixInner(ArrayList<Object> list,TreeNode node){
        if (node instanceof BreaketNode){
            BreaketNode bn = (BreaketNode) node;
            toPostfixInner(list, bn.innerNode);
            return;
        }
        if (node instanceof OperationNode){
            OperationNode on = (OperationNode) node;
            if (on.operators.get(0).equals("^")){
                for (TreeNode nod:on.childs){
                    toPostfixInner(list, nod);
                }
                for (String s:on.operators){
                    list.add(s);
                }
                return;
            }
            if (on.childs.size()==0){return ;}
            toPostfixInner(list, on.childs.get(0));
            for (int i = 1; i<on.childs.size();i++){
                toPostfixInner(list, on.childs.get(i));
                list.add(on.operators.get(i-1));
            }
            return ;
        }
        list.add(node.toString());
    }

    public String toPostfixString(){
        ArrayList<Object> list = new ArrayList<>();
        toPostfixInner(list, this.node);
        StringBuilder builder = new StringBuilder();
        for (Object obj:list){
            builder.append(obj.toString());
            builder.append(" ");
        }
        return builder.toString();
    }
    @Override
    public String formatString(StringFormatParameters parameters) {
        return this.node.formatString(parameters);
    }
}
