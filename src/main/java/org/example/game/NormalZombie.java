package org.example.game;

import javafx.scene.layout.Pane;

public class NormalZombie extends Zombie{
    public NormalZombie(int x, int y, int lane) {
        super(7, 1, "/normalzombie.gif", x, y, 68, 118, lane);
        this.path = ResourceLoader.getPath("/normalzombie.gif");
    }
}
