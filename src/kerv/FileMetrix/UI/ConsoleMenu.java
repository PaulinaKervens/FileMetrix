package FileMetrix.UI;

import java.util.Scanner;

/**
 * Class that implement the user interface.
 */
public class ConsoleMenu {
    /*** Scanner to read from the user input **/
    private final Scanner sc = new Scanner(System.in);


    /**
     * Console menu.
     */
    public void banner() {
        boolean running = true; // Local variable to keep tracking the user input

        // Get the user action
        while (running) {
            System.out.println("================================");
            System.out.println("\t\tFILE SIZE ANALYZER");
            System.out.println("================================");
            System.out.println("1. 1. Calculate Single File Size ");
            System.out.println("2. Analyze multiple files");
            System.out.println("3. Calculate a Folder Size");
            System.out.println("4. Search for Files (future feature)");
            System.out.println("5. View analysis results");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            running = readUserActions();
            System.out.println();
        }
        sc.close();   // Close the scanner resources
    }

    /**
     * Method that read the user choice.
     *
     * @return true if the user chose one of the option;
     * otherwise false for any incorrect option.
     */
    private boolean readUserActions() {
        if (!sc.hasNextLine()) {
            return false;
        }

        String userAction = sc.nextLine().trim();

        switch (userAction) {
            case "1":
                System.out.println("Analyzing one file...");
                return false;
            case "2":
                System.out.println("Analyzing multiple files...");
                return false;
            case "3":
                System.out.println("Adding files to analysis...");
                return false;
            case "4":
                System.out.println("Viewing analysis results...");
                return false;
            case "5":
                System.out.println("Bye, see you next time...");
                return false;
            default:
                System.out.println("You've entered a bad command..." + '\n');
                return true;
        }
    }


}
