import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HandTest {
    private Hand hand;

    @BeforeEach
    void setHand() {
        hand = new Hand();
    }

    @Test
    @DisplayName("Get hand size on init and on dealing")
    void getHandSize() {
        assertEquals(0, hand.getSize());

        hand.addCard(new Card(Rank.EIGHT, Suit.DIAMONDS));
        assertEquals(1, hand.getSize());

        hand.addCard(new Card(Rank.KING, Suit.SPADES));
        assertEquals(2, hand.getSize());
    }

    @Test
    @DisplayName("Hand value without ace")
    void calcHandValue() {
        hand.addCard(new Card(Rank.NINE, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.EIGHT, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.THREE, Suit.DIAMONDS));

        assertEquals(20, hand.getValue());

    }

    @Test
    @DisplayName("Check BlackJack")
    void isBlackJack() {
        hand.addCard(new Card(Rank.KING, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.ACE, Suit.DIAMONDS));

        assertTrue(hand.isBlackJack());
    }

    @Test
    @DisplayName("Check hand bust")
    void isBust() {
        hand.addCard(new Card(Rank.ACE, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.ACE, Suit.SPADES));
        hand.addCard(new Card(Rank.JACK, Suit.SPADES));

        assertFalse(hand.isBust());
    }

    @Test
    @DisplayName("Check if Ace will return 1")
    void aceCount() {
        hand.addCard(new Card(Rank.NINE, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));
        hand.addCard(new Card(Rank.ACE, Suit.CLUBS));

        assertEquals(21, hand.getValue());
    }
}
