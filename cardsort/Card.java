
    /**
     * Card object
     *
     * @author David Hedge
     */
public enum Card {
    HUNAM(0, 10, 10, 8, "Hunam"),
    IZTOZ(10, 10, 10, 20, "Iztoz"),
    JACKOVIRE(5, 5, 1, 8, "Jackovire"),
    CHAD_GENERIC(1, 2, 1, 4, "Chad_Generic"),
    JESUS(50, 50, 50, 20, "Jesus"),
    CYNDREUS(10, 10, 10, 10, "Cyndreus"),
    FREYA(10, 10, 10, 12, "Freya");

    private int attack;
    private int defense;
    private int health;
    private final int tier;
    private String type;

    Card(int attack, int defense, int health, int tier, String type) {
        this.attack = attack;
        this.defense = defense;
        this.health = health;
        this.tier = tier;
        this.type = type;
    }

    /**
     * @return the health of the card
     */
    public int getHP() {
        return health;
    }

    /**
     * Returns the attack of the card
     * @return the attack of the card
     */
    public int getAttack() {
        return attack;
    }

    /**
     * Returns the defense of the card
     * @return the defense of the card
     */
    public int getDefense() {
        return defense;
    }

    /**
     * @return the tier of the card
     */
    public int getTier() {
        return tier;
    }
    
    /**
     * Returns the type of card that's held
     * @return
     */
    public String getType(){
        return type;
    }
}