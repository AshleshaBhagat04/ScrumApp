package com.runtimeTerror.scrumApp;

import com.runtimeTerror.scrumApp.controllers.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.Modality;
import model.*;

import java.io.IOException;

/**
 * Main Class
 * @author Thomas Breimer, Guy Tallent, Kevin Welch
 */

public class Main extends Application {
    private MainScenesController controller;
    private Backlog backlog;
    private Sprint sprint;
    private SprintArchive archive;
    private Classroom classroom;
    private String userRole;
    private String username;

    private Stage mainStage;

    @Override
    public void start(Stage stage) {
        try {
            mainStage = stage;

            // Login Window
            startLogin();

            // Main Window
            startMainScene();

        } catch(Exception e){
            e.printStackTrace();
        }

    }

    /**
     * Starts the login process
     */
    public void startLogin() throws IOException {
        FXMLLoader loginLoader = new FXMLLoader(getClass().getResource("/com/runtimeTerror/scrumApp/loginDialog.fxml"));
        Parent loginRoot = (Parent) loginLoader.load();
        LoginDialogController loginController = (LoginDialogController) loginLoader.getController();
        loginController.setMain(this);

        Scene loginScene = new Scene(loginRoot);
        Stage loginStage = new Stage();

        loginStage.setResizable(false);
        loginStage.getIcons().add(new Image(getClass().getResourceAsStream("icon.png")));
        loginStage.initModality(Modality.APPLICATION_MODAL);
        loginStage.setScene(loginScene);
        loginStage.setTitle("Runtime Terror Login");
        loginStage.showAndWait();
    }

    public void startMainScene() throws IOException {
        this.backlog = new Backlog(0);
        this.sprint = new Sprint("Unnamed Sprint", 0);
        this.archive = new SprintArchive(0);
        this.classroom = new Classroom();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("mainScenes.fxml"));
        Parent root = loader.load();
        controller = (MainScenesController) loader.getController();

        System.out.println("Loading information from database..");

        controller.setObjects(backlog, sprint, archive, classroom, this, userRole, username);
        controller.setUserRole(userRole);

        Scene scene = new Scene(root);
        mainStage.setScene(scene);
        mainStage.setResizable(false);
        mainStage.setTitle("Runtime Terror Task Manager™");
        mainStage.getIcons().add(new Image(getClass().getResourceAsStream("icon.png")));

        mainStage.show();
    }

    /**
     * Sets the role of the user. Called by LoginDialogController upon login
     * @param role "Student" or "Professor"
     * @param username name of person who logged in
     */
    public void setRole(String role, String username) {
        this.userRole = role;
        this.username = username;
    }

    /**
     * Closes the main stage
     */
    public void closeMainStage() {
        mainStage.close();
    }

    /**
     *
     * @return the user role
     */
    public String getRole() {
        return userRole;
    }

    public static void main(String[] args) {
        launch(args);
    }
}