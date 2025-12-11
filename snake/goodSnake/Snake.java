package snake.goodSnake;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class Snake {
    private final Deque<Position> body;
    private Direction currentDirection;

    public Snake(Position startPosition) {
        body = new LinkedList<>();
        body.addFirst(startPosition);
        body.addFirst(new Position(startPosition.getRow(), startPosition.getColumn() - 1));
        body.addFirst(new Position(startPosition.getRow(), startPosition.getColumn() - 2));
        currentDirection = Direction.RIGHT;
    }

    public Position getHead() {
        return body.getFirst();
    }

    public List<Position> getBody() {
        return new ArrayList<>(body);
    }

    public void setDirection(Direction newDirection) {
        if (newDirection != currentDirection.getOpposite()) {
            currentDirection = newDirection;
        }
    }

    public void move() {
        Position newHead = getHead().move(currentDirection);
        body.addFirst(newHead);
    }

    public void removeTail() {
        body.removeLast();
    }

    public boolean collidesWithSelf() {
        Position head = getHead();
        return body.stream()
                .skip(1)
                .anyMatch(segment -> segment.equals(head));
    }
}
