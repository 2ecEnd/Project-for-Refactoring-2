package org.example.game;

import javafx.scene.layout.Pane;

public class ZombieFactory {

    public static Zombie createZombie(ZombieType zombieType, Pane pane, int laneNumber) {
        int x = 1024;
        int y = (laneNumber * 100) + 50;

        Zombie zombie;
        switch (zombieType){
            case NORMAL:
                zombie = new NormalZombie(x, y, laneNumber);
                break;
            case CONE:
                zombie = new ConeZombie(x, y, laneNumber);
                break;
            case BUCKET:
                zombie = new BucketZombie(x, y, laneNumber);
                break;
            default:
                throw new IllegalStateException("Unknown zombie type");
        }

        zombie.makeImage(pane);
        return zombie;
    }
}
