package com.kir1llklabs.jcalc.parser;

import java.util.ArrayList;

import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;
import com.kir1llklabs.jcalc.interfaces.parameters.ParsingParameters;
import com.kir1llklabs.jcalc.tree.CalcTree;
import com.kir1llklabs.jcalc.tree.nodes.TreeNode;

public class BasicParser {

    protected static boolean is_equal_one(String chr, String[] separators) {
        for (String sep : separators) {
            if (chr.equals(sep)) {
                return true;
            }
        }
        return false;
    }
    public static ArrayList<Object> separate_postfix(String text,ParsingParameters parameters) {
        ArrayList<Object> spi = new ArrayList<>();
        StringBuilder builder = new StringBuilder(text);
        int left = 0;
        int right = 0;
        int breakets_count = 0;
        while (right < builder.length()) {
            String current_s = "" + builder.charAt(right);
            if (current_s.equals("(")) {
                breakets_count++;
            } else if (current_s.equals(")")) {
                breakets_count--;
            }
            if (breakets_count>0){
                right++;
                continue;
            }
            if (left==right) {
                if (is_equal_one(current_s, new String[]{"+","-","*","/","%","^"})) { 
                    
                    spi.add(current_s);
                }
            } else {
                if (current_s.equals(" ")) {
                    if (is_equal_one(builder.substring(left, right).toString(), new String[]{"+","-","*","/","%","^"})) {
                        left=right+1;
                        right++;
                        continue;
                    }
                    CalcTree tree = new CalcTree(builder.substring(left, right));
                    spi.add(tree.make_tree(parameters));
                    left = right+1;
                }
            }
            right++;
        }
        
        return spi;
    }

    public static ArrayList<TreeNode> separate(InputBuffer slice, String[] separators, boolean multiply,ParsingParameters parameters) {
        ArrayList<TreeNode> spi = new ArrayList<>();
        int left = 0;
        int right = 0;
        int breakets_count = 0;
        while (right < slice.length()) {
            String current_s = "" + slice.charAt(right);
            if (current_s.equals("(")) {
                breakets_count++;
            } else if (current_s.equals(")")) {
                breakets_count--;
            }
            if (breakets_count > 0) {
                right++;
            } else {
                if (is_equal_one(current_s, separators)) {
                    if ((right == left) & multiply) {
                        left = right + 1;
                        right++;
                    } else {
                        CalcTree tree = new CalcTree(slice.substring(left, right));
                        spi.add(tree.make_tree(parameters));
                        left = right + 1;
                    }
                }
                right++;
            }
        }
        CalcTree tree = new CalcTree(slice.substring(left, right));
        spi.add(tree.make_tree(parameters));
        return spi;
    }

    public static ArrayList<String> exclude_separate(InputBuffer slice, String[] separators) {
        String current_s;
        ArrayList<String> spi = new ArrayList<>();
        int breakets_count = 0;
        int right = 0;
        while (right < slice.length()) {
            String current_s2 = "" + slice.charAt(right);
            if (current_s2.equals("(")) {
                breakets_count++;
            } else if (current_s2.equals(")")) {
                breakets_count--;
            }
            if (breakets_count > 0) {
                right++;
            } else {
                if (is_equal_one(current_s2, separators)) {
                    int left = right + 1;
                    int right2 = left;
                    do {
                        current_s = "" + slice.charAt(right2);
                        right2++;
                    } while (is_equal_one(current_s, separators));
                    spi.add(slice.substring(left - 1, right2 - 1).toString());
                    right = right2 - 2;
                }
                right++;
            }
        }
        return spi;
    }
}
