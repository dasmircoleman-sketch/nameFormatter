package com.pluralsight;

import java.lang.reflect.Array;

public class NameFormatter {

    //private constructor so i cant go to instantiate the class
    private NameFormatter(){
    };

    public static String format(String firstName, String lastName) {
        return lastName + ", "+ firstName ;
    }
    public static String format(String prefix,
                                String firstName,
                                String middleName,
                                String lastName,
                                String suffix){
         String output = lastName +", " + prefix + firstName +middleName + ", "+ suffix;
         return output;
    }
public static String format(String fullName){
        String[] parts = fullName.split(",");
        if(parts[1]!= null){
            String suffix =parts[1];
        }
        parts = parts[0].split(" "); //pre,first,middle,last
    if(Array.getLength(parts) > 4){
        return NameFormatter.format(parts[1]+", "+parts[0]);
    }
    if (parts.length==3){
    String lastName = parts[parts.length - 1];
    return lastName+", " + " " + parts[0] + parts[1];
}

}

