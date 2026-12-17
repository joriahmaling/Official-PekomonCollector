import java.util.Random;
import java.util.Scanner;

/**
 * main class for the PEKOMON Collector game.
 * runs the menu and connects the Trainer and PEKOMON classes.
 */
public class PekoMonCollector {

    //PEKOMON versions of the hit franchise Pokemon's creatures
    private static final String[] PEKOMON_NAMES = {
        "Emberling", "Bubbloon", "Mossbit", "Voltkit", "Pebblit",
        "Flarecub", "Drizzlep", "Sproutle", "Zaplet", "Cloudlet"
    };

    private static final String[] PEKOMON_TYPES = {
        "Flame", "Aqua", "Leaf", "Electric", "Normal"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("====================================");
        System.out.println("          PEKOMON COLLECTOR         ");
        System.out.println("====================================");
        System.out.print("Enter your trainer name: ");

        Trainer trainer = new Trainer(scanner.nextLine());
        boolean isRunning = true;

        while (isRunning) {
            displayMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("1")) {
                discoverPekomon(trainer, random);
            } else if (choice.equals("2")) {
                displayCollection(trainer);
            } else if (choice.equals("3")) {
                trainPekomon(trainer, scanner);
            } else if (choice.equals("4")) {
                comparePekomon(trainer, scanner);
            } else if (choice.equals("5")) {
                displayStrongestPekomon(trainer);
            } else if (choice.equals("6")) {
                searchPekomon(trainer, scanner);
            } else if (choice.equals("7")) {
                displayTrainerStats(trainer);
            } else if (choice.equals("0")) {
                isRunning = false;
                System.out.println("Thanks for playing, " + trainer.getTrainerName() + "!");
            } else {
                System.out.println("Invalid menu option. Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    //prints the available game actions
    private static void displayMenu() {
        System.out.println("--------------- MENU ---------------");
        System.out.println("1. Discover a PEKOMON");
        System.out.println("2. View my collection");
        System.out.println("3. Train a PEKOMON");
        System.out.println("4. Compare two PEKOMON");
        System.out.println("5. Find my strongest PEKOMON");
        System.out.println("6. Search by name");
        System.out.println("7. View trainer statistics");
        System.out.println("0. Exit game");
        System.out.println("------------------------------------");
    }

    //creates a randomly generated PEKOMON and adds it to the trainer.
    private static void discoverPekomon(Trainer trainer, Random random) {
        if (trainer.getPekomonCount() >= trainer.getCollection().length) {
            System.out.println("Your collection is full! You can hold 10 PEKOMON.");
            return;
        }

        String randomName = PEKOMON_NAMES[random.nextInt(PEKOMON_NAMES.length)];
        String randomType = PEKOMON_TYPES[random.nextInt(PEKOMON_TYPES.length)];
        int randomLevel = random.nextInt(3) + 1;

        PEKOMON newPekomon = new PEKOMON(randomName, randomType, randomLevel);
        trainer.addPekomon(newPekomon);

        System.out.println("A new PEKOMON joined your collection!");
        System.out.println(newPekomon);
    }

    //displays every PEKOMON currently in the collection
    private static void displayCollection(Trainer trainer) {
        if (trainer.getPekomonCount() == 0) {
            System.out.println("Your collection is empty. Discover a PEKOMON first!");
        } else {
            System.out.println("Your PEKOMON collection:");

            for (int i = 0; i < trainer.getPekomonCount(); i++) {
                System.out.println((i + 1) + ". " + trainer.getPekomon(i));
            }
        }
    }

    // gets the user's selections and asks the Trainer to train that PEKOMON
    private static void trainPekomon(Trainer trainer, Scanner scanner) {
        if (trainer.getPekomonCount() == 0) {
            System.out.println("You need to discover a PEKOMON before training.");
            return;
        }

        displayCollection(trainer);
        int selectedNumber = readInt(scanner, "Which PEKOMON number do you want to train? ");
        int trainingPoints = readInt(scanner, "How many training points (1-5)? ");

        trainer.trainPekomon(selectedNumber - 1, trainingPoints);
    }

    // gets two collection positions and compares the selected objects
    private static void comparePekomon(Trainer trainer, Scanner scanner) {
        if (trainer.getPekomonCount() < 2) {
            System.out.println("Collect at least two PEKOMON before comparing them.");
            return;
        }

        displayCollection(trainer);
        int firstNumber = readInt(scanner, "Enter the first PEKOMON number: ");
        int secondNumber = readInt(scanner, "Enter the second PEKOMON number: ");

        PEKOMON firstPekomon = trainer.getPekomon(firstNumber - 1);
        PEKOMON secondPekomon = trainer.getPekomon(secondNumber - 1);
        trainer.comparePekomon(firstPekomon, secondPekomon);
    }

    // uses the Trainer brain method to find and display the strongest object
    private static void displayStrongestPekomon(Trainer trainer) {
        PEKOMON strongestPekomon = trainer.findStrongestPekomon();

        if (strongestPekomon == null) {
            System.out.println("Your collection is empty. Discover a PEKOMON first!");
        } else {
            System.out.println("Your strongest PEKOMON is:");
            System.out.println(strongestPekomon);
        }
    }

    // searches for a PEKOMON using their full or just their partial name
    private static void searchPekomon(Trainer trainer, Scanner scanner) {
        if (trainer.getPekomonCount() == 0) {
            System.out.println("Your collection is empty. Nothing to search yet.");
            return;
        }

        System.out.print("Enter all or part of a PEKOMON name: ");
        String searchText = scanner.nextLine();
        PEKOMON match = trainer.findPekomonByName(searchText);

        if (match == null) {
            System.out.println("No matching PEKOMON was found.");
        } else {
            System.out.println("Search result:");
            System.out.println(match);
        }
    }

    // displays the trainer profile and the static PEKOMON creation counter
    private static void displayTrainerStats(Trainer trainer) {
        System.out.println(trainer);
        System.out.println("Total PEKOMON created this session: "
                + PEKOMON.getTotalCreated());
    }

    // reads an integer safely so invalid text does not crash the program
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String userInput = scanner.nextLine().trim();

            try {
                return Integer.parseInt(userInput);
            } catch (NumberFormatException error) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
