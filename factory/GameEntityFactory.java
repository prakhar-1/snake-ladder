package lld.snake_and_ladder.factory;

import lld.snake_and_ladder.config.Constants;
import lld.snake_and_ladder.entities.Board;
import lld.snake_and_ladder.entities.Cell;
import lld.snake_and_ladder.entities.IGameEntity;
import lld.snake_and_ladder.entities.TeleportEntity;
import lld.snake_and_ladder.exceptions.IllegalEntityException;

import java.util.List;
import java.util.Objects;
import java.util.Random;

public class GameEntityFactory {

    public IGameEntity generateEntity(Board.BoardBuilder board, String name) throws IllegalEntityException {
        IGameEntity gameEntity = null;
        Random rand = new Random();
        int n = board.getSide();
        List<IGameEntity> entities = board.getBoardEntities();

        if(Objects.equals(name, "SNAKE") || Objects.equals(name, "LADDER")){
            int start = rand.nextInt(n*n)+1;
            int end = 0;
            while(isInvalidCell(entities, start)){
                start = rand.nextInt(n*n)+1;
            }
            System.out.println("Printing start ..." + start);
            if(Constants.ENTITY_TYPE.get(name)){
                end = rand.nextInt(n*n-start) + start+1;
                while(end >=n*n || isInvalidCell(entities, end)){
                    end = rand.nextInt(n*n-start) + start+1;
                }
            }else{
                end = rand.nextInt(start) -1;
                while(end<=0 || isInvalidCell(entities, end)){
                    end = rand.nextInt(start) -1;
                }
            }
            System.out.println("Printing end ..." + end);
            System.out.println("Entity name : "+name);
            gameEntity =  new TeleportEntity(new Cell(start), new Cell(end), Constants.ENTITY_TYPE.get(name), name);
        }

        if(name.endsWith("_HORSE")){
            int start = rand.nextInt(n*(n-1))+n;
            while(isInvalidCell(entities, start)){
                start = rand.nextInt(n*(n-1))+n;
            }
            if(Constants.ENTITY_TYPE.get(name)){
                int end = start + n-2;
                if(start%n - 2 < 0){
                    end = start + n+2;
                }
                while(end >=n*n || isInvalidCell(entities, end)){
                    return null;
                }
                gameEntity =  new TeleportEntity(new Cell(start), new Cell(end), Constants.ENTITY_TYPE.get(name), name);
            }else{
                int end = start - n-2;
                if(start%n - 2 < 0){
                    end = start - n+2;
                }
                while(end<=0 || isInvalidCell(entities, end)){
                    return null;
                }
                gameEntity =  new TeleportEntity(new Cell(start), new Cell(end), Constants.ENTITY_TYPE.get(name), name);
            }
        }

        return gameEntity;
    }

    private boolean isInvalidCell(List<IGameEntity> entities, int idx){
        for(IGameEntity e: entities){
            if(e.getStart().idx==idx){
                return true;
            }
        }
        return false;
    }

}
