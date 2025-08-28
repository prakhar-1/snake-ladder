package lld.snake_and_ladder;

import lld.snake_and_ladder.entities.*;
import lld.snake_and_ladder.exceptions.NoPlayerAvailableException;
import java.util.List;
import java.util.Map;

public class GameEngine {
    GameInit game;

    public GameEngine(GameInit theGame){
        this.game = theGame;
    }

    public void startGame() throws NoPlayerAvailableException, InterruptedException {
        int n = game.getBoard().getSide();
        while(true){
            printBoard();
            Thread.sleep(1000);
            Player p = game.getTurnStrategy().nextTurn();
            int move = 0;
            for(Dice d: game.getDices()) move+= d.roll();
            System.out.println("Player "+ p.getName() + " has rolled a " + move);
            int newPos = game.getPositions().get(p).idx+move;
            if(newPos == n*n){
                System.out.println(p.getName() + " has won the game! Hurray!!");
                break;
            }
            if(newPos>n*n){
                System.out.println("Player will remain at his position.");
                continue;
            }
            System.out.println("Player is moving to " + newPos);
            for(IGameEntity e: game.getBoard().getBoardEntities()){
                if(e.getStart().idx == newPos){
                    System.out.println("Oh! the player has encountered a " + e.getName() +" at ");
                    newPos = e.getEnd().idx;
                    break;
                }
            }
            game.getPositions().put(p,new Cell(newPos));
        }
    }

    public void printBoard() {
        int n = game.getBoard().getSide();
        Map<Player, Cell> pos = game.getPositions();
        List<IGameEntity> entities = game.getBoard().getBoardEntities();
        for (int row = n - 1; row >= 0; row--) {
            for (int col = 0; col < n; col++) {
                int cellNum = row * n + col + 1;
                String val = "_";
                for (IGameEntity e : entities) {
                    if (e.getStart().idx == cellNum) {
                        val = e.getName();
                        break;
                    }
                }

                for (Map.Entry<Player, Cell> entry : pos.entrySet()) {
                    if (entry.getValue().idx == cellNum) {
                        val = entry.getKey().getName();
                        break;
                    }
                }

                System.out.printf("%-4s", val); // print fixed width for alignment
            }
            System.out.println();
        }
    }
}
