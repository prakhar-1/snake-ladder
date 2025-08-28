package lld.snake_and_ladder.exceptions;

public class NoPlayerAvailableException extends Exception {
    public NoPlayerAvailableException(){
        System.out.println("No Players is available to play!");
    }
}
