package com.safenest.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles lazy loading and swapping of content views inside the main layout.
 */
public final class AppNavigator {

    private static final Map<View, Node> CACHE = new HashMap<>();
    private final StackPane contentHost;

    public AppNavigator(StackPane contentHost) {
        this.contentHost = contentHost;
    }

    public void navigate(View view) {
        Node node = CACHE.computeIfAbsent(view, this::loadView);
        if (node != null) {
            contentHost.getChildren().setAll(node);
        }
    }

    private Node loadView(View view) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(view.getFxmlPath()));
            return loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load view: " + view, e);
        }
    }
}

