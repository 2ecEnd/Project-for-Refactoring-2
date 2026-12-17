package org.example.game;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Sun extends GameElements{
    private int x;
    private int y;
    private final int fadingTimeout;
    private final int fallingThreshold = 550;
    private final int fallingSpeed = 1;
    private final int cost = 25;

    public Sun(int x, int y, boolean fallingSun)
    {
        super(x, y, "/assets/sun.png", 50, 50);
//      super.makeImage();

        if(fallingSun) fadingTimeout =14000;
        else fadingTimeout =5000;
        disappearAfterTime();
    }
    public void disappearAfterTime(){
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(fadingTimeout);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            img.setVisible(false);
            img.setDisable(true);
        });
        t.start();
    }

    @Override
    public void makeImage(Pane p)
    {
        super.makeImage(p);
        this.img.setOnMouseClicked(e->{
            this.img.setVisible(false);
            this.img.setDisable(true);
            GamePlayController.updateSunCount(cost);
        });

    }

    public void moveSun()
    {
        if(getY() <= fallingThreshold)
        {
            setY(getY() + fallingSpeed);
        }
    }

    public void dropSun()
    {
        Timeline animation = new Timeline(new KeyFrame(Duration.millis(12),e -> moveSun()));
        animation.setCycleCount(550);
        animation.play();
        GamePlayController.animationTimelines.add(animation);
    }


}
