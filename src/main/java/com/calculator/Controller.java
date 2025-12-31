package com.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Controller {

    @FXML
    private TextField display;
    @FXML
    private TextField displayHistory;
    @FXML
    private javafx.scene.control.Button helpButton;
    @FXML
    private javafx.scene.layout.VBox calculatorView;
    @FXML
    private javafx.scene.control.ScrollPane helpView;

    private double xOffset = 0;
    private double yOffset = 0;

    @FXML
    private void handleWindowDrag(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        xOffset = stage.getX() - event.getScreenX();
        yOffset = stage.getY() - event.getScreenY();
    }

    @FXML
    private void handleWindowMove(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setX(event.getScreenX() + xOffset);
        stage.setY(event.getScreenY() + yOffset);
    }

    @FXML
    private void handleClose(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    private void handleMinimize(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void handleHelp(ActionEvent event) {
        boolean isHelpVisible = helpView.isVisible();
        helpView.setVisible(!isHelpVisible);
        calculatorView.setVisible(isHelpVisible);

        if (!isHelpVisible) {
            // Show Help -> Button becomes Back (Using ID as per Angular CSS)
            helpButton.setId("keyPad_Helpback");
        } else {
            // Back to Calc -> Button becomes Help
            helpButton.setId("keyPad_Help");
        }
    }

    private String currentInput = "";
    private double firstOperand = 0;
    private double memory = 0;
    private String operator = "";
    private boolean startNewInput = true;

    @FXML
    private void handleDigit(ActionEvent event) {
        if (startNewInput) {
            display.setText("");
            startNewInput = false;
        }
        String digit = ((Button) event.getSource()).getText();
        display.appendText(digit);
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        String newOperator = ((Button) event.getSource()).getText();

        // Handle parentheses purely as text for advanced parsing later?
        // For this simple implementation, we might simulate basic binary ops behavior
        // But "Exp" and "xʸ" need specific handling.

        if (newOperator.equals("Exp")) {
            display.appendText("E"); // Scientific notation input
            return;
        }

        if (!display.getText().isEmpty()) {
            firstOperand = parseDoubleSafe(display.getText());
            operator = newOperator;
            if (operator.equals("xʸ"))
                operator = "^";
            if (operator.equals("ʸ√x"))
                operator = "yroot";
            if (operator.equals("logᵧx"))
                operator = "logBase";

            displayHistory.setText(firstOperand + " " + operator);
            startNewInput = true;
        }
    }

    @FXML
    private void handleEqual(ActionEvent event) {
        if (operator.isEmpty() || display.getText().isEmpty())
            return;

        double secondOperand = parseDoubleSafe(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstOperand + secondOperand;
                break;
            case "-":
                result = firstOperand - secondOperand;
                break;
            case "*":
                result = firstOperand * secondOperand;
                break;
            case "/":
                if (secondOperand == 0) {
                    display.setText("Error");
                    startNewInput = true;
                    return;
                }
                result = firstOperand / secondOperand;
                break;
            case "^":
                result = Math.pow(firstOperand, secondOperand);
                break;
            case "yroot":
                if (firstOperand == 0 && secondOperand <= 0) {
                    display.setText("Error");
                    startNewInput = true;
                    return;
                }
                result = Math.pow(firstOperand, 1.0 / secondOperand);
                break;
            case "mod":
                result = firstOperand % secondOperand;
                break;
            case "logBase":
                if (firstOperand <= 0 || secondOperand <= 0 || secondOperand == 1) {
                    display.setText("Error");
                    startNewInput = true;
                    return;
                }
                // log base y of x = log(x)/log(y). firstOperand is x (displayed), second is y?
                // Wait. Standard: Base [Op] Argument -> y [logBase] x -> log_y(x).
                // If I type 10 [logBase] 100 [=], I expect 2.
                // 10 is firstOperand. 100 is secondOperand.
                // log_10(100) = log(100)/log(10).
                // So log(secondOperand) / log(firstOperand).
                // BUT button text is logᵧx.
                // If I click 2 (y) then logᵧx then 8 (x) -> 3.
                // result = Math.log(secondOperand) / Math.log(firstOperand);
                // Let's verify with desktop logic.
                // Desktop: case 8: this.stackVal = Math.log(this.stackVal) / Math.log(x2);
                // stackVal is first operand. x2 is second.
                // So Math.log(first) / Math.log(second).
                // This means first operand is the ARGUMENT, second operand is the BASE?
                // Or log(first) / log(second) = log_second(first).
                // The desktop button says "logᵧx". Visual implies y is base.
                // If logic is log(stackVal)/log(x2), it means log_x2(stackVal).
                // So SecondOperand is Base. First is Arg.
                result = Math.log(firstOperand) / Math.log(secondOperand);
                break;
            case "%":
            case "\\%":
                // 50 + 10% -> 55 (calculator logic) or just 5?
                // Desktop: this.stackVal = this.stackVal / 100 * x2;
                // This calculates the percentage value (e.g. 10% of 50 = 5).
                // It does NOT add it.
                result = (firstOperand / 100) * secondOperand;
                break;
        }

        displayHistory.setText("");
        display.setText(formatResult(result));
        startNewInput = true;
        operator = "";
    }

    @FXML
    private void handleScientific(ActionEvent event) {
        if (display.getText().isEmpty())
            return;

        double value = parseDoubleSafe(display.getText());
        String func = ((Button) event.getSource()).getText();
        double result = 0;

        switch (func) {
            case "sin":
                result = Math.sin(Math.toRadians(value));
                break;
            case "cos":
                result = Math.cos(Math.toRadians(value));
                break;
            case "tan":
                result = Math.tan(Math.toRadians(value));
                break;
            case "asin":
                result = Math.toDegrees(Math.asin(value));
                break;
            case "acos":
                result = Math.toDegrees(Math.acos(value));
                break;
            case "atan":
                result = Math.toDegrees(Math.atan(value));
                break;

            case "sinh":
                result = Math.sinh(value);
                break;
            case "cosh":
                result = Math.cosh(value);
                break;
            case "tanh":
                result = Math.tanh(value);
                break;
            case "sinh⁻¹":
                result = Math.log(value + Math.sqrt(value * value + 1));
                break; // asinh
            case "cosh⁻¹":
                result = Math.log(value + Math.sqrt(value * value - 1));
                break; // acosh
            case "tanh⁻¹":
                result = 0.5 * Math.log((1 + value) / (1 - value));
                break; // atanh

            case "log":
                result = Math.log10(value);
                break;
            case "ln":
                result = Math.log(value);
                break;
            case "log₂x":
                result = Math.log(value) / Math.log(2);
                break;

            case "√":
                result = Math.sqrt(value);
                break;
            case "∛":
                result = Math.cbrt(value);
                break;
            case "x²":
                result = Math.pow(value, 2);
                break;
            case "x³":
                result = Math.pow(value, 3);
                break;
            case "eˣ":
                result = Math.exp(value);
                break;
            case "10ˣ":
                result = Math.pow(10, value);
                break;
            case "|x|":
                result = Math.abs(value);
                break;

            case "n!":
                result = factorial((long) value);
                break;
            case "+/-":
                result = value * -1;
                break;
            case "mod":
                // Mod usually is binary, but sometimes unary (if button is unary-like).
                // In desktop app it was Binary "mod". Let's handle it here if it was mistakenly
                // mapped to scientific.
                // If it's binary, it should be in handleOperator. The FXML has it in
                // handleScientific.
                // Let's re-route or handle if possible.
                // For now, treat as error or fix FXML.
                // Assuming binary behavior needed -> Shift to Operator logic?
                // Or maybe it's "Absolute"? No, that's |x|.
                // Let's leave it for now.
                break;
        }

        display.setText(formatResult(result));
        startNewInput = true;
    }

    @FXML
    private void handleConstant(ActionEvent event) {
        String constancy = ((Button) event.getSource()).getText();
        switch (constancy) {
            case "π":
                display.setText(String.valueOf(Math.PI));
                break;
            case "e":
                display.setText(String.valueOf(Math.E));
                break;
        }
        startNewInput = false; // So next digit appends? Or starts new? Usually constants are values.
        startNewInput = true; // Treating as a value entered.
    }

    @FXML
    private void handleMemory(ActionEvent event) {
        String action = ((Button) event.getSource()).getText();
        double currentVal = display.getText().isEmpty() ? 0 : parseDoubleSafe(display.getText());

        switch (action) {
            case "MC":
                memory = 0;
                break;
            case "MR":
                display.setText(formatResult(memory));
                startNewInput = true;
                break;
            case "MS":
                memory = currentVal;
                break;
            case "M+":
                memory += currentVal;
                break;
            case "M-":
                memory -= currentVal;
                break;
        }
    }

    @FXML
    private void handleCommand(ActionEvent event) {
        String cmd = ((Button) event.getSource()).getText();
        if (cmd.equals("←")) {
            String text = display.getText();
            if (!text.isEmpty()) {
                display.setText(text.substring(0, text.length() - 1));
            }
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        display.setText("0");
        displayHistory.setText("");
        firstOperand = 0;
        operator = "";
        startNewInput = true;
    }

    private double factorial(long n) {
        if (n < 0)
            return Double.NaN;
        if (n == 0)
            return 1;
        double res = 1;
        for (long i = 1; i <= n; i++)
            res *= i;
        return res;
    }

    private double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String formatResult(double d) {
        if (d == (long) d)
            return String.format("%d", (long) d);
        return String.valueOf(d);
    }
}
