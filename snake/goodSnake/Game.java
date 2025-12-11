package snake.goodSnake;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Game {
    private static final char WALL_SYMBOL = 'X';
    private static final char SNAKE_SYMBOL = '#';
    private static final char FOOD_SYMBOL = '*';
    private static final char EMPTY_SYMBOL = ' ';

    private static final String CLEAR_SCREEN = "\033[H\033[2J";

    private final int screenHeight;
    private final int screenWidth;
    private final int tickDelayMs;
    private final Snake snake;
    private final Food food;
    private int score;
    private boolean isRunning;

    public Game(int screenHeight, int screenWidth, int tickDelayMs) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
        this.tickDelayMs = tickDelayMs;
        this.snake = new Snake(new Position(10, 10));
        this.food = new Food(screenHeight, screenWidth);
        this.score = 0;
        this.isRunning = true;
    }

    public void start() throws InterruptedException, IOException {
        while (isRunning) {
            handleInput();
            update();
            render();
            Thread.sleep(tickDelayMs);
        }
    }

    private void handleInput() throws IOException {
        if (System.in.available() > 0) {
            char input = (char) System.in.read();
            Direction newDirection = Direction.fromChar(input);

            if (newDirection != null) {
                snake.setDirection(newDirection);
            }
        }
    }

    private void update() {
        snake.move();

        if (checkCollisions()) {
            gameOver();
            return;
        }

        if (snake.getHead().equals(food.getPosition())) {
            score++;
            food.respawn();
        } else {
            snake.removeTail();
        }
    }

    private boolean checkCollisions() {
        Position head = snake.getHead();

        if (head.getRow() <= 0 || head.getRow() >= screenHeight - 1 ||
                head.getColumn() <= 0 || head.getColumn() >= screenWidth - 1) {
            return true;
        }

        return snake.collidesWithSelf();
    }

    private void render() {
        clearScreen();

        StringBuilder display = new StringBuilder();
        Set<Position> snakePositions = new HashSet<>(snake.getBody());

        for (int row = 0; row < screenHeight; row++) {
            for (int column = 0; column < screenWidth; column++) {
                Position currentPos = new Position(row, column);

                if (isWall(row, column)) {
                    display.append(WALL_SYMBOL);
                } else if (currentPos.equals(food.getPosition())) {
                    display.append(FOOD_SYMBOL);
                } else if (snakePositions.contains(currentPos)) {
                    display.append(SNAKE_SYMBOL);
                } else {
                    display.append(EMPTY_SYMBOL);
                }
            }
            display.append('\n');
        }

        display.append("Score: ").append(score);
        System.out.println(display.toString());
    }

    private boolean isWall(int row, int column) {
        return row == 0 || row == screenHeight - 1 ||
                column == 0 || column == screenWidth - 1;
    }

    private void clearScreen() {
        System.out.print(CLEAR_SCREEN);
        System.out.flush();
    }

    private void gameOver() {
        System.out.println("\nGAME OVER - SCORE = " + score);
        isRunning = false;
    }
}
