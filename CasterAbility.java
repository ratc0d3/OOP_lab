/**
 * Interface for characters that can channel magical energy to cast spells.
 *
 * <p>Implementing classes maintain a mana pool that is consumed each time
 * {@link #castSpell(String)} is invoked. The current mana level can be
 * queried through {@link #getMana()}.</p>
 *
 * @see Mage
 * @see Healer
 */
public interface CasterAbility {

    /**
     * Casts the named spell, consuming mana in the process.
     *
     * @param spellName the display name of the spell to cast
     */
    void castSpell(String spellName);

    /**
     * Returns the caster's current available mana.
     *
     * @return a non-negative integer representing remaining mana
     */
    int getMana();
}
