public class Player {
    private double bankRoll;
    private double currentBetAmount;

    public Player(double bankRoll) {
        this.bankRoll = bankRoll;
    }

    public double getBankRoll() {
        return bankRoll;
    }

    public double getCurrentBetAmount() {
        return currentBetAmount;
    }

    public void placeBet(double betAmount) {
        if (betAmount > bankRoll || betAmount == 0) {
            throw new IllegalStateException("Bet a valid balance in the next game");
        }

        currentBetAmount = betAmount;
        bankRoll -= betAmount;
    }

    // main win method
    public void win() {
        bankRoll += 2 * currentBetAmount;
        currentBetAmount = 0;
    }
    // blackjack win
    public void win(boolean isBlackJack) {
        if (isBlackJack) {
            bankRoll += 3.2 * currentBetAmount;
            currentBetAmount = 0;
        }
    }

    // get bet amount for payout
    public void lose() {
        currentBetAmount = 0;
        bankRoll += 0;
    }

    // handle push
    public void tie() {
        bankRoll += currentBetAmount;
        currentBetAmount = 0;
    }
}
