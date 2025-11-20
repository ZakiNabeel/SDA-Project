package com.safenest.app;

import com.safenest.controller.login.LoginController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Entry point for the SafeNest Smart Home Security System UI.
 */
public class SafeNestApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        showLogin(primaryStage);
    }

    public static void main(String[] args) {
        launch();
    }

    private void showLogin(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SafeNestApplication.class.getResource("/com/safenest/view/LoginView.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 420, 420);
        scene.getStylesheets().add(
                SafeNestApplication.class.getResource("/com/safenest/styles/main.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("SafeNest · Login");

        LoginController controller = loader.getController();
        controller.setOnAuthenticated(() -> {
            try {
                showMainWindow(stage);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        });

        stage.show();
    }

    private void showMainWindow(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SafeNestApplication.class.getResource("/com/safenest/view/MainLayout.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 1280, 800);
        scene.getStylesheets().add(
                SafeNestApplication.class.getResource("/com/safenest/styles/main.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("SafeNest Smart Home Security System");
    }
}

