package lld.snake_and_ladder.entities;

public class Player {
    private final String name;
    public Player(String theName){
        this.name = theName;
    }

    public String getName(){
        return this.name;
    }
}
