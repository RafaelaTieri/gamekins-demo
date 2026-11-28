package br.edu.tcc;

public class BranchE2ETarget {

    public static String classify(int number) {
        if (number > 0) {
            return "positive";
        }

        return "non-positive";
    }
}