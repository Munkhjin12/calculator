package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class mainController {

    @FXML
    private Label lblExpression;
    @FXML
    private Label lblResult;

    private double number1 = 0;
    private String operator = "";
    private boolean isStartNumber = true;

    @FXML
    void onNumberClick(ActionEvent event) {
        String number = ((Button) event.getSource()).getText();
        
        if (isStartNumber || lblResult.getText().equals("0") || lblResult.getText().equals("Aldaa!")) {
            lblResult.setText("");
            isStartNumber = false;
        }
        
        if (number.equals(".") && lblResult.getText().contains(".")) {
            return;
        }
        
        lblResult.setText(lblResult.getText() + number);
    }

    @FXML
    void onOperatorClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("Aldaa!")) {
            return;
        }
        
        number1 = Double.parseDouble(currentText);
        operator = ((Button) event.getSource()).getText();
        
        if (number1 % 1 == 0) {
            lblExpression.setText((long) number1 + " " + operator);
        } else {
            lblExpression.setText(number1 + " " + operator);
        }
        
        isStartNumber = true;
    }

    @FXML
    void onEqualClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("Aldaa!") || operator.isEmpty()) {
            return;
        }
        
        double number2 = Double.parseDouble(currentText);
        double result = 0;
        
        switch (operator) {
            case "+":
                result = number1 + number2;
                break;
            case "-":
                result = number1 - number2;
                break;
            case "*":
                result = number1 * number2;
                break;
            case "/":
                if (number2 == 0) {
                    lblResult.setText("Aldaa!");
                    lblExpression.setText("");
                    operator = "";
                    isStartNumber = true;
                    return;
                }
                result = number1 / number2;
                break;
            default:
                return;
        }
        
        String n1Str = (number1 % 1 == 0) ? String.valueOf((long) number1) : String.valueOf(number1);
        String n2Str = (number2 % 1 == 0) ? String.valueOf((long) number2) : String.valueOf(number2);
        lblExpression.setText(n1Str + " " + operator + " " + n2Str + " =");
        
        if (result % 1 == 0) {
            lblResult.setText(String.valueOf((long) result));
        } else {
            lblResult.setText(String.valueOf(result));
        }
        
        operator = "";
        isStartNumber = true;
    }

    @FXML
    void onClearClick(ActionEvent event) {
        lblExpression.setText("");
        lblResult.setText("0");
        number1 = 0;
        operator = "";
        isStartNumber = true;
    }

    @FXML
    void onDeleteClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (!currentText.isEmpty() && !currentText.equals("0") && !currentText.equals("Aldaa!")) {
            String newText = currentText.substring(0, currentText.length() - 1);
            if (newText.isEmpty() || newText.equals("-")) {
                lblResult.setText("0");
                isStartNumber = true;
            } else {
                lblResult.setText(newText);
            }
        }
    }

    @FXML
    void onToggleSignClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("0") || currentText.equals("Aldaa!")) return;
        
        double value = Double.parseDouble(currentText) * -1;
        if (value % 1 == 0) {
            lblResult.setText(String.valueOf((long) value));
        } else {
            lblResult.setText(String.valueOf(value));
        }
    }

    @FXML
    void onSquareClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("Aldaa!")) return;
        
        double value = Double.parseDouble(currentText);
        double result = value * value;
        
        lblExpression.setText(currentText + "² =");
        if (result % 1 == 0) {
            lblResult.setText(String.valueOf((long) result));
        } else {
            lblResult.setText(String.valueOf(result));
        }
        isStartNumber = true;
    }

    @FXML
    void onSinClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("Aldaa!")) return;
        
        double value = Double.parseDouble(currentText);
        double result = Math.sin(Math.toRadians(value));
        
        lblExpression.setText("sin(" + currentText + ") =");
        lblResult.setText(String.valueOf(result));
        isStartNumber = true;
    }

    @FXML
    void onCosClick(ActionEvent event) {
        String currentText = lblResult.getText();
        if (currentText.isEmpty() || currentText.equals("Aldaa!")) return;
        
        double value = Double.parseDouble(currentText);
        double result = Math.cos(Math.toRadians(value));
        
        lblExpression.setText("cos(" + currentText + ") =");
        lblResult.setText(String.valueOf(result));
        isStartNumber = true;
    }
}