package lld.snake_and_ladder.exceptions;

public class IllegalEntityException extends Exception{
    public IllegalEntityException(boolean isGood){
        if(isGood){
            System.out.println("This is not a good entity since it is teleporting you to a lower cell!");
        }else{
            System.out.println("This is a good entity since it is teleporting you to a upper cell!");
        }
    }
}
