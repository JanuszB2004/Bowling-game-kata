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
}