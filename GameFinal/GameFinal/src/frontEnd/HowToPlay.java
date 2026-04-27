package frontEnd;

import javax.swing.*;
import java.awt.*;

public class HowToPlay extends JFrame {

    public HowToPlay() {
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(Color.DARK_GRAY);
        


        JTextArea HTPlay = new JTextArea();
        HTPlay.setEditable(false);
        HTPlay.setLineWrap(true);
        HTPlay.setForeground(Color.WHITE);
        HTPlay.setFont(new Font("Serif", Font.PLAIN, 16));
        HTPlay.setBackground(Color.DARK_GRAY);

        HTPlay.setText(
            "How to Play:\n\n" +
            "- The objective of the game is to win all of the cards.\n\n" +
            "- The deck is divided evenly and randomly among the players, giving each a down stack.\n" +
            "  In unison, each player reveals the top card of their deck — this is a \"battle\" —\n" +
            "  and the player with the higher card takes both cards and moves them to their stack.\n" +
            "  Aces are high, and suits are ignored.\n\n" +
            "- If the two cards played are of equal value, then there is a \"war\":\n" +
            "  Both players place the next two cards face down, then one card face up.\n" +
            "  The player with the higher face-up card wins all cards on the table.\n" +
            "  If the face-up cards are again equal, another war begins.\n\n" +
            "- If a player runs out of cards during a war, they immediately lose.\n" +
            "- The game continues until one player has collected all of the cards."
        );

        JScrollPane scrollPane = new JScrollPane(HTPlay);
        this.add(scrollPane);

        this.setVisible(true);
    }
}
