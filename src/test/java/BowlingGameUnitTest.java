import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import pl.janusz.badelski.Game;

class BowlingGameUnitTest {
    private Game game;

    @BeforeEach
    void setUp() { // Tworzenie nowej gry przed każdym z testów
        game = new Game();
    }

    @Test
    void gutterGame(){ // Wszystkie rzuty trafiły do rynny
        for (int i = 0; i < 20; i ++){
            game.roll(0);
        }
        assertEquals(0, game.score());
    }

    @Test
    void openGame(){ // Suma punktów w jednej rundzie jest mniejsza od 10 (Nie występuje Spare i Strike)
        for (int i = 0; i < 10; i++) {
            game.roll(3);
            game.roll(4);
        }

        assertEquals(70, game.score());
    }

    @Test
    void strikeGame(){ // Obsługa strike
        game.roll(10);
        game.roll(2);
        game.roll(4);

        assertEquals(22, game.score());
    }

    @Test
    void spareGame(){ // Obsługa spare
        game.roll(5);
        game.roll(5);
        game.roll(2);
        game.roll(4);

        assertEquals(18, game.score());
    }

    @Test
    void perfectGame() {
        for (int i = 0; i < 12; i++) {
            game.roll(10);
        }

        assertEquals(300, game.score());
    }
}