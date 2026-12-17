/**
 * represents the player and manages the player's PEKOMON collection
 */
public class Trainer {
    private String trainerName;
    private PEKOMON[] collection;
    private int pekomonCount;

    // parent trainer with default name and empty collection
    public Trainer() {
        this("Trainer");
    }

    // creates a trainer but with a given name, still empty collection
    public Trainer(String trainerName) {
        setTrainerName(trainerName);
        collection = new PEKOMON[10];
        pekomonCount = 0;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        if (trainerName == null || trainerName.trim().length() == 0) {
            this.trainerName = "Trainer";
        } else {
            String cleanName = trainerName.trim();
            this.trainerName = cleanName.substring(0, 1).toUpperCase()
                    + cleanName.substring(1);
        }
    }

    public PEKOMON[] getCollection() {
        PEKOMON[] collectionCopy = new PEKOMON[collection.length];

        for (int i = 0; i < collection.length; i++) {
            collectionCopy[i] = collection[i];
        }

        return collectionCopy;
    }

    /**
     * replaces the collection while still keeping it within the game's capacity
     * null entries are basically skipped so the collection remains packed from index 0
     */
    public void setCollection(PEKOMON[] newCollection) {
        PEKOMON[] replacementCollection = new PEKOMON[10];
        int replacementCount = 0;

        if (newCollection != null) {
            for (int i = 0; i < newCollection.length
                    && replacementCount < replacementCollection.length; i++) {
                if (newCollection[i] != null) {
                    replacementCollection[replacementCount] = newCollection[i];
                    replacementCount++;
                }
            }
        }

        collection = replacementCollection;
        pekomonCount = replacementCount;
    }

    public int getPekomonCount() {
        return pekomonCount;
    }

    // sets the visible collection size without allowing empty slots in its count
    public void setPekomonCount(int requestedCount) {
        if (requestedCount < 0) {
            pekomonCount = 0;
        } else if (requestedCount > collection.length) {
            pekomonCount = collection.length;
        } else {
            int validCount = 0;

            while (validCount < requestedCount && collection[validCount] != null) {
                validCount++;
            }

            pekomonCount = validCount;
        }
    }

    // adds a PEKOMON to the next open position in the collection
    public boolean addPekomon(PEKOMON newPekomon) {
        if (newPekomon == null || pekomonCount >= collection.length) {
            return false;
        }

        collection[pekomonCount] = newPekomon;
        pekomonCount++;
        return true;
    }

    // returns the PEKOMON in a zero-based index, or null if invalid
    public PEKOMON getPekomon(int index) {
        if (index < 0 || index >= pekomonCount) {
            return null;
        }

        return collection[index];
    }

    /**
     * brain method 1: trains the selected PEKOMON using the amount chosen by
     * the user, and the printed result changes based on that user input
     */
    public void trainPekomon(int index, int trainingPoints) {
        if (index < 0 || index >= pekomonCount || collection[index] == null) {
            System.out.println("That PEKOMON number is not in your collection.");
        } else if (trainingPoints < 1 || trainingPoints > 5) {
            System.out.println("Choose between 1 and 5 training points.");
        } else {
            PEKOMON selectedPekomon = collection[index];
            int oldLevel = selectedPekomon.getLevel();

            selectedPekomon.setLevel(oldLevel + trainingPoints);
            int levelsGained = selectedPekomon.getLevel() - oldLevel;

            System.out.println(selectedPekomon.getName()
                    + " finished training and gained " + levelsGained + " level(s).");

            // Level 3: the output responds to the training amount entered by the user.
            if (trainingPoints >= 4) {
                System.out.println("Amazing training session! Your PEKOMON worked hard.");
            } else if (trainingPoints >= 2) {
                System.out.println("Good work! Your PEKOMON is getting stronger.");
            } else {
                System.out.println("A little practice goes a long way!");
            }
        }
    }

    /**
     * brain method 2: searches the collection and returns the strongest
     * PEKOMON object, not just its name or power value
     */
    public PEKOMON findStrongestPekomon() {
        PEKOMON strongestPekomon = null;

        for (int i = 0; i < pekomonCount; i++) {
            PEKOMON currentPekomon = collection[i];

            // Level 1: an if statement is used inside a loop.
            if (currentPekomon != null) {
                // Levels 2 and 4: a conditional with a boolean operator
                // compares two PEKOMON reference objects using our own method.
                if (strongestPekomon == null
                        || currentPekomon.isStrongerThan(strongestPekomon)) {
                    strongestPekomon = currentPekomon;
                }
            }
        }

        // Level 5: return a reference to the strongest PEKOMON object.
        return strongestPekomon;
    }

    // searches by partial name and returns the matching PEKOMON object
    public PEKOMON findPekomonByName(String searchText) {
        if (searchText == null || searchText.trim().length() == 0) {
            return null;
        }

        String normalizedSearch = searchText.trim().toLowerCase();

        for (int i = 0; i < pekomonCount; i++) {
            if (collection[i] != null
                    && collection[i].getName().toLowerCase().contains(normalizedSearch)) {
                return collection[i];
            }
        }

        return null;
    }

    // compares two PEKOMON objects using the PEKOMON class's brain method
    public void comparePekomon(PEKOMON firstPekomon, PEKOMON secondPekomon) {
        if (firstPekomon == null || secondPekomon == null) {
            System.out.println("One or both PEKOMON selections are invalid.");
        } else if (firstPekomon.isStrongerThan(secondPekomon)) {
            System.out.println(firstPekomon.getName() + " is stronger!");
        } else if (secondPekomon.isStrongerThan(firstPekomon)) {
            System.out.println(secondPekomon.getName() + " is stronger!");
        } else {
            System.out.println("It's a tie! Both PEKOMON have the same power.");
        }

        if (firstPekomon != null && secondPekomon != null) {
            System.out.println(firstPekomon.getName() + " power: "
                    + firstPekomon.calculatePower());
            System.out.println(secondPekomon.getName() + " power: "
                    + secondPekomon.calculatePower());
        }
    }

    @Override
    public String toString() {
        return "Trainer: " + trainerName + " | PEKOMON collected: "
                + pekomonCount + "/" + collection.length;
    }
}
