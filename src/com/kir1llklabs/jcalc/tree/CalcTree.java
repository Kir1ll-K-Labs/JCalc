package com.kir1llklabs.jcalc.tree;

import java.util.ArrayList;
import java.util.regex.Pattern;

import com.kir1llklabs.jcalc.exceptions.JCalcException;
import com.kir1llklabs.jcalc.exceptions.parsing.ParsingException;
import com.kir1llklabs.jcalc.interfaces.tree.TreeInterface;
import com.kir1llklabs.jcalc.parser.BasicParser;
import com.kir1llklabs.jcalc.parser.GroupOneParser;
import com.kir1llklabs.jcalc.tree.nodes.ArrayNode;
import com.kir1llklabs.jcalc.tree.nodes.BreaketNode;
import com.kir1llklabs.jcalc.tree.nodes.FunctionNode;
import com.kir1llklabs.jcalc.tree.nodes.NumberNode;
import com.kir1llklabs.jcalc.tree.nodes.OperationNode;
import com.kir1llklabs.jcalc.tree.nodes.TreeNode;
import com.kir1llklabs.jcalc.tree.nodes.VariableNode;
import com.kir1llklabs.jcalc.utils.Utils;
import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;
import com.kir1llklabs.jcalc.interfaces.number.AbstractNumber;

import com.kir1llklabs.jcalc.interfaces.parameters.EvaluatingParameters;
import com.kir1llklabs.jcalc.interfaces.parameters.ParsingParameters;
import com.kir1llklabs.jcalc.inputbuffer.StringBuffer;
public class CalcTree implements TreeInterface {
    private InputBuffer inputBuffer;

    private static String[] chrs_prev = {"*", "/", "+", "%", "^"};
    private static final String[] chrs_group0 = {">", "<", "!", "="};
    private static final String[] chrs_group2 = {"*", "/"};
    private static final String[] chrs_group3 = {"%"};
    private static final String[] chrs_group4 = {"^"};
    private static final String[] chrs_group5 = {","};

    public CalcTree(String text) {
        text=text.replaceAll(" ","");
        this.inputBuffer=new StringBuffer(text);
    }

    public CalcTree(InputBuffer buffer){
        this.inputBuffer=buffer;
    }

    public TreeNode make_tree(ParsingParameters parameters) {
        try{
            return make_tree_inner(this.inputBuffer.substring(0),parameters);
        }catch (RuntimeException e){
            if (e instanceof JCalcException){
                throw e;
            }
            throw new ParsingException(e.getMessage());
        }
    }

    private TreeNode make_tree_inner(InputBuffer inputBufferSlice,ParsingParameters parameters) {
        
        if (inputBufferSlice.charAt(0) == '+') {
            return make_tree_inner(inputBufferSlice.substring(1), parameters);
        }
        else if (inputBufferSlice.charAt(0)=='-' && inputBufferSlice.charAt(1)=='('){
            return new OperationNode(new ArrayList<String>(){{add("*");}},new ArrayList<TreeNode>(){{add(make_tree_inner(inputBufferSlice.substring(1),parameters));add(new NumberNode(AbstractNumber.valueOf(-1)));}});
        }
        int open_breeaket_index = inputBufferSlice.indexOf("(");
        if (open_breeaket_index != -1) {
            int breakets_count = 1;
            for (int close_breaket_index = open_breeaket_index + 1; close_breaket_index < inputBufferSlice.length(); close_breaket_index++) {
                Character chr = Character.valueOf(inputBufferSlice.charAt(close_breaket_index));
                if (chr.charValue() == '(') {
                    breakets_count++;
                } else if (chr.charValue() == ')' && (breakets_count = breakets_count - 1) == 0) {
                    if (close_breaket_index != inputBufferSlice.length() - 1) {
                        
                        break;
                    }
                    if (open_breeaket_index == 0) {
                        return new BreaketNode(make_tree_inner(inputBufferSlice.substring(1, inputBufferSlice.length() - 1),parameters));
                    }
                    String f_name = inputBufferSlice.substring(0,open_breeaket_index).toString();
                    if (!Utils.is_correct_function_name(f_name)) {
                        break;
                    }
                    if (close_breaket_index-open_breeaket_index-1<=0){
                        return new FunctionNode(f_name, new ArrayList<>());
                    }
                    return new FunctionNode(f_name, BasicParser.separate(inputBufferSlice.substring(open_breeaket_index + 1, close_breaket_index), chrs_group5, true,parameters));
                }
            }
        }
        if (BasicParser.exclude_separate(inputBufferSlice, chrs_group5).size()>0){
            ArrayList<TreeNode> nodes = BasicParser.separate(inputBufferSlice, chrs_group5, true, parameters);
            if (nodes.size()>1){
                ArrayNode node = new ArrayNode(nodes);
                return node;
            }
        }

        ArrayList<String> operators = BasicParser.exclude_separate(inputBufferSlice, chrs_group0);
        if (operators.size() > 0) {
            ArrayList<TreeNode> tree_nodes = BasicParser.separate(inputBufferSlice, chrs_group0, true,parameters);
            return new OperationNode(operators, tree_nodes);
        }
        ArrayList<String> operators2 = GroupOneParser.separate_operators(inputBufferSlice);
        if (operators2.size() > 0) {
            ArrayList<TreeNode> tree_nodes2 = GroupOneParser.separate(inputBufferSlice, new String[]{"+", "-"}, true,parameters);
            
            return new OperationNode(operators2, tree_nodes2);
        }
        ArrayList<String> operators3 = BasicParser.exclude_separate(inputBufferSlice, chrs_group2);
        if (operators3.size() > 0) {
            ArrayList<TreeNode> tree_nodes3 = BasicParser.separate(inputBufferSlice, chrs_group2, true,parameters);
            return new OperationNode(operators3, tree_nodes3);
        }
        ArrayList<String> operators4 = BasicParser.exclude_separate(inputBufferSlice, chrs_group3);
        if (operators4.size() > 0) {
            ArrayList<TreeNode> tree_nodes4 = BasicParser.separate(inputBufferSlice, chrs_group3, true,parameters);
            return new OperationNode(operators4, tree_nodes4);
        }
        ArrayList<String> operators5 = BasicParser.exclude_separate(inputBufferSlice, chrs_group4);
        if (operators5.size() > 0) {
            ArrayList<TreeNode> tree_nodes5 = BasicParser.separate(inputBufferSlice, chrs_group4, true,parameters);
            return new OperationNode(operators5, tree_nodes5);
        }
        try {
            Double.parseDouble(inputBufferSlice.toString());
            return new NumberNode(parameters.onNumberParse.apply(inputBufferSlice.toString()));
        } catch (NumberFormatException e) {
            return new VariableNode(inputBufferSlice.toString());
        }
    }

    public static AbstractNumber evaluate(TreeNode node, EvaluatingParameters parameters) {
        return node.eval(parameters);
    }
}
