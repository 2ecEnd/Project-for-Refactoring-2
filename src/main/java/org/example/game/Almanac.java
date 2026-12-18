package org.example.game;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class Almanac {

    private final String basePath = "/almanac";

    @FXML
    private AnchorPane almanacPane;

    @FXML
    private ImageView entry;

    @FXML
    void bucketAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/buc.png"));
    }

    @FXML
    void cherryAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/cher.png"));
    }

    @FXML
    void sunAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/su.png"));
    }

    @FXML
    void walnutAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/wal.png"));
    }

    @FXML
    void jalapenoAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/jal.png"));
    }

    @FXML
    void normalAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/nor.png"));
    }

    @FXML
    void peaAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/pea.png"));
    }

    @FXML
    void repeaterAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/rep.png"));
    }

    @FXML
    void coneAlmanac(MouseEvent event) {
        entry.setImage(ResourceLoader.loadImage(basePath + "/con.png"));
    }


    @FXML
    void glowImage(MouseEvent event) throws IOException {
        Glow glow = new Glow();
        Node source = (Node) event.getSource();
        source.setEffect(glow);
        glow.setLevel(0.4);
    }

    @FXML
    void stopGlowing(MouseEvent event) throws IOException{
        Node source = (Node) event.getSource();
        Glow glow =(Glow) source.getEffect();
        source.setEffect(glow);
        glow.setLevel(0.0);
    }

    @FXML
    void loadPrevMenu(MouseEvent event) throws IOException{
        AnchorPane pane = ResourceLoader.getAnchorPane("/MainPage.fxml");
        almanacPane.getChildren().setAll(pane);
    }
}
