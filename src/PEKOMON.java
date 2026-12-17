/**
 * represents one PEKOMON in "PEKOMON Collector" (the name of the game))
 * each PEKOMON has a name, type, and level
 */
public class PEKOMON {
    private String name;
    private String type;
    private int level;

    // shared by all PEKOMON objects created when running
    private static int totalCreated = 0;

    // creates a basic PEKOMON with default info
    public PEKOMON() {
        this("Unknown", "Normal", 1);
    }

    // creates a PEKOMON using a given name, type, and level
    public PEKOMON(String name, String type, int level) {
        setName(name);
        setType(type);
        setLevel(level);
        totalCreated++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() == 0) {
            this.name = "Unknown";
        } else {
            String cleanName = name.trim();
            this.name = cleanName.substring(0, 1).toUpperCase()
                    + cleanName.substring(1);
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null) {
            this.type = "Normal";
            return;
        }

        String cleanType = type.trim().toLowerCase();

        if (cleanType.equals("flame")) {
            this.type = "Flame";
        } else if (cleanType.equals("aqua")) {
            this.type = "Aqua";
        } else if (cleanType.equals("leaf")) {
            this.type = "Leaf";
        } else if (cleanType.equals("electric")) {
            this.type = "Electric";
        } else {
            this.type = "Normal";
        }
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1) {
            this.level = 1;
        } else if (level > 100) {
            this.level = 100;
        } else {
            this.level = level;
        }
    }

    /** returns the total number of PEKOMON objects created. */
    public static int getTotalCreated() {
        return totalCreated;
    }

    /**
     * brain method: calculates power using the PEKOMON's level and type
     * different types receive different small bonuses
     */
    public int calculatePower() {
        int typeBonus;

        if (type.equals("Flame")) {
            typeBonus = 5;
        } else if (type.equals("Aqua")) {
            typeBonus = 4;
        } else if (type.equals("Leaf")) {
            typeBonus = 3;
        } else if (type.equals("Electric")) {
            typeBonus = 5;
        } else {
            typeBonus = 2;
        }

        return level * 10 + typeBonus;
    }

    /**
     * brain method: compares this PEKOMON with another PEKOMON object.
     * note: returns true only when this PEKOMON has greater power.
     */
    public boolean isStrongerThan(PEKOMON other) {
        if (other == null) {
            return true;
        }

        return calculatePower() > other.calculatePower();
    }

    @Override
    public String toString() {
        return name + " (" + type + ") | Level: " + level
                + " | Power: " + calculatePower();
    }
}
