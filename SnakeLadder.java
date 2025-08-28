package lld.snake_and_ladder;

import lld.snake_and_ladder.config.Constants;
import lld.snake_and_ladder.entities.Board;
import lld.snake_and_ladder.exceptions.IllegalEntityException;
import lld.snake_and_ladder.exceptions.NoPlayerAvailableException;

import java.util.Scanner;

public class SnakeLadder {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IllegalEntityException, NoPlayerAvailableException, InterruptedException {
        printWelcome();
        GameInit.GameInitBuilder gameBuilder = new GameInit.GameInitBuilder();
        addPlayers(gameBuilder);
        System.out.println();
        addDices(gameBuilder);
        System.out.println();
        createBoard(gameBuilder);
        System.out.println();
        GameEngine game = new GameEngine(gameBuilder.build());
        game.startGame();
        printEnd();
    }

    private static void createBoard(GameInit.GameInitBuilder gameBuilder) throws IllegalEntityException {
        System.out.println("What is the size(n) of the board ? Board is n*n.");
        int n = scanner.nextInt();
        scanner.nextLine();
        Board.BoardBuilder boardBuilder = new Board.BoardBuilder(n);
        System.out.println("We can setup a default board with snakes and ladders. Would you like to customize?[YES/NO]");
        String ans = scanner.nextLine();
        if(ans.equalsIgnoreCase("no")){
            for(int i=0; i<n; i+=2){
                boardBuilder.addGameEntity("SNAKE").addGameEntity("LADDER");
            }
        }else{
            System.out.println("We recommend adding at most size(n) entities to the board.");
            int entitiesAdded = 0;
            while(entitiesAdded <= n){
                System.out.println("Choose entities from below list: ");
                for(String ent: Constants.GAME_ENTITIES){
                    System.out.print(ent+"\t");
                }
                System.out.println();
                String entity = scanner.nextLine();
                boardBuilder.addGameEntity(entity);
                System.out.println("Add more entities? [YES/NO]");
                ans = scanner.nextLine();
                entitiesAdded++;
                if(ans.equalsIgnoreCase("NO")){
                    break;
                }
            }
        }
        gameBuilder.setBoard(boardBuilder.build());
    }

    private static void addDices(GameInit.GameInitBuilder gameBuilder) {
        int numPlayers = gameBuilder.getPlayers().size();
        int diceRecommend = (int)Math.pow(numPlayers, (double) 1 /2);
        System.out.println("We recommend playing with "+ diceRecommend + " dice(s)");
        System.out.println("How many dices would you like to play with?");
        int numDices = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Default dice is of 6 sides. Do you want to play with a different sides count?[YES/NO]");
        String ans = scanner.nextLine();
        if(ans.equalsIgnoreCase("yes")){
            System.out.println("Please enter the num of sides of the dice");
            int numOfSides = scanner.nextInt();
            scanner.nextLine();
            for(int i=0; i<numDices; i++){
                gameBuilder.addDice(numOfSides);
            }
        }else{
            System.out.println("Great, we will play with 6 sides dice!");
            for(int i=0; i<numDices; i++){
                gameBuilder.addDice();
            }
        }
    }

    private static void addPlayers(GameInit.GameInitBuilder gameBuilder) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many players are going to play : ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine();
        for(int i=0; i<numPlayers; i++){
            System.out.print("Please enter Player"+(i+1)+" name: ");
            gameBuilder.addPlayer(scanner.nextLine());
        }
    }


    public static void printWelcome(){
        System.out.println();
        System.out.println("Welcome to Snake and Ladder Game!");
        System.out.println("Sponsored by SGN Members");
        System.out.println();
    }

    public  static void printEnd(){
        System.out.println("Thanks for playing the game! See you next time");
        System.out.println();
    }
}
