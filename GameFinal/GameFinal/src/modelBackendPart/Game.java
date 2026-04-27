package modelBackendPart;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Player player1;
    private Player player2;
    private Deck deck;
    private List<card> tableCards;

    // Constructor
    public Game(String player1Name, String player2Name) {
        this.player1 = new Player(player1Name, 1);
        this.player2 = new Player(player2Name, 2);
        this.deck = new Deck();
        this.tableCards = new ArrayList<>();
    }

    // Start the game by shuffling and dealing cards
    public void startGame() {
        deck.shuffle();
        List<card> cards = deck.getCards();

        for (int i = 0; i < cards.size(); i++) {
            if (i % 2 == 0) {
                player1.winCard(cards.get(i));
            } else {
                player2.winCard(cards.get(i));
            }
        }

        cards.clear();
    }

    // Play a single round of the game
    public String play() {
        tableCards.clear();

        if (player1.remainingCards() == 0) return player2.getName() + " wins the game!";
        if (player2.remainingCards() == 0) return player1.getName() + " wins the game!";

        card card1 = player1.putCard();
        card card2 = player2.putCard();

        if (card1 == null) return player2.getName() + " wins the game!";
        if (card2 == null) return player1.getName() + " wins the game!";

        tableCards.add(card1);
        tableCards.add(card2);

        System.out.println(player1.getName() + " plays " + card1 + " vs " + player2.getName() + " plays " + card2);

        if (card1.getValue() > card2.getValue()) {
            player1.winCards(tableCards);
            return player1.getName() + " wins the round.";
        } else if (card2.getValue() > card1.getValue()) {
            player2.winCards(tableCards);
            return player2.getName() + " wins the round.";
        } else {
            return resolveWar();
        }
    }

    // Handle War scenario iteratively
    private String resolveWar() {
        System.out.println("War has commenced!");

        while (true) {
            // First check if the players have enough card. (2 face-down + 1 face-up)
            if (player1.remainingCards() < 3) 
                return player2.getName() + " wins the game! " + player1.getName() + " does not have enough cards for war.";
            if (player2.remainingCards() < 3) 
                return player1.getName() + " wins the game! " + player2.getName() + " does not have enough cards for war.";
//If the player don't have enough cards the other player wins automatically
           
            // Show face-down card placement
            System.out.println(player1.getName() + " and " + player2.getName() + " each place 2 cards face down.");

            // Each player places 2 face-down cards for the war scenario
            tableCards.add(player1.putCard()); // face-down 1
            tableCards.add(player1.putCard()); // face-down 2
            tableCards.add(player2.putCard()); // face-down 1
            tableCards.add(player2.putCard()); // face-down 2

            // Each player places 1 face-up card for the deciding scenario 
            card warCard1 = player1.putCard();
            card warCard2 = player2.putCard();

            // Add to table and show what was played
            tableCards.add(warCard1);
            tableCards.add(warCard2);

            System.out.println(player1.getName() + " plays face-up: " + warCard1);
            System.out.println(player2.getName() + " plays face-up: " + warCard2);

            // Determine winner of war round
            if (warCard1.getValue() > warCard2.getValue()) {
                player1.winCards(tableCards);
                System.out.println(player1.getName() + " wins the war and takes " + tableCards.size() + " cards.");
                return player1.getName() + " wins the war!";
            } else if (warCard2.getValue() > warCard1.getValue()) {
                player2.winCards(tableCards);
                System.out.println(player2.getName() + " wins the war and takes " + tableCards.size() + " cards.");
                return player2.getName() + " wins the war!";
            } else {
                System.out.println("Another tie! War continues...");
                // Continue war loop
            }
        }
    }



    // Getters
    public Player getPlayer1() { return player1; }
    public Player getPlayer2() { return player2; }
    public List<card> getTableCards() { return tableCards; }
    public Deck getDeck() { return deck; }

    // Setters
    public void setPlayer1(Player player1) { this.player1 = player1; }
    public void setPlayer2(Player player2) { this.player2 = player2; }
    public void setDeck(Deck deck) { this.deck = deck; }
    public void setTableCards(List<card> tableCards) { this.tableCards = tableCards; }
}
