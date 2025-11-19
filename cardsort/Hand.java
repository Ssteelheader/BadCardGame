/**
 * Holds and manages the player hand
 * @author David Hedge
 */
public class Hand {
    private Card[] hand;
    private int size;
    private final int MAX_SIZE;
    
    /**
     * Instantiates necessary viariables for managing the player hand
     */
    public Hand(){
        size = 0;
        MAX_SIZE = 5;
        hand = new Card[MAX_SIZE];
    }

    /**
     * Adds a new card into the hand by pulling from the top of the deck
     */
    public void insert(Card newCard){
        if (newCard == null || size > MAX_SIZE){
            return;
        }
        hand[size] = newCard;
        size++;
    }

    /**
     * Remove a card at given location
     * @param x
     * @return removed card
     */
    public Card remove(int x){
        Card retVal = hand[x];
        for (int n = x; n < MAX_SIZE; n ++){
            hand[n] = hand[n + 1];
        }
        return retVal;
    }

    /**
     * Return a string representation of the hand
     * @return a string representation of the hand
     */
    public String toString(){
        String retVal = "";
        for (int n = 0; n < MAX_SIZE; n++){
            retVal += hand[n] + " :: ";
        }
        return retVal;
    }
}
