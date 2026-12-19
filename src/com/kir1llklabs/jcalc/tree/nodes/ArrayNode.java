package com.kir1llklabs.jcalc.tree.nodes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;
import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.numbers.ArrayNumber;

public class ArrayNode extends TreeNode {
    private ArrayList<TreeNode> childs;
    @Override
    public AbstractNumber eval(EvaluatingParameters parameters) {
        ArrayNumber arrayNumber = new ArrayNumber(this,parameters);
        return arrayNumber;
    }

    public ArrayNode(){
        this.childs=new ArrayList<>();
    }

    public ArrayNode(List<TreeNode> list){
        this();
        for (TreeNode node:list){
            if (node instanceof ArrayNode){
                ArrayNode an = (ArrayNode) node;
                
                copyFrom(an);
            }
            this.addNode(node);
        }
    }

    private void copyFrom(ArrayNode node){
        for (int i = 0;i<node.size();i++){
            this.addNode(node.get(i));
        }
    }

    public Integer size(){
        return this.childs.size();
    }

    public TreeNode get(Integer idx){
        return this.childs.get(idx);
    }

    public void addNode(TreeNode node){
        this.childs.add(node);
    }
    @Override
    public void walkTree(Consumer<TreeNode> consumer) {
        consumer.accept(this);
        for (TreeNode child:childs){
            child.walkTree(consumer);
        }
    }
    
    @Override
    public String formatString(StringFormatParameters parameters) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.childs.get(0).formatString(parameters));
        for (int i = 1;i<this.childs.size();i++){
            builder.append(",");
            builder.append(this.childs.get(i).formatString(parameters));
        }
        return builder.toString();
    }
}
