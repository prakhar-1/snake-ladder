package lld.snake_and_ladder.entities;

import lld.snake_and_ladder.exceptions.IllegalEntityException;
import lld.snake_and_ladder.factory.GameEntityFactory;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int side;
    private final List<Cell> cells;
    private final List<IGameEntity> boardEntities;

    public Board(BoardBuilder builder){
        this.side = builder.side;
        this.cells = builder.cells;
        this.boardEntities = builder.boardEntities;
    }

    public int getSide(){
        return this.side;
    }

    public List<IGameEntity> getBoardEntities() {
        return boardEntities;
    }

    public static class BoardBuilder{
        private final int side;
        private final List<Cell> cells;
        private List<IGameEntity> boardEntities;
        GameEntityFactory entityFactory;

        public BoardBuilder(int n){
            this.side = n;
            cells = new ArrayList<>();
            for(int i=1; i<n*n; i++){
                cells.add(new Cell(i));
            }
            boardEntities = new ArrayList<>();
            entityFactory = new GameEntityFactory();
        }

        public BoardBuilder addGameEntity(String name) throws IllegalEntityException {
            if(boardEntities.size() >= side) return this;
            IGameEntity e = entityFactory.generateEntity(this, name);
            if(e==null){
                System.out.println("Logger.... ");
                addGameEntity(name);
                return this;
            }
            this.boardEntities.add(e);
            return this;
        }

        public Board build(){
            return new Board(this);
        }

        public int getSide() {
            return side;
        }

        public List<IGameEntity> getBoardEntities() {
            return boardEntities;
        }

    }

}
