package com.kir1llklabs.jcalc.tree.nodes;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.exceptions.vars.VarNotFoundException;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
public class VariableNode extends TreeNode {
    public String name;

    public VariableNode(String name) {
        this.name = name;
    }

    @Override // JMathEngine.Nodes.TreeNode
    public AbstractNumber eval(EvaluatingParameters parameters) {
        for (int i =0;i<parameters.getVarsListener().size();i++){
            AbstractNumber result = parameters.getVarsListener().get(i).apply(name);
            if (result!=null){
                return result;
            }
        }
        throw new VarNotFoundException(name);
    }

    @Override
    public void walkTree(Consumer<TreeNode> consumer) {
        consumer.accept(this);
    }

    @Override
    public String formatString(StringFormatParameters parameters) {
        return this.name;
    }
}
