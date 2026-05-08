package com.pluralsight;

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
        return "";
    }

}
