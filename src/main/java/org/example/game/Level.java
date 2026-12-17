package org.example.game;

import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Level {

    private int totalZombies;
    private ArrayList<ZombieType> availableZombies;
    private ArrayList<ZombieType> zombieList1;
    private ArrayList<ZombieType> zombieList2;

    public Level(LevelConfig levelConfig){
        this.availableZombies = new ArrayList<ZombieType>();
        this.zombieList1 = new ArrayList<ZombieType>();
        this.zombieList2 = new ArrayList<ZombieType>();

        totalZombies = levelConfig.getNormalZombieCount() +
                levelConfig.getConeZombieCount() +
                levelConfig.getBucketZombieCount();

        for(int i = 0; i < levelConfig.getNormalZombieCount(); i++)  {
            this.availableZombies.add(ZombieType.NORMAL);
        }
        for(int i = 0; i < levelConfig.getConeZombieCount(); i++)  {
            this.availableZombies.add(ZombieType.CONE);
        }
        for(int i = 0; i < levelConfig.getBucketZombieCount(); i++)  {
            this.availableZombies.add(ZombieType.BUCKET);
        }

        Collections.shuffle(availableZombies);
        for(int i = 0; i < availableZombies.size(); i++) {
            if(i % 2 == 0) {
                this.zombieList1.add(availableZombies.get(i));
            }
            else {
                this.zombieList2.add(availableZombies.get(i));
            }
        }
    }

    public ArrayList<ZombieType> getZombieList1()
    {
        return(this.zombieList1);
    }

    public ArrayList<ZombieType> getZombieList2()
    {
        return(this.zombieList2);
    }

    public static void spawnZombie(ZombieType zombieType, Pane pane, int laneNumber)
    {
        Zombie zombie = ZombieFactory.createZombie(zombieType, pane, laneNumber);
        GamePlayController.allZombies.add(zombie);
        zombie.moveZombie();
    }

    public int getTotalZombies()
    {
        return(this.totalZombies);
    }

}
