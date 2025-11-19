import java.util.Random;

/**
 * A stack for holding Card objects
 * 
 * @author David Hedge
 */
public class Deck<T> {
    private T[] arr;
    private final int MAX_SIZE = 50;
    private int size;
    private int top;

    /**
     * Constructer for the deck class
     * Instantiates necessary variables
     */
    public Deck() {
        arr = (T[]) new Object[MAX_SIZE];
        size = 0;
        top = -1;
    }

    public Deck(int size) {
        if (size > MAX_SIZE){
            size = MAX_SIZE;
        }
        arr = (T[]) new Object[MAX_SIZE];
        this.size = size;
        top = -1;
    }

    /**
     * Adds a card to the deck
     */
    public void push(Card obj) {
        if (top + 1 >= MAX_SIZE){
            System.out.println("Deck is of a maximum size");
            return;
        }
        if ((size) < MAX_SIZE){
            size++; top++;
        }
        arr[top] = (T) obj;
    }

    /**
     * Removes a card from the top of the deck
     * 
     * @return Top card in the deck
     */
    public Card pop() {
        if ((top) > -1){
            Card retVal = (Card) arr[top];
            arr[top] = null;
    
            top--; size--;
            return retVal;
        }
        return null;
    }

    /**
     * Same as pop with game termonology
     * @return card at the top of the deck
     */
    public Card pull() {
        return pop();
    }

    /**
     * Returns the card at the top of the array
     *
     * @return the card at the top of the array
     */
    public Card peek() {
        return (Card) arr[top];
    }

    
    /**
     * Shuffles the deck such that random cards are in random positions
     */
    public void shuffle() {
        Random shuffle = new Random();
        T[] tmpArr = arr;
        this.arr = (T[]) new Object[MAX_SIZE];
        T shuffleObj;
        int pos = shuffle.nextInt(49);
        for (int n = 0; n < size; n++){
            shuffleObj = tmpArr[n];
            
            // change new random position if slot is already taken
            while (arr[pos] != null){
                pos++;
                if (pos >= MAX_SIZE){
                    pos = 0;
                }
            }
            arr[pos] = shuffleObj; // Replace element in array
            pos = shuffle.nextInt(49);
        }
    }

    /**
     * Reverses the deck
     */
    public void reverse(){
        T[] arr = (T[]) new Object[MAX_SIZE];
        for (int n = 0; peek() != null; n++){
            arr[n] = (T)pop();
        }
        this.arr = arr;
    }

    /**
     * String representation of the items in the deck
     * @return a string representation of the items in the deck
     */
    @Override
    public String toString(){
        String rtnStr = "";

        for (int n = MAX_SIZE-1; n > 0; n--){
            rtnStr += "Card: " + arr[n] + "\n";
        }

        return rtnStr;
    }
}