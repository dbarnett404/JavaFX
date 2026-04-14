package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        // App heading shown at the top of the form.
        Label titleLabel = new Label("Celsius to Fahrenheit Converter");

        // Input label + text box for Celsius value.
        Label inputLabel = new Label("Celsius:");
        TextField celsiusField = new TextField();
        celsiusField.setPromptText("Enter temperature in Celsius");

        // Action button and output label for the conversion result.
        Button convertButton = new Button("Convert");
        Label resultLabel = new Label("Fahrenheit: ");

        // Run conversion when the user clicks the button.
        convertButton.setOnAction(e -> {
            try {
                // Read and parse the Celsius value from the input field.
                double celsius = Double.parseDouble(celsiusField.getText().trim());

                // Convert using: F = (C * 9/5) + 32.
                double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

                // Show value to 2 decimal places.
                resultLabel.setText(String.format("Fahrenheit: %.2f", fahrenheit));
            } catch (NumberFormatException ex) {
                // Handle non-numeric input gracefully.
                resultLabel.setText("Please enter a valid number.");
            }
        });

        // Vertical layout with spacing/padding for a tidy form.
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(16));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.getChildren().addAll(titleLabel, inputLabel, celsiusField, convertButton, resultLabel);

        // Create the scene
        Scene scene = new Scene(layout, 300, 200);

        // Configure the stage (window)
        primaryStage.setTitle("JavaFX Starter App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // JavaFX app entry point.
    public static void main(String[] args) {
        launch(args);
    }
}