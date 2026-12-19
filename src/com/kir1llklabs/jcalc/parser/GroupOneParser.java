package com.kir1llklabs.jcalc.parser;

import java.util.ArrayList;

import com.kir1llklabs.jcalc.interfaces.buffer.InputBuffer;
import com.kir1llklabs.jcalc.interfaces.parameters.ParsingParameters;
import com.kir1llklabs.jcalc.tree.CalcTree;
import com.kir1llklabs.jcalc.tree.nodes.TreeNode;

public class GroupOneParser {
    private static String[] chrs_prev = {"*", "/", "+", "-", "^"};

    private static boolean contain_prev_char(String chr) {
        for (String ch : chrs_prev) {
            if (chr.equals(ch)) {
                return true;
            }
        }
        return false;
    }

    private static boolean is_equal_one(String chr, String[] separators) {
        for (String sep : separators) {
            if (chr.equals(sep)) {
                return true;
            }
        }
        return false;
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
                    if (right == left && multiply) {
                        right++;
                    } else if (current_s.equals("-") && contain_prev_char("" + slice.charAt(right - 1))) {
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

    public static ArrayList<String> separate_operators(InputBuffer slice) {
        ArrayList<String> spi = new ArrayList<>();
        int count_breakets = 0;
        for (int i = 0; i < slice.length(); i++) {
            Character cur_char = Character.valueOf(slice.charAt(i));
            if (cur_char.equals('(')) {
                count_breakets++;
            } else if (cur_char.equals(')')) {
                count_breakets--;
            }
            if (count_breakets <= 0) {
                if (cur_char.charValue() == '+') {
                    spi.add("+");
                } else if (cur_char.charValue() == '-' && i != 0 && !contain_prev_char("" + slice.charAt(i - 1))) {
                    spi.add("-");
                }
            }
        }
        return spi;
    }
}
