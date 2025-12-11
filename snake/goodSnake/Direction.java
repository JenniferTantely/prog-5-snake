package snake.goodSnake;

public enum Direction {
    UP('w', 0, -1),
    DOWN('s', 0, 1),
    LEFT('a', -1, 0),
    RIGHT('d', 1, 0);

    private final char inputKey;
    private final int columnDelta;
    private final int rowDelta;

    Direction(char inputKey, int columnDelta, int rowDelta) {
        this.inputKey = inputKey;
        this.columnDelta = columnDelta;
        this.rowDelta = rowDelta;
    }

    public int getColumnDelta() {
        return columnDelta;
    }

    public int getRowDelta() {
        return rowDelta;
    }

    public Direction getOpposite() {
        switch (this) {
            case UP: return DOWN;
            case DOWN: return UP;
            case LEFT: return RIGHT;
            case RIGHT: return LEFT;
            default: return this;
        }
    }

    public static Direction fromChar(char c) {
        for (Direction dir : values()) {
            if (dir.inputKey == c) {
                return dir;
            }
        }
        return null;
    }

}
