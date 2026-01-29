import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
    private  Player player;

    @BeforeEach
    void setPlayer() {
        player = new Player(1000);
    }

    @Test
    @DisplayName("Place proper bet amount")
    void placeBet() {
        player.placeBet(500);
        double balance = player.getBankRoll();

        assertEquals(500, balance);
    }

    @Test
    @DisplayName("Player lose round")
    void lose() {
        player.placeBet(1000);
        player.lose();

        double balance = player.getBankRoll();

        assertEquals(0, balance);
    }

    @Test
    @DisplayName("Payout 2 of bet amount")
    void payout() {
        player.placeBet(1000);
        player.win();
        double balance = player.getBankRoll();

        assertEquals(2000, balance);
    }

    @Test
    @DisplayName("Payout for black jack")
    void blackJackPay() {
        player.placeBet(1000);
        player.win(true);

        double balance = player.getBankRoll();

        assertEquals(3200, balance);
    }

    @Test
    @DisplayName("Handle push")
    void tiePay() {
        player.placeBet(1000);
        player.tie();

        double balance = player.getBankRoll();

        assertEquals(1000, balance);
    }
}
