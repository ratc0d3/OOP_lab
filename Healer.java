public class Healer extends GameCharacter implements CasterAbility {

    private int healPower;
    private int mana;
    private int maxMana;

    private static final int HEAL_COST = 25;

    public Healer(String name, int hp, int attackPower, int healPower, int mana) {
        super(name, hp, attackPower);
        if (healPower <= 0) throw new IllegalArgumentException("Heal power must be greater than 0.");
        if (mana <= 0)      throw new IllegalArgumentException("Mana must be greater than 0.");
        this.healPower = healPower;
        this.mana      = mana;
        this.maxMana   = mana;
    }

    @Override
    public void attack() {
        System.out.printf("%s channels holy light for %d radiant damage!%n",
                getName(), getAttackPower());
    }

    @Override
    public String describeClass() {
        return String.format("✚ Healer   | %s | HEAL: %d | MANA: %d/%d | HP: %d/%d",
                getName(), healPower, mana, maxMana, getHp(), getMaxHp());
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= HEAL_COST) {
            mana -= HEAL_COST;
            System.out.printf("%s casts %s — the party recovers %d HP each! (-%d mana)%n",
                    getName(), spellName, healPower, HEAL_COST);
        } else {
            System.out.printf("%s attempts %s but lacks the mana to complete the prayer!%n",
                    getName(), spellName);
        }
    }

    @Override
    public int getMana() { return mana; }

    public int getHealPower() { return healPower; }

    public void setHealPower(int healPower) {
        if (healPower <= 0) throw new IllegalArgumentException("Heal power must be greater than 0.");
        this.healPower = healPower;
    }

    public int getMaxMana() { return maxMana; }

    public void setMana(int mana) { this.mana = Math.max(0, Math.min(mana, maxMana)); }
}
