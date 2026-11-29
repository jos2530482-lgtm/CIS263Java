import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class GUI extends JFrame {
    
    private GamePlay game;
    private JPanel playerPanel;
    private JLabel messageLabel;
    private JPanel cardPanel;
    private JButton hitButton;

    public GUI() {

        game = new GamePlay();

        // Layout managers with a JFrame
        setTitle(" Twenty One ");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // layout manager
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); // center screen

        // display player info.
        playerPanel = new JPanel();
        playerPanel.setLayout(new GridLayout(0, 1));
        add(playerPanel, BorderLayout.NORTH);
        // Uses a JPanel
        // center panel for cards and messages
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        //display cards
        cardPanel = new JPanel();
        cardPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));
        centerPanel.add(cardPanel, BorderLayout.CENTER);

        // display game messages using a JLabel
        messageLabel = new JLabel("Ready to play 21?");
        messageLabel.setHorizontalAlignment(JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN,22));
        centerPanel.add(messageLabel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        //game buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        // button to hit
        hitButton = new JButton("Hit");
        buttonPanel.add(hitButton);
        hitButton.addActionListener(e -> hitCard());

        // Uses a JButton to stay
        JButton stayButton = new JButton("Stay");
        stayButton.addActionListener(e -> stayTurn());
        buttonPanel.add(stayButton);
        add(buttonPanel, BorderLayout.SOUTH);

        getPlayers();
        getBet();
        game.dealStartCards();
        displayCards(game.getCurrentPlayer());
        displayPlayers();
        messageLabel.setText(game.getCurrentPlayer().getName() + " has "
        + game.getCurrentPlayer().getHandTotal() + ", hit or stay?");
        setVisible(true);
    }
    // uses a JOptionPane to get the number of players and their names
    private void getPlayers() {
        String input = JOptionPane.showInputDialog(this, "How many players?");
        int numberOfPlayers = Integer.parseInt(input);
        for (int i = 0; i < numberOfPlayers; i++) {
            String name = JOptionPane.showInputDialog(this, "Enter player " + (i + 1) + "'s name:");
            Players player = new Players(name);
            game.addPlayer(player);
        }
    }
    private void getBet() {
        String input = JOptionPane.showInputDialog(this, "What is the wager for this game?");
        double amount = Double.parseDouble(input);
        try {
            game.placeBets(amount);
        } catch (Invalid e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            getBet();
        }
    }
    private void displayPlayers() {
        playerPanel.removeAll();
        for (Players player : game.getPlayers()) {
            JLabel playerLabel = new JLabel(player.getName() + " - $" + player.getCash());
            playerLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            playerPanel.add(playerLabel);
        }
        playerPanel.revalidate();
        playerPanel.repaint();
    }
    private void displayCards(Players player) {
        cardPanel.removeAll();
        for (Card card : player.getHand()) {
            JLabel cardLabel = new JLabel(card.getRank());
            cardLabel.setFont(new Font("Arial", Font.BOLD, 24));
            cardPanel.add(cardLabel);
        }
        cardPanel.revalidate();
        cardPanel.repaint();
    }
    // method that handles custom exception from GamePlay.java hit() method.
    private void hitCard() {
        Players player = game.getCurrentPlayer();
        try {
            game.hit(player);
            displayCards(player);
            int total = player.getHandTotal();
            messageLabel.setText(player.getName() + " has " + total + ", hit or stay?");
            if (player.isBusted()) {
                messageLabel.setText(player.getName() + " has busted! Total: "
                + total);
                JOptionPane.showMessageDialog(this, player.getName() + " has busted!");
                game.nextPlayer();
                if (game.isGameOver()) {
                    showResults();
                } else {
                    Players nextPlayer = game.getCurrentPlayer();
                    displayCards(nextPlayer);
                    messageLabel.setText(nextPlayer.getName() + " has " +
                    game.getCurrentPlayer().getHandTotal() +", hit or stay?");
                }
            }
        } catch (Invalid e) {
            // catches and handles exception
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    private void stayTurn() {
        Players player = game.getCurrentPlayer();
        game.stay(player);
        messageLabel.setText(player.getName() + " stays with " + player.getHandTotal());
        game.nextPlayer();
        if (game.isGameOver()) {
            showResults();
        } else {
            Players nextPlayer = game.getCurrentPlayer();
            displayCards(nextPlayer);
            messageLabel.setText(nextPlayer.getName() + " has "  + 
            game.getCurrentPlayer().getHandTotal() + ", hit or stay?");
        }
    }
    private void showResults() {
        ArrayList<Players> winners = game.findWinners();
        if (winners.isEmpty()) {
            messageLabel.setText("No winners this round.");
            JOptionPane.showMessageDialog(this, "No winners this round.");
        } else {
            game.payWinners(winners);
            String result = "Winner(s): ";
            for (Players winner : winners) {
                result += winner.getName() + " - " + winner.getHandTotal() + " points\n";
            }
            result += "\nPayouts have been awarded.";
            messageLabel.setText("Round over");
            JOptionPane.showMessageDialog(this, result);
        }
        displayPlayers();
        int playAgain = JOptionPane.showConfirmDialog(this, "How about another round?", 
        "Play Again?", JOptionPane.YES_NO_OPTION);
        if (playAgain == JOptionPane.YES_OPTION) {
            getBet();
            game.dealStartCards();
            displayCards(game.getCurrentPlayer());
            displayPlayers();
            messageLabel.setText(game.getCurrentPlayer().getName() + " has " 
            + game.getCurrentPlayer().getHandTotal() + ", hit or stay?");
        } else {
            System.exit(0);
        }
    }
}