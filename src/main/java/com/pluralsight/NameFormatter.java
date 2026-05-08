package com.pluralsight;

import java.util.Arrays;

public class NameFormatter {

    /*
    Private constructor will not allow for new instance of the class
    Keeps class static
     */
    private NameFormatter() {

    }

    //First static method format
    public static String format(String firstName, String lastName) {

        return lastName + ", " + firstName;
    }

    //Second static method format, longer
    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix){

        //Expected format is lastName, prefix firstName middleName, Suffix
        StringBuilder result = new StringBuilder();

        //Always get last name first
        result.append(lastName).append(", ");

        //If the prefix is not empty, append prefix to result
        if(!prefix.isEmpty()) {
            result.append(prefix).append(" ");
        }

        result.append(firstName);

        if(!middleName.isEmpty()) {
        result.append(" ").append(middleName);
        }

        if(!suffix.isEmpty()) {
            result.append(", ").append(suffix);
        }

        //Returns the result
        return result.toString();
    }

    public static String format(String fullName) {
        //Splitting by space first
        String[] nameParts = fullName.split(" ");
        StringBuilder full = new StringBuilder();

        //Defaulting strings to null first
        String prefix = "";
        String firstName = "";
        String midName = "";
        String lastName = "";
        String suffix = "";

        /*
        Making sure it's a prefix, all prefixes contain a period
        The plus one increments every name part by one if prefix exists
        */
        int plusOne = 0;
        if(nameParts[0].contains(".")) {
            prefix = nameParts[0];
            plusOne = 1;
        }

        firstName = nameParts[plusOne];
        midName = nameParts[1 + plusOne];
        //Replaces the comma next to last name with empty.
        lastName = nameParts[2 + plusOne].replace(",", "");

        full.append(lastName).append(", ");

        if (!prefix.isEmpty()) {
            full.append(prefix).append(" ");
        }

        full.append(firstName).append(" ");

        if (!midName.isEmpty()) {
            full.append(midName);
        }

        //Checking if the length of the name parts is greater than 4 meaning that suffix can exist
        if (nameParts.length > 3 + plusOne){
            suffix = nameParts[3 + plusOne];
            if (!suffix.isEmpty()) {
                full.append(", ").append(suffix);
            }
        }
        return full.toString();
    }
}
