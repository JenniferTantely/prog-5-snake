package snake.goodSnake;

import java.util.Random;

public class Food {
    private Position position;
    private final Random random;
    private final int maxRow;
    private final int maxColumn;

    public Food(int maxRow, int maxColumn) {
        this.maxRow = maxRow;
        this.maxColumn = maxColumn;
        this.random = new Random();
        respawn();
    }

    public Position getPosition() {
        return position;
    }

    public void respawn() {
        int row = random.nextInt(maxRow - 2) + 1;
        int column = random.nextInt(maxColumn - 2) + 1;
        position = new Position(row, column);
    }
}
