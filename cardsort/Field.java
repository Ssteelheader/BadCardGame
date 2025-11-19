
/**
 * Holds cards in the field through a Hash Map
 *
 * @author David Hedge
 */
public class Field {
    private final int MAX_SIZE = 4;
    private Card[] field;

    public Field (){
        field = new Card[MAX_SIZE];
    }

    /**
     * Swaps two cards in the array
     * @param i the position of the card needed to swap
     * @param up changes whether to swap higher or lower number
     */
    private void swap (int i){
        Card swapVal = field[i];

        field[i] = field[i+1];
        field[i+1] = swapVal;
        return;
    }

    /**
     * Adds a card to the hashed location in the field array
     * @param card
     */
    public void add (Card card){
        int pos = 3;

        for (int n = 0; field[pos] != null; n++){
            pos--;
            if (pos < 0){
                pos = 3;
            }
            
            // return in the case field is full
            if (n > 5){
                System.out.println("Field is full");
                return;
            }
        }
        field[pos] = card;
        if (pos + 1 < MAX_SIZE && field[pos + 1] != null){
            while (pos + 1 < 4 && field[pos].getTier() > field[pos+1].getTier()){
                swap(pos);
                pos++;
            }
        }
    }

    /**
     * @return a string representation of the information in Field.java
     */
    @Override
    public String toString(){
        String rtnStr = "";
        for (int n = MAX_SIZE-1; n >= 0; n--){
            rtnStr += field[n] + "\n";
        }
        return rtnStr;
    }
}
