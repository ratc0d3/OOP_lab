public class Mage extends GameCharacter implements CasterAbility {

    private int mana;
    private int maxMana;

    private static final int SPELL_COST = 20;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        if (mana <= 0) throw new IllegalArgumentException("Mana must be greater than 0.");
        this.mana    = mana;
        this.maxMana = mana;
    }

    @Override
    public void attack() {
        if (mana >= SPELL_COST) {
            mana -= SPELL_COST;
            System.out.printf("%s hurls a magic bolt for %d damage! (-%d mana, %d remaining)%n",
                    getName(), getAttackPower() * 2, SPELL_COST, mana);
        } else {
            System.out.printf("%s is out of mana and pokes with their staff for %d damage.%n",
                    getName(), getAttackPower());
        }
    }

    @Override
    public String describeClass() {
        return String.format("✨ Mage     | %s | ATK: %d | MANA: %d/%d | HP: %d/%d",
                getName(), getAttackPower(), mana, maxMana, getHp(), getMaxHp());
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= SPELL_COST) {
            mana -= SPELL_COST;
            System.out.printf("%s casts %s! A surge of arcane energy erupts. (-%d mana)%n",
                    getName(), spellName, SPELL_COST);
        } else {
            System.out.printf("%s tries to cast %s but has insufficient mana!%n",
                    getName(), spellName);
        }
    }

    @Override
    public int getMana() { return mana; }

    public int getMaxMana() { return maxMana; }

    public void setMana(int mana) { this.mana = Math.max(0, Math.min(mana, maxMana)); }
}
