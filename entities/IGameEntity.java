package lld.snake_and_ladder.entities;

public interface IGameEntity {
    Cell getStart();
    Cell getEnd();
    boolean isGoodEntity();
    String getName();
}
