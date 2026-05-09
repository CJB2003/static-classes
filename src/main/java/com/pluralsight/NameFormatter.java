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

        int remaining = nameParts.length - plusOne;

        if (remaining == 2) {
            firstName = nameParts[plusOne];
            //Replaces the comma next to last name with empty.
            lastName = nameParts[1 + plusOne].replace(",", "");
        } else if (remaining == 3) {
            firstName = nameParts[plusOne];
            midName = nameParts[1 + plusOne];
            lastName = nameParts[2 + plusOne].replace(",", "");
        } else if (remaining >= 4) {
            firstName = nameParts[plusOne];
            midName = nameParts[1 + plusOne];
            lastName = nameParts[2 + plusOne].replace(",", "");
            suffix = nameParts[3 + plusOne];
        }


        full.append(lastName).append(", ");

        if (!prefix.isEmpty()) {
            full.append(prefix).append(" ");
        }
        full.append(firstName).append(" ");
        if (!midName.isEmpty()) {
            full.append(midName);
        }
        //Suffix can exist if not empty
        if (!suffix.isEmpty()) {
            full.append(", ").append(suffix);
        }
        return full.toString().trim();
    }
}
