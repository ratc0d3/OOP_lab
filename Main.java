import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Warrior warrior = new Warrior("Aldric",  120, 18,  25);
        Mage    mage    = new Mage   ("Elara",    70, 15, 100);
        Archer  archer  = new Archer ("Kael",     85, 22,  30);
        Healer  healer  = new Healer ("Lyris",    80, 10,  35, 90);

        ArrayList<GameCharacter> party = new ArrayList<>();
        party.add(warrior);
        party.add(mage);
        party.add(archer);
        party.add(healer);

        printSectionHeader("Party Roster");
        for (GameCharacter c : party) {
            System.out.println(c.describeClass());
            c.attack();
            c.rest();
            System.out.println();
        }
        System.out.println("Done — all characters processed with the same loop.");

        printSectionHeader("Casters in the Party");
        for (GameCharacter c : party) {
            if (c instanceof CasterAbility) {
                CasterAbility caster = (CasterAbility) c;
                caster.castSpell("Arcane Surge");
                System.out.println("  Mana remaining: " + caster.getMana());
            }
        }

        printSectionHeader("Defenders in the Party");
        for (GameCharacter c : party) {
            if (c instanceof Defendable) {
                Defendable d = (Defendable) c;
                d.block();
                System.out.println("  Defense rating: " + d.getDefenseRating());
            }
        }

        printSectionHeader("Party Summary");

        int totalHp     = 0;
        int casterCount = 0;
        int meleeCount  = 0;

        for (GameCharacter c : party) {
            totalHp += c.getHp();
            if (c instanceof CasterAbility) {
                casterCount++;
            } else {
                meleeCount++;
            }
        }

        System.out.println("Total party members  : " + party.size());
        System.out.println("Total current HP     : " + totalHp);
        System.out.println("Casters in party     : " + casterCount);
        System.out.println("Melee/ranged members : " + meleeCount);

        long readyCount = party.stream()
                .filter(c -> c.getHp() >= c.getMaxHp() / 2)
                .count();

        boolean partyReady = readyCount >= party.size() / 2.0;
        System.out.println("Party readiness      : " + (partyReady ? "READY ✓" : "NOT READY ✗"));
    }

    private static void printSectionHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }
}
