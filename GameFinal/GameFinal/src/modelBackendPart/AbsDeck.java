package modelBackendPart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// Abstract base class for decks
public abstract class AbsDeck {
    protected List<card> cards;

    public AbsDeck() {
        cards = new ArrayList<>();
        this.initializeCards();
        this.shuffle();
    }

    // Abstract method
    public abstract void initializeCards();

    // For shuffling
    public void shuffle() {
        Collections.shuffle(cards, new Random());
    }

    // Get all cards in the deck
    public List<card> getCards() {
        return cards;
    }
}
