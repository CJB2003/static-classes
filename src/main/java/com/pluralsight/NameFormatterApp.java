package com.pluralsight;

public class NameFormatterApp {
    public static void main(String[] args) {

        System.out.println(NameFormatter.format("Chris", "Bunny"));

        System.out.println(NameFormatter.format("Mr.", "Chris", "", "Bunny", "PhD"));

        System.out.println(NameFormatter.format("Dr. Mel B Johnson"));
    }

}
