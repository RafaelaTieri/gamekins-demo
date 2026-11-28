package br.edu.tcc;

public class CoverageTarget {

    public static String classify(int number) {
        if (number > 0) {
            return "positive";
        }

        if (number < 0) {
            return "negative";
        }

        return "zero";
    }
}