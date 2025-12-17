package de.ba.experiment.fizzbuzz;

public class FizzBuzz {

    /**
     * Gibt für die Zahlen von 1 bis n jeweils einen String zurück.
     *
     * (Siehe ausführliche Beschreibung in README.md)
     *
     * @param n die größe des Arrays
     * @return ein String-Array der Länge n mit den FizzBuzz-Werten
     */

    public static String[] fizzBuzz(int n) {
        if(n <= 0) {
            throw new IllegalArgumentException("n must be greater than 0");
        }

//        Ohne Exception
//        if(n <= 0) {
//            return new String[0];
//        }

        String[] result = new String[n];

        for(int i = 1; i <= n; i++) {
            boolean isFizz = (i % 3 == 0);
            boolean isBuzz = (i % 5 == 0);

            if(isFizz && isBuzz) {
                result[i - 1] = "FizzBuzz";
            }
            else if(isFizz) {
                result[i - 1] = "Fizz";
            }
            else if(isBuzz) {
                result[i - 1] = "Buzz";
            }
            else {
                result[i - 1] = "" + i;
            }
        }
        return result;
    }
}
