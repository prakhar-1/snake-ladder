package lld.snake_and_ladder.entities;

import lld.snake_and_ladder.exceptions.IllegalEntityException;

public class Horse implements IGameEntity {
    private String name;
    private final Cell start;
    private final Cell end;
    private final boolean isGoodEntity;

    public Horse(Cell start, Cell end, boolean isGood, String name) throws IllegalEntityException {
        if (!isValid(start, end, isGood)) {
            throw new IllegalEntityException(isGood);
        }
        this.start = start;
        this.end = end;
        this.isGoodEntity = isGood;
        this.name = name;
    }

    public boolean isValid(Cell start, Cell end, boolean isGood) {
        if (isGood) {
            return start.idx < end.idx;
        } else {
            return start.idx > end.idx;
        }
    }

    @Override
    public Cell getStart() {
        return start;
    }

    @Override
    public Cell getEnd() {
        return end;
    }

    @Override
    public boolean isGoodEntity() {
        return isGoodEntity;
    }

    public String getName() {
        return name;
    }
}
