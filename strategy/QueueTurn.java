package lld.snake_and_ladder.strategy;
import lld.snake_and_ladder.entities.Player;
import lld.snake_and_ladder.exceptions.NoPlayerAvailableException;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class QueueTurn implements ITurn{
    private Queue<Player> q;

    public QueueTurn(List<Player> players){
        q = new LinkedList<>(players);
    }

    @Override
    public Player nextTurn() throws NoPlayerAvailableException {
        if(q.isEmpty()){
            throw new NoPlayerAvailableException();
        }
        Player p = q.poll();
        q.add(p);
        return p;
    }
}
