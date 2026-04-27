package frontEnd;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

import modelBackendPart.card;
import modelBackendPart.Game;
import modelBackendPart.SaveGame;

public class MainGUI implements ActionListener {

    private Game game;
    private JLabel player1lbl;
    private JLabel player2lbl;
    private JLabel card1Label;
    private JLabel card2Label;
    private JTextArea messageArea;
    private JButton Play;
    private JFrame frame;

    public MainGUI() {
        frame = new JFrame("War Card Game");
        frame.setLayout(new BorderLayout());

        // Icon
        ImageIcon icon = new ImageIcon(getClass().getResource("/Images/cardd.png"));
        frame.setIconImage(icon.getImage());

        // Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("Menu");
        JMenuItem NewGame = new JMenuItem("New game");
        JMenuItem save = new JMenuItem("Save Game");
        JMenuItem about = new JMenuItem("About");
        JMenuItem howToPlay = new JMenuItem("How to Play");
        JMenuItem exit = new JMenuItem("Exit");

        // Menu icons
        NewGame.setIcon(new ImageIcon(getClass().getResource("/Images/play.png")));
        save.setIcon(new ImageIcon(getClass().getResource("/Images/save.png")));
        about.setIcon(new ImageIcon(getClass().getResource("/Images/info.png")));
        howToPlay.setIcon(new ImageIcon(getClass().getResource("/Images/help.png")));
        exit.setIcon(new ImageIcon(getClass().getResource("/Images/logout.png")));

        file.add(NewGame);
        file.add(save);
        file.add(about);
        file.add(howToPlay);
        file.add(exit);
        menuBar.add(file);
        frame.setJMenuBar(menuBar);

        // Menu listeners
        NewGame.addActionListener(e -> startGame());
        save.addActionListener(e -> {
            if (game != null)
                saveGame();
            else
                JOptionPane.showMessageDialog(frame, "No game to save.", "Error", JOptionPane.ERROR_MESSAGE);
        });
        about.addActionListener(e -> new About());
        howToPlay.addActionListener(e -> new HowToPlay());
        exit.addActionListener(e -> System.exit(0));

        // Players Panel
        JPanel playerPnl = new JPanel(new GridLayout(2, 1));
        player1lbl = new JLabel("Player 1: ");
        player2lbl = new JLabel("Player 2: ");
        playerPnl.add(player1lbl);
        playerPnl.add(player2lbl);
        frame.add(playerPnl, BorderLayout.NORTH);

        // Cards Panel
        JPanel cardspnl = new JPanel(new GridLayout(1, 2));
        card1Label = new JLabel("", SwingConstants.CENTER);
        card2Label = new JLabel("", SwingConstants.CENTER);
        cardspnl.add(card1Label);
        cardspnl.add(card2Label);
        frame.add(cardspnl, BorderLayout.CENTER);

        // Message Area
        messageArea = new JTextArea(5, 30);
        messageArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(messageArea);
        frame.add(scrollPane, BorderLayout.SOUTH);

        // Play Button
        Play = new JButton("Play");
        Play.setEnabled(false);
        Play.setFocusable(false);
        Play.setIcon(new ImageIcon(getClass().getResource("/Images/play-button.png")));
        Play.addActionListener(this);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(Play);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Frame setup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Play) {
            Play();
        }
    }

    private void startGame() {
        String name1 = JOptionPane.showInputDialog(frame, "Enter name for Player 1:");
        String name2 = JOptionPane.showInputDialog(frame, "Enter name for Player 2:");

        if (name1 == null || name2 == null || name1.isEmpty() || name2.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "You can't continue without writing the Players' names.", null,
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        game = new Game(name1, name2);
        game.startGame();

        newPlayerLabels();
        messageArea.setText("Game has begun! Click Play to continue.\n");
        clearCardDisplay();
        Play.setEnabled(true);
    }

    private void Play() {
        resetHighlights();
        String result = game.play();

        updateCardDisplay();
        newPlayerLabels(); // always update card count

        messageArea.append(result + "\n");

        // Highlighting the player that wins the round or war.
        if (result.contains(game.getPlayer1().getName() + " wins the round")
                || result.contains(game.getPlayer1().getName() + " wins the war")) {
            highlightPlayer(1);
        } else if (result.contains(game.getPlayer2().getName() + " wins the round")
                || result.contains(game.getPlayer2().getName() + " wins the war")) {
            highlightPlayer(2);
        }

        if (result.contains("wins the game")) {
            Play.setEnabled(false);
        }
    }

    private void updateCardDisplay() {
        int size = game.getTableCards().size();
        if (size >= 2) {
            card card1 = game.getTableCards().get(size - 2);
            card card2 = game.getTableCards().get(size - 1);

            card1Label.setIcon(getScaledCardImage("/Cards/" + card1.getImageFileName(), 100, 145));
            card2Label.setIcon(getScaledCardImage("/Cards/" + card2.getImageFileName(), 100, 145));
            card1Label.setText("");
            card2Label.setText("");
        } else {
            clearCardDisplay();
        }
    }

    private void clearCardDisplay() {
        card1Label.setIcon(null);
        card2Label.setIcon(null);
        card1Label.setText("");
        card2Label.setText("");
    }

    private void saveGame() {
        SaveGame save = new SaveGame();
        save.saveToFile(game.getPlayer1().getCards(), game.getPlayer2().getCards(), "saved-game.txt");
        messageArea.append("Game progress saved to saved-game.txt\n");
    }

    private void newPlayerLabels() {
        player1lbl.setText(game.getPlayer1().getName() + " has " + game.getPlayer1().remainingCards() + " cards");
        player2lbl.setText(game.getPlayer2().getName() + " has " + game.getPlayer2().remainingCards() + " cards");
    }

    private ImageIcon getScaledCardImage(String resourcePath, int width, int height) {
        try {
            BufferedImage img = ImageIO.read(getClass().getResource(resourcePath));
            Image scaledImage = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Could not load image: " + resourcePath);
            return null;
        }
    }

    private void resetHighlights() {
        player1lbl.setOpaque(false);
        player1lbl.setBackground(null);
        player1lbl.setForeground(Color.BLACK);

        player2lbl.setOpaque(false);
        player2lbl.setBackground(null);
        player2lbl.setForeground(Color.BLACK);
    }

    private void highlightPlayer(int playerNumber) {
        Color highlightColor = new Color(50, 205, 50); // casino green highlights

        if (playerNumber == 1) {
            player1lbl.setOpaque(true);
            player1lbl.setBackground(highlightColor);
            player1lbl.setForeground(Color.WHITE);
        } else if (playerNumber == 2) {
            player2lbl.setOpaque(true);
            player2lbl.setBackground(highlightColor);
            player2lbl.setForeground(Color.WHITE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}
