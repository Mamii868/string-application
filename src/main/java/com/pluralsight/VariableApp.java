package com.pluralsight;

public class VariableApp {
    public static void main (String[] args) {

        String favoriteColor = "green";
        System.out.println("My favorite color is: " + favoriteColor);

        int yearClassStarted = 2026;
        System.out.println("I started this class in: " + yearClassStarted);

        char middleInitial = 'A';
        System.out.println("My middle initial is: " + middleInitial);

        boolean hasPets = true;
        System.out.println("True/False: This guy has pets. " + hasPets);

        String niceSaying = "The weather today is pretty nice";
        System.out.println(niceSaying);

        short daysInWeek = 7;
        System.out.println("There are " + daysInWeek + " Days in the week");

        double coffeePrice = 7.25;
        System.out.println("Coffee costs $" + coffeePrice + " now?!");

        char favoriteLetter = 'm';
        System.out.println("My favorite letter is " + favoriteLetter);

        boolean isRaining = false;
        System.out.println("it is currently" + (!isRaining ? " NOT": " ") + " Raining.");
    }
}
