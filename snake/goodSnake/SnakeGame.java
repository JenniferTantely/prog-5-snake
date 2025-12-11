package snake.goodSnake;

public class SnakeGame {
    private static final int SCREEN_HEIGHT = 20;
    private static final int SCREEN_WIDTH = 40;
    private static final int TICK_DELAY_MS = 120;

    public static void main(String[] args) throws Exception {
        Game game = new Game(SCREEN_HEIGHT, SCREEN_WIDTH, TICK_DELAY_MS);
        game.start();
    }
}
