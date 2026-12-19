package com.kir1llklabs.jcalc.utils;

public class Utils {
    public static Boolean is_correct_function_name(String name){
        Character[] spi = new Character[]{'+','-','*','/','%','^'};
        Character last_char = name.charAt(name.length()-1);
        for (Character character:spi){
            if (character==last_char){
                return false;
            }
        }
        return true;
    }
}
