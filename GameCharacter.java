/**
 * Abstract base class representing a character in the RPG party.
 *
 * <p>All playable character classes must extend {@code GameCharacter} and provide
 * concrete implementations for {@link #attack()} and {@link #describeClass()}.
 * The concrete method {@link #rest()} is shared by all subclasses and restores
 * a fixed amount of HP each time it is called.</p>
 *
 * @author Student
 * @version 1.0
 */
public abstract class GameCharacter {

    private String name;
    private int    hp;
    private int    maxHp;
    private int    attackPower;

    private static final int REST_AMOUNT = 15;

    public GameCharacter(String name, int hp, int attackPower) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (hp <= 0) {
            throw new IllegalArgumentException("HP must be greater than 0.");
        }
        if (attackPower < 0) {
            throw new IllegalArgumentException("Attack power must be non-negative.");
        }
        this.name        = name;
        this.hp          = hp;
        this.maxHp       = hp;
        this.attackPower = attackPower;
    }

    public abstract void attack();

    public abstract String describeClass();

    public void rest() {
        int healed = Math.min(REST_AMOUNT, maxHp - hp);
        hp += healed;
        System.out.printf("%s rests and recovers %d HP. (HP: %d/%d)%n",
                name, healed, hp, maxHp);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank.");
        this.name = name;
    }

    public int getHp() { return hp; }

    public void setHp(int hp) { this.hp = Math.max(0, Math.min(hp, maxHp)); }

    public int getMaxHp() { return maxHp; }

    public int getAttackPower() { return attackPower; }

    public void setAttackPower(int attackPower) {
        if (attackPower < 0) throw new IllegalArgumentException("Attack power must be non-negative.");
        this.attackPower = attackPower;
    }

    @Override
    public String toString() {
        return String.format("[%s | HP: %d/%d | ATK: %d]", name, hp, maxHp, attackPower);
    }
}
