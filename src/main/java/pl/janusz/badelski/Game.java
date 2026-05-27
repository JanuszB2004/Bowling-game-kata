package pl.janusz.badelski;

public class Game {
    private int[] rolls = new int[21];
    private int actualRoll = 0;

    public void roll(int pins) {
        if (pins < 0 || pins > 10) {
            throw new IllegalArgumentException("Liczba kręgli musi być w przedziale od 0 do 10");
        }

        if (isGameFinished()) {
            throw new IllegalStateException("Koniec gry");
        }

        if (isFirstRollInRegularFrame() && (rolls[actualRoll - 1] + pins > 10)) {
            throw new IllegalArgumentException("Suma kręgli w jednej rundzie nie może przekraczać 10");
        }

        rolls[actualRoll++] = pins;
    }

    public int score() {
        int score = 0;
        int frameIndex = 0;

        for (int frame = 0; frame < 10; frame++) {
            if (isStrike(frameIndex)) {
                score += 10 + rolls[frameIndex + 1] + rolls[frameIndex + 2];
                frameIndex += 1;
            }
            else if (isSpare(frameIndex)) {
                score += 10 + rolls[frameIndex + 2];
                frameIndex += 2;
            }
            else {
                score += rolls[frameIndex] + rolls[frameIndex + 1];
                frameIndex += 2;
            }
        }
        return score;
    }

    private boolean isStrike(int frameIndex) {
        return rolls[frameIndex] == 10;
    }
    private boolean isSpare(int frameIndex) {
        return rolls[frameIndex] + rolls[frameIndex + 1] == 10;
    }

    private boolean isFirstRollInRegularFrame() {
        if (actualRoll == 0) return false;

        int frameIndex = 0;
        for (int frame = 0; frame < 9; frame++) {
            if (frameIndex == actualRoll - 1) {
                return !isStrike(frameIndex);
            }
            if (isStrike(frameIndex)) {
                frameIndex += 1;
            } else {
                frameIndex += 2;
            }
        }
        return false;
    }

    private boolean isGameFinished() {
        int frameIndex = 0;

        for (int frame = 0; frame < 10; frame++) {
            if (isStrike(frameIndex)) {
                if (frame == 9) {
                    frameIndex += 3;
                } else {
                    frameIndex += 1;
                }
            }
            else if (isSpare(frameIndex)) {

                if (frame == 9) {
                    frameIndex += 3;
                } else {
                    frameIndex += 2;
                }

            }
            else {
                frameIndex += 2;
            }

            if (frame == 9 && actualRoll >= frameIndex) {
                return true;
            }
        }
        return false;
    }
}
