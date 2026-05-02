public class Archer extends GameCharacter {

    private int arrowCount;

    public Archer(String name, int hp, int attackPower, int arrowCount) {
        super(name, hp, attackPower);
        if (arrowCount < 0) throw new IllegalArgumentException("Arrow count must be non-negative.");
        this.arrowCount = arrowCount;
    }

    @Override
    public void attack() {
        if (arrowCount > 0) {
            arrowCount--;
            System.out.printf("%s looses an arrow for %d damage! (%d arrows remaining)%n",
                    getName(), getAttackPower(), arrowCount);
        } else {
            System.out.printf("%s has no arrows left — draws a dagger for %d damage!%n",
                    getName(), getAttackPower() / 2);
        }
    }

    @Override
    public String describeClass() {
        return String.format("\uD83C\uDFF9 Archer    | %s | ATK: %d | ARROWS: %d | HP: %d/%d",
                getName(), getAttackPower(), arrowCount, getHp(), getMaxHp());
    }

    public int getArrowCount() { return arrowCount; }

    public void setArrowCount(int arrowCount) {
        if (arrowCount < 0) throw new IllegalArgumentException("Arrow count must be non-negative.");
        this.arrowCount = arrowCount;
    }
}
