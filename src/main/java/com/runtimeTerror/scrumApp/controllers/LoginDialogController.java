package com.runtimeTerror.scrumApp.controllers;

import com.runtimeTerror.scrumApp.Main;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * Controller for the login dialog
 *
 * @author Thomas Breimer
 * @version 5/29/23
 */
public class LoginDialogController {

    public TextField UsernameField;

    public Button StudentLogin;
    public Button ProfLogin;
    public Button ReturnButton;

    private Main mainApp;

    private static String PROFESSOR = "Professor";
    private static String STUDENT = "Student";

    public void setMain(Main main) {
        this.mainApp = main;
    }

    /**
     * Opens the professor username box
     * @param mouseEvent
     */
    public void activateProfBox(MouseEvent mouseEvent) {
        StudentLogin.setVisible(false);
        UsernameField.setVisible(true);
        UsernameField.setPromptText("Professor Username");

        ProfLogin.setText("Login");
        ProfLogin.setOnMouseClicked(this::loginAsProfessor);
        ReturnButton.setVisible(true);
    }

    /**
     * Opens the student username box
     * @param mouseEvent
     */
    public void activateStudentBox(MouseEvent mouseEvent) {
        UsernameField.setVisible(true);
        UsernameField.setPromptText("Student Username");

        StudentLogin.setVisible(false);
        ProfLogin.setText("Login");
        ProfLogin.setOnMouseClicked(this::studentLogin);
        ReturnButton.setVisible(true);
    }

    /**
     * Logs the user in as a student
     * @param mouseEvent
     */
    public void studentLogin(MouseEvent mouseEvent) {
        mainApp.setRole(STUDENT, UsernameField.getText());
        Stage stage = (Stage) UsernameField.getScene().getWindow();
        stage.close();
    }

    /**
     * Logs the user in as a professor
     * @param mouseEvent
     */
    public void loginAsProfessor(MouseEvent mouseEvent) {
        mainApp.setRole(PROFESSOR, UsernameField.getText());
        Stage stage = (Stage) ProfLogin.getScene().getWindow();
        stage.close();
    }

    /**
     * Returns to the multi option login screen
     * @param mouseEvent
     */
    public void returnToLogin(MouseEvent mouseEvent) {
        UsernameField.setVisible(false);
        StudentLogin.setVisible(true);

        StudentLogin.setText("Login as Student");
        StudentLogin.setOnMouseClicked(this::activateStudentBox);
        ProfLogin.setVisible(true);

        ProfLogin.setText("Login as Professor");
        ProfLogin.setOnMouseClicked(this::activateProfBox);
        ReturnButton.setVisible(false);
    }
}
