package lld.snake_and_ladder.strategy;

import lld.snake_and_ladder.entities.Player;
import lld.snake_and_ladder.exceptions.NoPlayerAvailableException;

public interface ITurn {
    public Player nextTurn() throws NoPlayerAvailableException;
}
