package com.kir1llklabs.jcalc.tree.nodes;

import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.StringFormattable;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;
import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.interfaces.tree.NodeInterface;

public abstract class TreeNode implements NodeInterface,StringFormattable {
    @Override
    public abstract AbstractNumber eval(EvaluatingParameters parameters);

    public abstract void walkTree(Consumer<TreeNode> consumer);

    @Override
    public String toString() {
        return this.formatString(StringFormatParameters.getBuilder().build());
    }
}
