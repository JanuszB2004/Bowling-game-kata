package pl.janusz.badelski;

public class Game {
    private int[] rolls = new int[20];
    private int actualRoll = 0;
    public void roll(int pins) {
        rolls[actualRoll] = pins;
        actualRoll ++;
    }
    public int score() {
        int score = 0;
        for (int i = 0; i < 20; i ++){
            score += rolls[i];
        }
        return score;
    }
}
