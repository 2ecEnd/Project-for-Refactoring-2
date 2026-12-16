package org.example.game;

public class ConeZombie extends Zombie {
    public ConeZombie(int x, int y, int lane) {
        super(14, 1, "/assets/coneheadzombie.gif", x, y, 133, 122, lane);

        this.reachDistance = 25;
        this.path = getClass().getResource("/assets/coneheadzombie.gif").toString();
    }
}
