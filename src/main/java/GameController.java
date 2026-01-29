import java.util.Scanner;

public class GameController {
    private final Scanner scanner;
    private final Deck deck;
    private final Hand playerHand;
    private final Hand dealerHand;
    private State state;
    public Player player;

    public GameController() {
        state = State.NOT_STARTED;
        deck = new Deck();
        playerHand = new Hand();
        dealerHand = new Hand();
        player = new Player(1000);
        scanner = new Scanner(System.in);
    }

    public void run() {
        while (state != State.GAME_OVER) {
            switch (state) {
                case NOT_STARTED -> initGame();
                case BETTING -> handleBetting();
                case PLAYER_TURN -> handlePlayerTurn();
                case DEALER_TURN -> handleDealerTurn();
                case PLAYER_WIN, DEALER_WIN,
                     PLAYER_BLACKJACK, PLAYER_BUST, DEALER_BUST,
                     PUSH -> runOutcome();
                // handle game over
                default -> System.out.println("An unexpected error, Game over! Thanks for playing");

            }
        }
        scanner.close();
    }

    private void initGame() {
        System.out.println("************");
        System.out.println("Welcome to Blackjack!");
        System.out.println("************");
        System.out.println();


        state = State.BETTING;
    }

    private void handleBetting() {
        System.out.println("Your bankroll is: " + player.getBankRoll());

        System.out.print("Enter a valid bet:- ");
        double betAmount = scanner.nextDouble();
        player.placeBet(betAmount);
        scanner.nextLine();


        // deal initial cards
        deck.shuffleCards();
        System.out.println();
        System.out.println("Dealing cards...");
        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());

        // print dealer and player Hands
        playerHand.showHand();
        System.out.println(" Total: " + playerHand.getValue());

        dealerHand.showHand();
        System.out.println(" Total: " + dealerHand.getValue());

        // check for immediate black jack
        if (playerHand.isBlackJack()) {
            state = State.PLAYER_BLACKJACK;
        } else {
            state = State.PLAYER_TURN;
        }
    }

    private void handlePlayerTurn() {
        // hit / stand / bust

        // while loop with player.isBust() method
        while (!playerHand.isBust()) {
            System.out.print("Hit(h) or Stand(s) :- ");
            String playerMove = scanner.nextLine().toLowerCase();

            if (playerMove.equals("h")) {
                System.out.println("Player hit...");

                // add new card and print it out
                playerHand.addCard(deck.dealCard());
                playerHand.showHand();
                System.out.print(" Total: " + playerHand.getValue());
                System.out.println();

                // if player bust switch to outcome
                if (playerHand.isBust()) {
                    System.out.println("Player bust");
                    state = State.PLAYER_BUST;
                }
            } else if (playerMove.equals("s")) {
                System.out.println("Player stand");
                state = State.DEALER_TURN;

                // escape the while loop
                break;
            }
        }
    }

    private void handleDealerTurn() {
        System.out.println();
        System.out.println("handling dealer turn");

        // dealer pulling max of 17
        while (dealerHand.getValue() < 17) {
            dealerHand.addCard(deck.dealCard());
        }

        dealerHand.showHand();
        System.out.println(" Total: " + dealerHand.getValue());

        if (dealerHand.isBust()) {
            state = State.DEALER_BUST;
            return;
        }


        // after adding cards compare then evaluate
        compareHands();
    }

    private void compareHands() {
        int pHand = playerHand.getValue();
        int dHand = dealerHand.getValue();

        if (pHand > dHand) {
            state = State.PLAYER_WIN;
        } else if (dHand > pHand) {
            state = State.DEALER_WIN;
        } else {
            state = State.PUSH;
        }
    }

    // check final states
    private void runOutcome() {
        System.out.println();
        System.out.println("running game outcome...");

        switch (state) {
            // draw
            case PUSH -> {
                System.out.println("Push! It's a tie");
                player.tie();
            }

            case PLAYER_WIN -> {
                System.out.println("Player wins!");
                player.win();
            }


            case PLAYER_BUST -> {
                System.out.println("Player bust, you lose");
                player.lose();
            }

            case DEALER_WIN -> {
                System.out.println("Dealer wins, you lose!!");
                player.lose();
            }

            case DEALER_BUST -> {
                System.out.println("Dealer bust, player wins");
                player.win();
            }

            case PLAYER_BLACKJACK -> {
                System.out.println("A blackjack, a huge win");
                player.win(true);
            }
        }

        if (player.getBankRoll() < 1) {
            System.out.println("You have no credit");
            state = State.GAME_OVER;
            return;
        }

        System.out.println();
        System.out.println("Your current balance" + player.getBankRoll());
        System.out.print("Play a new round?? (y/n): ");

        String choice = scanner.nextLine().toLowerCase();

        if (choice.equals("y")) {
            playerHand.reset();
            dealerHand.reset();
            deck.resetDeck();

            state = State.BETTING;
        } else if (choice.equals("n")) {
            state = State.GAME_OVER;
        }
    }
}
