package modelBackendPart;

public class card {
    private String suit;
    private String rank;
    private int value;
//Constructor
    public card(String suit, String rank, int value) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
    }
//Getters
    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public int getValue() {
        return value;
    }

    // Used for showing cards' images
    public String getImageFileName() {
        return suit.toLowerCase() + "_of_" + rank.toLowerCase() + ".png";
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
