package modelBackendPart;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class SaveGame {

    public void saveToFile(List<card> player1Cards, List<card> player2Cards, String filename) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename));

            writer.write("Player 1 Cards:");
            writer.newLine();
            for (card card : player1Cards) {
                writer.write(card.getRank() + " of " + card.getSuit());
                writer.newLine();
            }

            writer.write("Player 2 Cards:");
            writer.newLine();
            for (card card : player2Cards) {
                writer.write(card.getRank() + " of " + card.getSuit());
                writer.newLine();
            }

            writer.close();
            System.out.println("Game saved to " + filename);

        } catch (IOException e) {
            System.out.println("An error occurred while saving the game.");
            e.printStackTrace();
        }
    }

    // New method to load saved cards for each player
    public static List<card> loadFromFile(String filename, int playerNumber) {
        List<card> cards = new ArrayList<>();
        boolean readingPlayerCards = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (playerNumber == 1 && line.equalsIgnoreCase("Player 1 Cards:")) {
                    readingPlayerCards = true;
                    continue;
                } else if (playerNumber == 2 && line.equalsIgnoreCase("Player 2 Cards:")) {
                    readingPlayerCards = true;
                    continue;
                } else if (line.startsWith("Player") && !line.equalsIgnoreCase("Player " + playerNumber + " Cards:")) {
                    // We reached the other player's cards or end
                    readingPlayerCards = false;
                }

                if (readingPlayerCards && !line.isEmpty()) {
                    // Parse "Rank of Suit" e.g. "Ace of Hearts"
                    String[] parts = line.split(" of ");
                    if (parts.length == 2) {
                        String rank = parts[0].trim();
                        String suit = parts[1].trim();
                        cards.add(new card(rank, suit, playerNumber));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while loading the game.");
            e.printStackTrace();
            return null;
        }

        return cards;
    }
}
