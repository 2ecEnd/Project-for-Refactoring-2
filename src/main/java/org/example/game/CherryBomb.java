package org.example.game;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.util.ArrayList;
import java.util.Iterator;

public class CherryBomb extends Plant{

    private ArrayList<Zombie> roastedZombies;
    transient ImageView powieEffect;

    private final int explosionRadius = 150;

    public CherryBomb(int x, int y,int row,int col) {
        super(x, y, "/assets/anim_cherrybomb.gif", 4,90,68,row,col);
        this.path = getClass().getResource("/assets/anim_cherrybomb.gif").toString();
    }

    @Override
    public void makeImage(GridPane lawn){
        super.makeImage(lawn);
        powieEffect =new ImageView(new Image(getClass().getResource("/assets/powieEffect.gif").toString(),180,160,false,false));
        powieEffect.setX(x-40);
        powieEffect.setY(y-20);
        powieEffect.setVisible(false);
        powieEffect.setDisable(true);
        this.roastedZombies = new ArrayList<Zombie>();
    }

    @Override
    public void attack(Pane pane) {
        pane.getChildren().add(powieEffect);
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(1800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Media explode = new Media(getClass().getResource("/assets/sounds/cherrybomb.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(explode);
            mediaPlayer.setAutoPlay(true);
            mediaPlayer.play();
            img.setVisible(false);
            img.setDisable(true);
            powieEffect.setVisible(true);
            //System.out.println("attacking");
            synchronized (GamePlayController.allZombies)
            {
                Iterator<Zombie> i = GamePlayController.allZombies.iterator();
                while(i.hasNext()) {
                    Zombie x = i.next();
                    if(isInExplosionRange(x))
                    {
                        roastedZombies.add(x);
                        x.roastZombie();
                    }
                }
            }
            for(int j = 0; j<GamePlayController.allPlants.size(); j++)
            {
                if(this==GamePlayController.allPlants.get(j))
                {
                    GamePlayController.allPlants.remove(j);
                    break;
                }
            }
            for(int k = 0; k<roastedZombies.size(); k++)
            {
                for(int m = 0; m<GamePlayController.allZombies.size(); m++)
                {
                    if(this.roastedZombies.get(k)==GamePlayController.allZombies.get(m))
                    {
                        GamePlayController.allZombies.remove(m);
                    }
                }
            }
            removePowieEffect();
        });
        t.start();
    }

    public void removePowieEffect(){
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(1250);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            powieEffect.setVisible(false);
        });
        t.start();
        this.setHp(0);
    }

    private boolean isInExplosionRange(Zombie zombie) {
        double bombCenterX = getX() + width / 2.0;
        double bombCenterY = getY() + height / 2.0;

        double zombieCenterX = zombie.getX() + zombie.width / 2.0;
        double zombieCenterY = zombie.getY() + zombie.height / 2.0;

        double dx = zombieCenterX - bombCenterX;
        double dy = zombieCenterY - bombCenterY;

        return dx * dx + dy * dy <= explosionRadius * explosionRadius;
    }
}
