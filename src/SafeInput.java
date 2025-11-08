import java.util.Scanner;

public class SafeInput {

    /**
     * Get a string of at least one character
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine().trim();
            if (retString.length() == 0) {
                System.out.println("Input must not be empty.");
            }
        } while (retString.length() == 0);
        return retString;
    }

    /**
     * Get an int within a range, inclusive
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                if (retVal >= low && retVal <= high) {
                    valid = true;
                } else {
                    System.out.println("Error: number must be in range.");
                }
            } else {
                System.out.println("Error: please enter a valid integer.");
                pipe.nextLine(); // clear invalid input
            }
        } while (!valid);

        return retVal;
    }

    /**
     * Get a validated string that matches a RegEx pattern
     */
    public static String getRegExString(Scanner pipe, String prompt, String pattern) {
        String retVal = "";
        boolean valid = false;

        do {
            System.out.print(prompt);
            retVal = pipe.nextLine().trim();
            if (retVal.matches(pattern)) {
                valid = true;
            } else {
                System.out.println("Input does not match expected pattern.");
            }
        } while (!valid);

        return retVal;
    }

    /**
     * Get a Yes/No confirmation (Y/N) - returns true for Yes, false for No
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String resp = "";
        boolean valid = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            resp = pipe.nextLine().trim().toUpperCase();
            if (resp.equals("Y") || resp.equals("N")) {
                valid = true;
            } else {
                System.out.println("Please enter Y or N.");
            }
        } while (!valid);

        return resp.equals("Y");
    }
}