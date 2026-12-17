package org.example.game;

public class LevelConfig {

    private final int normalZombieCount;
    private final int coneZombieCount;
    private final int bucketZombieCount;

    public LevelConfig(
            int normalZombieCount,
            int coneZombieCount,
            int bucketZombieCount
    ) {
        this.normalZombieCount = normalZombieCount;
        this.coneZombieCount = coneZombieCount;
        this.bucketZombieCount = bucketZombieCount;
    }

    public int getNormalZombieCount() {
        return normalZombieCount;
    }

    public int getConeZombieCount() {
        return coneZombieCount;
    }

    public int getBucketZombieCount() {
        return bucketZombieCount;
    }
}
