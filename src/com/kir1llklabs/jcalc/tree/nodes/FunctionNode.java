package com.kir1llklabs.jcalc.tree.nodes;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.number.groups.NumbersGroup;
import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.interfaces.parameters.FunctionInvokeData;
import com.kir1llklabs.jcalc.numbers.ArrayNumber;

public class FunctionNode extends TreeNode {
        public ArrayNode arrayNode;

        public String name;

        public FunctionNode(String name, ArrayNode arrayNode) {
            
            this.name = name;
            this.arrayNode = arrayNode;
        }

        public FunctionNode(String name,ArrayList<TreeNode> nodes){
            this.name=name;
            this.arrayNode=new ArrayNode(nodes);
        }

        @Override // JMathEngine.Nodes.TreeNode
        public AbstractNumber eval(EvaluatingParameters parameters) {
            FunctionInvokeData data = new FunctionInvokeData();
            data.name=name;
            data.numbers=new ArrayNumber(this.arrayNode,parameters);
            for (int i =0;i<parameters.getFunctionsListener().size();i++){
                AbstractNumber result = parameters.getFunctionsListener().get(i).apply(data);
                if (result!=null){
                    return result;
                }
            }
            throw new RuntimeException("Ненайдена функция " + this.name);
        }

        @Override
        public void walkTree(Consumer<TreeNode> consumer) {
            consumer.accept(this);
            this.arrayNode.walkTree(consumer);
        }

        @Override
        public String formatString(StringFormatParameters parameters) {
            StringBuilder builder = new StringBuilder();
            builder.append(this.name);
            builder.append("(");
            builder.append(arrayNode.formatString(parameters));
            builder.append(")");
            return builder.toString();
        }
    }