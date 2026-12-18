package org.example.game;

public class BucketZombie extends Zombie {
    public BucketZombie(int x, int y, int lane) {
        super(25, 3, "/bucketheadzombie.gif", x, y, 68, 118, lane);
        this.path = ResourceLoader.getPath("/bucketheadzombie.gif");
    }
}
