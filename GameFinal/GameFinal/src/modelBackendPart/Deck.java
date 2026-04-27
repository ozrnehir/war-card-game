package modelBackendPart;


public class Deck extends AbsDeck {

    @Override
	public void initializeCards() {
        String[] suits = { "Hearts", "Diamonds", "Clubs", "Spades" };
        String[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace" };

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                cards.add(new card(ranks[i], suit, i + 2));
            }
        }
    }
}
