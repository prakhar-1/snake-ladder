package lld.snake_and_ladder.config;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static java.util.Map.entry;

public class Constants {
    public static int MAX_DICE_SIDES = 10;
    public static int MIN_BOARD_SIZE = 10;
    public static int MAX_BOARD_SIZE = 100;
    public static List<String> GAME_ENTITIES = Arrays.asList("SNAKE", "LADDER", "WHITE_HORSE", "BLACK_HORSE");
    public static Map<String, Boolean> ENTITY_TYPE = Map.ofEntries(
                    entry("SNAKE", false),
                    entry("LADDER", true),
                    entry("WHITE_HORSE", true),
                    entry("BLACK_HORSE", false));
}
