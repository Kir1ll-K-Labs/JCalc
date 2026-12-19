package com.kir1llklabs.jcalc.tree.nodes;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
public class NumberNode extends TreeNode {
    public AbstractNumber number;

    public NumberNode(AbstractNumber number) {
        this.number = number;
    }

    public AbstractNumber eval(EvaluatingParameters parameters) {
        return this.number;
    }

    @Override
    public void walkTree(Consumer<TreeNode> consumer) {
        consumer.accept(this);
    }

    @Override
    public String formatString(StringFormatParameters parameters) {
        return this.number.formatString(parameters);
    }
}
