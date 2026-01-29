import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> cards;

    public Hand () {
        cards = new ArrayList<>();
    }

    public void addCard (Card card) {
        if (card != null) {
            cards.add(card);
        }
    }

    public void reset () {
        cards.clear();
    }

    public int getSize() {
        return cards.size();
    }

    public int getValue() {
        int total = 0;
        int aceCount = 0;

        for (Card card: cards) {
            total += card.getCardValue();

            if (card.getRank().equals(Rank.ACE)) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            aceCount--;
            total -= 10;
        }

        return total;
    }

    // print hand
    public void showHand() {
//        for (int i = 0; i < cards.size(); i++) {
//            System.out.println(cards.get(i));
//        }

        for (Card card: cards) {
            System.out.print(card + ", ");
        }
    }

    public boolean isBust() {
        return getValue() > 21;
    }

    public boolean isBlackJack () {
        return cards.size() == 2 && getValue() == 21;
    }
}
