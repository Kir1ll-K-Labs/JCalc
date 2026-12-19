package com.kir1llklabs.jcalc.tree.nodes;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.Notations;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
public class OperationNode extends TreeNode {
    public  ArrayList<TreeNode> childs;
    public  ArrayList<String> operators;
    
    public OperationNode(ArrayList<String> operators, ArrayList<TreeNode> childs) {
        this.operators = operators;
        this.childs = childs;
    }

    @Override
        public AbstractNumber eval(EvaluatingParameters parameters) {
            AbstractNumber cur;
            if (this.operators.get(0).equals("^")){
                AbstractNumber[] nspi = new AbstractNumber[this.childs.size()];
                for (int i = 0;i<nspi.length;i++){
                    nspi[i]=this.childs.get(i).eval(parameters);
                }
                for (int i = nspi.length-2;i>=0;i--){
                    nspi[i]=parameters.on_pow(nspi[i], nspi[i+1]);
                }
                return nspi[0];
            }
            cur=this.childs.get(0).eval(parameters);
            for (int i = 1; i <= this.operators.size(); i++) {
                AbstractNumber next = this.childs.get(i).eval(parameters);
                String operator = this.operators.get(i - 1);
                if (operator.equals("+")) {
                    cur = parameters.on_add(cur, next);
                } else if (operator.equals("*")) {
                    cur = parameters.on_multiply(cur, next);
                } else if (operator.equals("/")) {
                    cur = parameters.on_divide(cur, next);
                } else if (operator.equals("-")) {
                    cur = parameters.on_subtract(cur, next);
                } else if (operator.equals("^")) {
                    cur = parameters.on_pow(cur, next);
                } else if (operator.equals("%")) {
                    cur = parameters.on_percent(cur, next);
                } else {
                    throw new IllegalArgumentException();
                }
            }
            return cur;
        }

    @Override
    public void walkTree(Consumer<TreeNode> consumer) {
        consumer.accept(this);
        for (TreeNode child:this.childs){
            child.walkTree(consumer);
        }
    }

    private String formatPostfix(StringFormatParameters parameters){
        //Переделать Postfix парсинг

        StringBuilder builder = new StringBuilder();

        builder.append(this.childs.get(0).formatString(parameters));
        for (int idx=1;idx<this.childs.size();idx++){
            builder.append(" ");
            builder.append(this.childs.get(idx).formatString(parameters));
            builder.append(" ");
            builder.append(this.operators.get(idx-1));
            builder.append(" ");
        }

        if (builder.charAt(0)==' '){
            builder.deleteCharAt(0);
        }

        if (builder.charAt(builder.length()-1)==' '){
            builder.deleteCharAt(builder.length()-1);
        }

        return builder.toString();
    }

    private String formatInfix(StringFormatParameters parameters){
        StringBuilder builder = new StringBuilder();
        builder.append(this.childs.get(0).formatString(parameters));
        for (int i = 1;i<this.childs.size();i++){
            builder.append(this.operators.get(i-1));
            builder.append(this.childs.get(i).formatString(parameters));
        }
        return builder.toString();
    }

    @Override
    public String formatString(StringFormatParameters parameters) {
        if (parameters.getParsingNotation()==Notations.POSTFIX){
            return formatPostfix(parameters);
        }
        else if (parameters.getParsingNotation()==Notations.INFIX) {
            return formatInfix(parameters);
        }
        throw new RuntimeException("Неизвестный ParsingNotation ("+parameters.getParsingNotation().toString()+")");
    }
    
}
