package lld.snake_and_ladder;

import lld.snake_and_ladder.entities.Board;
import lld.snake_and_ladder.entities.Cell;
import lld.snake_and_ladder.entities.Dice;
import lld.snake_and_ladder.entities.Player;
import lld.snake_and_ladder.strategy.ITurn;
import lld.snake_and_ladder.strategy.QueueTurn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameInit {

    private final Board board;
    private final List<Dice> dices;
    private final List<Player> players;
    private final ITurn turnStrategy;
    private Map<Player, Cell> positions;

    public GameInit(GameInitBuilder builder){
        this.board = builder.board;
        this.dices = builder.dices;
        this.players = builder.players;
        this.turnStrategy = builder.turnStrategy;
        this.positions = builder.positions;
    }

    public Map<Player, Cell>  getPositions() {
        return positions;
    }

    public Board getBoard() {
        return board;
    }

    public List<Dice> getDices() {
        return dices;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public ITurn getTurnStrategy() {
        return turnStrategy;
    }

    public static class GameInitBuilder{
        private Board board;
        private List<Dice> dices;
        private List<Player> players;
        private ITurn turnStrategy;
        private Map<Player, Cell> positions;

        public GameInitBuilder(){
            dices = new ArrayList<>();
            players = new ArrayList<>();
            positions = new HashMap<>();
        }

        public GameInitBuilder addPlayer(String name){
            Player newPlayer = new Player(name);
            this.players.add(newPlayer);
            this.positions.put(newPlayer, new Cell(1));
            return this;
        }

        public GameInitBuilder addDice(){
            this.dices.add(new Dice());
            return this;
        }

        public GameInitBuilder addDice(int sides){
            this.dices.add(new Dice(sides));
            return this;
        }

        public GameInitBuilder setBoard(Board theBoard){
            this.board = theBoard;
            return this;
        }

        public GameInitBuilder setTurnStrategy(ITurn turn){
            this.turnStrategy = turn;
            return this;
        }


        public List<Player> getPlayers() {
            return players;
        }

        public GameInit build(){
            if(this.turnStrategy == null) turnStrategy = new QueueTurn(players);
            return new GameInit(this);
        }

    }
}
