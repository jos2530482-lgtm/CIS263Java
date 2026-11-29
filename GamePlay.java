import java.util.ArrayList;

public class GamePlay {

    private ArrayList<Players> players;
    private Deck deck;
    private double betAmount;
    private int currentPlayerIndex;

    public GamePlay() {
        players = new ArrayList<>();
        deck = new Deck();
    }
    public void addPlayer(Players player) {
        players.add(player);
    }
    public Players getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    public void nextPlayer() {
        currentPlayerIndex++;
        while (currentPlayerIndex < players.size()) {
            Players player = players.get(currentPlayerIndex);
            if (!player.hasStayed() && !player.isBusted()) {
                return;
            }
            currentPlayerIndex++;
        }
    }
    public boolean isGameOver() {
        return currentPlayerIndex >= players.size();
    }
    public void placeBets(double amount) throws Invalid {
        if (amount <= 0) {
            throw new Invalid("Bet must be greater than 0!");
        }
        for (Players player : players) {
            if (player.getCash() < amount) {
                throw new Invalid(player.getName() + " does not have enough cash to play!");
            }
        }
            betAmount = amount;
            for (Players player : players) {
                player.subtractCash(betAmount);
            }
        }
    public void payWinners(ArrayList<Players> winners) {
        if (!winners.isEmpty()) {
            double pot = betAmount * players.size();
            double prize = pot / winners.size();
            for (Players winner : winners) {
                winner.addCash(prize);
            }
        }
    }
    public void dealStartCards() {
        deck = new Deck(); // create a new deck for each round
        currentPlayerIndex = 0; // reset player index for new round
        for (Players player : players) {
            player.resetHand();

            player.addCard(deck.dealCard());
            player.addCard(deck.dealCard());
        }
    }
    // method to throw custom exception if player has already stayed or busted
    public void hit(Players player) throws Invalid {
        if (player.hasStayed()) {
            throw new Invalid("You already stayed!");
        }
        if (player.isBusted()) {
            throw new Invalid("You already busted!");
        }
        player.addCard(deck.dealCard());
        checkBust(player);
    }
    public void stay(Players player) {
        player.stay();
    }
    public void checkBust(Players player) {
        if (player.getHandTotal() > 21) {
            player.bust();
        }
    }
    public ArrayList<Players> findWinners() {

        ArrayList<Players> winners = new ArrayList<>();
        int highestScore = 0;

        for (Players player : players) {
            if (!player.isBusted()) {
                int score = player.getHandTotal();
                if (score > highestScore) {
                    highestScore = score;
                    winners.clear();
                    winners.add(player);
                } else if (score == highestScore) {
                    winners.add(player);
                }
            }
        }
        return winners;
    }
    public ArrayList<Players> getPlayers() {
        return players;
    }
}