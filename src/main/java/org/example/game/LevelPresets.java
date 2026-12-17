package org.example.game;

import java.util.List;

public class LevelPresets {

    private static final List<LevelConfig> levelConfigs = List.of(
            new LevelConfig(10, 0, 0),
            new LevelConfig(10, 5, 0),
            new LevelConfig(10, 8, 2),
            new LevelConfig(12, 9, 4),
            new LevelConfig(12, 10, 8)
    );

    public static LevelConfig getLevelConfig(int levelNumber){
        return levelConfigs.get(levelNumber - 1);
    }
}
