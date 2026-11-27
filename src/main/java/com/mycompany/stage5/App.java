
package com.mycompany.stage5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private TextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @Override
    public void start(Stage stage) {

        // Main Layout
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #172554;");

        // Calculator Display
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(70);
        display.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-background-color: white;" +
            "-fx-text-fill: black;"
        );

        // Button Layout
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        String[][] buttons = {
            {"C", "DEL", "%", "/"},
            {"7", "8", "9", "*"},
            {"4", "5", "6", "-"},
            {"1", "2", "3", "+"},
            {"0", ".", "=", ""}
        };

        // Create Buttons
        for (int row = 0; row < buttons.length; row++) {

            for (int col = 0; col < buttons[row].length; col++) {

                String value = buttons[row][col];

                if (value.isEmpty()) {
                    continue;
                }

                Button button = new Button(value);

                button.setPrefSize(65, 60);

                button.setStyle(
                    "-fx-background-color: #334155;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-size: 18px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-radius: 10;"
                );

                if ("+-*/=%".contains(value) &&
                    value.length() == 1) {

                    button.setStyle(
                        "-fx-background-color: #2563eb;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;"
                    );
                }

                if (value.equals("C")) {
                    button.setStyle(
                        "-fx-background-color: #dc2626;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
                    );
                }

                button.setOnAction(e -> handleButton(value));

                grid.add(button, col, row);
            }
        }

        root.getChildren().addAll(display, grid);

        Scene scene = new Scene(root, 350, 450);

        stage.setTitle("Jemal's Calculator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    // Button Function
    private void handleButton(String value) {

        if (value.matches("[0-9]")) {

            if (startNewNumber || display.getText().equals("0")) {
                display.setText(value);
                startNewNumber = false;
            } else {
                display.appendText(value);
            }

        } else if (value.equals(".")) {

            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.appendText(".");
            }

        } else if (value.equals("C")) {

            display.setText("0");
            firstNumber = 0;
            operator = "";
            startNewNumber = true;

        } else if (value.equals("DEL")) {

            if (!startNewNumber) {
                String text = display.getText();

                if (text.length() > 1) {
                    display.setText(text.substring(0, text.length() - 1));
                } else {
                    display.setText("0");
                }
            }

        } else if (value.equals("%")) {

            double number = Double.parseDouble(display.getText());
            display.setText(formatResult(number / 100));
            startNewNumber = true;

        } else if (value.equals("=")) {

            calculate();

        } else {

            firstNumber = Double.parseDouble(display.getText());
            operator = value;
            startNewNumber = true;
        }
    }

    // Calculation Function
    private void calculate() {

        if (operator.isEmpty() || startNewNumber) {
            return;
        }

        double secondNumber = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":

                if (secondNumber == 0) {
                    display.setText("Cannot divide by zero");
                    operator = "";
                    startNewNumber = true;
                    return;
                }

                result = firstNumber / secondNumber;
                break;
        }

        display.setText(formatResult(result));

        operator = "";
        startNewNumber = true;
    }

    // Remove unnecessary decimal zeros
    private String formatResult(double result) {

        if (Double.isFinite(result) &&
            result == Math.floor(result) &&
            Math.abs(result) < 1e15) {

            return String.format("%.0f", result);
        }

        return String.valueOf(result);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
