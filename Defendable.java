/**
 * Interface for characters capable of blocking incoming attacks.
 *
 * <p>Any {@link GameCharacter} subclass that implements {@code Defendable}
 * can intercept damage and expose a numeric defense rating to the party
 * summary logic.</p>
 *
 * @see Warrior
 */
public interface Defendable {

    /**
     * Performs a blocking action, reducing or negating incoming damage.
     */
    void block();

    /**
     * Returns the character's current defense rating.
     *
     * @return a non-negative integer representing defense strength
     */
    int getDefenseRating();
}
