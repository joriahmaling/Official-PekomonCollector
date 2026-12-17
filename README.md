PEKOMON Collector

Desc: PEKOMON Collector is a simple, text-based Java game where the player creates a trainer profile, discovers randomly generated PEKOMON, adds them to a collaboration, trains them, compares their power, and searches fro the strongest member of the collection.

How to play (simple):
1. Run Official-PekomonCollector.java from IntelliJ
2. Enter a trainer name
3. Use the numbered menu to discover PEKOMON, view the collection, train a PEKOMON, compare two PEKOMON, find the strongest PEKOMON, search by name, or view trainer stats
4. Select 0 to exit.

The player's PEKOMON collection can only hold up to 10 PEKOMON. Training accepts 1 to 5 training points per session, and each PEKOMON's level is limited to 100.

Special Feats:
- Random PEKOMON names, types, and starting lvl
- Type bonuses contribute to each PEKOMON's calculated power
- Training changes a PEKOMON's level and displays feedback based on the amount entered.
- The trainer can compare two PEKOMON objects and find the strongest object in the collection.
- Name search supports partial matches and ignores letter case
- A static counter tracks the number of PEKOMON objects created during the current run

Project files:
- src/PekoMonCollector.java - main menu / program flow
- src/PEKOMON.java - PEKOMON data, constructors, accessors, and power algorithms
- src/Trainer.java - trainer data, collection management, and search/comparison algorithms

Java compatibility: Source uses basic Java symtax and standard library classes. Configure the IntelliJ project with JDK 17 or newer, then run PekoMonCollector
