package com.kir1llklabs.jcalc.tree.nodes;

import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.Notations;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;

public class BreaketNode extends TreeNode {
    public TreeNode innerNode;

        public BreaketNode(TreeNode innerNode) {
            this.innerNode = innerNode;
        }

        
        public AbstractNumber eval(EvaluatingParameters parameters) {
            return this.innerNode.eval(parameters);
        }

        public String toString() {
            return "(" + this.innerNode.toString() + ")";
        }


        @Override
        public void walkTree(Consumer<TreeNode> consumer) {
            consumer.accept(this);
            this.innerNode.walkTree(consumer);
        }


        @Override
        public String formatString(StringFormatParameters parameters) {
            if (parameters.getParsingNotation()==Notations.POSTFIX){
                return this.innerNode.formatString(parameters);
            }
            return "("+this.innerNode.formatString(parameters)+")";
        }
}
