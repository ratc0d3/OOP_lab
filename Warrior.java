public class Warrior extends GameCharacter implements Defendable {

    private int armorRating;

    public Warrior(String name, int hp, int attackPower, int armorRating) {
        super(name, hp, attackPower);
        if (armorRating < 0) throw new IllegalArgumentException("Armor rating must be non-negative.");
        this.armorRating = armorRating;
    }

    @Override
    public void attack() {
        System.out.printf("%s swings a great sword for %d damage!%n",
                getName(), getAttackPower());
    }

    @Override
    public String describeClass() {
        return String.format("⚔  Warrior  | %s | ATK: %d | ARMOR: %d | HP: %d/%d",
                getName(), getAttackPower(), armorRating, getHp(), getMaxHp());
    }

    @Override
    public void block() {
        System.out.printf("%s raises their shield, blocking up to %d damage!%n",
                getName(), armorRating);
    }

    @Override
    public int getDefenseRating() {
        return armorRating;
    }

    public int getArmorRating() { return armorRating; }

    public void setArmorRating(int armorRating) {
        if (armorRating < 0) throw new IllegalArgumentException("Armor rating must be non-negative.");
        this.armorRating = armorRating;
    }
}
