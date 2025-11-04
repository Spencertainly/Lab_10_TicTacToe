
import java.util.Scanner;
public class SafeInput {
    public static int getRangedInt(Scanner pipe, String prompt, int lo, int hi) {
        int result = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.print("\n" + prompt + " [" + lo + " - " + hi + "]: ");
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                pipe.nextLine(); // clear input buffer
                if (result >= lo && result <= hi) {
                    done = true;
                } else {
                    System.out.println("You must enter a value in range [" + lo + " - " + hi + "]: " + result);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter an int [" + lo + " - " + hi + "]: " + trash);
            }
        } while (!done);

        return result;
    }