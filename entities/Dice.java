package lld.snake_and_ladder.entities;

import lld.snake_and_ladder.config.Constants;
import java.util.Random;

public class Dice {
    public int sides;
    public Dice(){
        sides = 6;
    }

    public Dice(int sides){
        if(sides<1 || sides> Constants.MAX_DICE_SIDES){
            throw new IllegalArgumentException("Number of sides must be at least 1 and atmost "+  Constants.MAX_DICE_SIDES);
        }
        this.sides = sides;
    }

    public int roll(){
        return new Random().nextInt(sides) + 1;
    }
}
