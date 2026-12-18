package org.example.game;

import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;

import java.io.IOException;
import java.net.URL;

public final class ResourceLoader {

    private static final String basePath = "/assets";

    private ResourceLoader() {}

    public static URL getUrl(String resourcePath) {
        URL resource = ResourceLoader.class.getResource(basePath + resourcePath);

        if (resource == null) {
            throw new IllegalArgumentException("Image resource not found: " + basePath + resourcePath);
        }

        return resource;
    }

    public static String getPath(String resourcePath) {
        return getUrl(resourcePath).toString();
    }

    public static Image loadImage(String imagePath) {
        return new Image(getPath(imagePath));
    }

    public static Image loadImage(
            String imagePath,
            double requestedWidth,
            double requestedHeight,
            boolean preserveRatio,
            boolean smooth) {
        return new Image(getPath(imagePath), requestedWidth, requestedHeight, preserveRatio, smooth);
    }

    public static ImageView loadImageView(String imageViewPath) {
        return new ImageView(new Image(getPath(imageViewPath)));
    }

    public static ImageView loadImageView(
            String imageViewPath,
            double requestedWidth,
            double requestedHeight,
            boolean preserveRatio,
            boolean smooth) {
        return new ImageView(new Image(getPath(imageViewPath), requestedWidth, requestedHeight, preserveRatio, smooth));
    }

    public static Media loadMedia(String mediaPath) {
        return new Media(getPath(mediaPath));
    }

    public static AnchorPane getAnchorPane(String resourcePath) throws IOException {
        return FXMLLoader.load(ResourceLoader.class.getResource(resourcePath));
    }
}
