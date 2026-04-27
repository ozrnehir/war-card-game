package frontEnd;

import javax.swing.*;
import java.awt.*;

public class About {

    JFrame frame;
    JPanel mainPanel; 
    JPanel panel;     
    JPanel panel1;    
    public About() {
        frame = new JFrame("About");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 300); 

        mainPanel = new JPanel(new GridLayout(1, 2)); // Main panel has 1 row and 2 columns
        

        // Information about the game in left panel
        panel1 = new JPanel();
        panel1.setBackground(Color.DARK_GRAY);
        panel1.setLayout(new BorderLayout());

        JTextArea titleText = new JTextArea(
            "War is a simple 2-player card game where each player reveals a card, " +
            "and the higher one wins the round. In case of a tie, a \"war\" is triggered — " +
            "players place additional cards to break it. The game continues until one player " +
            "collects all the cards.\n\n" +
            "This Java-based version features:\n\n" +
            "- Interactive GUI (Java Swing)\n" +
            "- Round-by-round gameplay\n" +
            "- Save game functionality\n"
        );

        // Now we do some styling for the text area
        titleText.setWrapStyleWord(true);
        titleText.setLineWrap(true);
        titleText.setFont(new Font("Arial", Font.PLAIN, 15));
        titleText.setOpaque(false);
        titleText.setEditable(false);
        titleText.setFocusable(false);
        titleText.setForeground(Color.WHITE);
        titleText.setMargin(new Insets(10, 10, 10, 10)); 

        panel1.add(titleText, BorderLayout.CENTER);

        
        // List of names for the right panel
        panel = new JPanel(new BorderLayout()); 
        panel.setBackground(Color.LIGHT_GRAY);

        JTextArea developersTextArea = new JTextArea();
        developersTextArea.setEditable(false);
        developersTextArea.setBackground(Color.LIGHT_GRAY);
        developersTextArea.setFont(new Font("Arial", Font.PLAIN, 17));
        developersTextArea.setText(
            "Game Developer\n" +
            "Elif Nehir Özer - 76695486\n" 
            
        );
       
        panel.add(developersTextArea, BorderLayout.CENTER);
        

        // First we add both panels to the main panel and add mainPanel to the frame afterwards.
        mainPanel.add(panel1);
        mainPanel.add(panel);
        frame.add(mainPanel);
        frame.setVisible(true);
        
        
        
        // Left panel's colr
        panel1.setBackground(new Color(30, 60, 90));  

        titleText.setForeground(Color.WHITE);       

        // Right panel's  color
        panel.setBackground(new Color(245, 245, 240));  

        developersTextArea.setBackground(new Color(245, 245, 240)); 

        developersTextArea.setForeground(new Color(50, 50, 50));

    }
}
