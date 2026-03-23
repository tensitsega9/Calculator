import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;
public class Calculator {
    int boardwidth = 360;
    int boardheight = 420;
    Color darkGray = new Color(80, 80, 80);
    Color lightGray = new Color(212, 212, 210);
    Color orange = new Color(255, 149, 0);
    String[] buttons = {
            "AC", "+/-", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "=" 
    };
    String[] topSymbols = {"AC", "+/-", "%", "√"};
    String[] rightSymbols = {"/", "*", "-", "+", "="};
    JFrame frame = new JFrame("Calculator");
    JLabel display = new JLabel();
    String num1 = "0";
    String num2 = null;
    String operator = null;
    Calculator() {
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        display.setBackground(darkGray);
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Arial", Font.PLAIN, 50));
        display.setHorizontalAlignment(JLabel.RIGHT);
        display.setText("0");
        display.setOpaque(true);
        display.setPreferredSize(new Dimension(boardwidth, 80));
        frame.add(display, BorderLayout.NORTH);

        JPanel buttonsPanel = new JPanel(new GridLayout(5, 4, 2, 2));
        buttonsPanel.setBackground(lightGray);
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.setFocusable(false);
            button.setBorder(new LineBorder(Color.BLACK));

            if (Arrays.asList(topSymbols).contains(text)) {
                button.setBackground(lightGray);
                button.setForeground(Color.BLACK);
            } else if (Arrays.asList(rightSymbols).contains(text)) {
                button.setBackground(orange);
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(darkGray);
                button.setForeground(Color.WHITE);
            }
            button.addActionListener(e -> handleButton(e));
            buttonsPanel.add(button);
        }
        frame.add(buttonsPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    void handleButton(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        String value = button.getText();

        if (Arrays.asList(topSymbols).contains(value)) {
            if (value.equals("AC")) {
                clearAll();
                display.setText("0");
            } else if (value.equals("+/-")) {
                double num = Double.parseDouble(display.getText());
                num *= -1;
                updateCurrentValue(removeZeroDecimal(num));
            } else if (value.equals("%")) {
                double num = Double.parseDouble(display.getText());
                num /= 100;
                updateCurrentValue(removeZeroDecimal(num));
            } else if (value.equals("√")) {
                double num = Double.parseDouble(display.getText());
                if (num < 0) {
                    display.setText("Error");
                    clearAll();
                } else {
                    updateCurrentValue(removeZeroDecimal(Math.sqrt(num)));
                }
            }
        } else if (Arrays.asList(rightSymbols).contains(value)) {
            if (value.equals("=")) {
                if (operator != null && num2 != null) {
                    calculate();
                }
            } else {
                if (operator == null) {
                    num1 = display.getText();
                    operator = value;
                    display.setText("0");
                } else if (num2 != null) {
                    calculate();
                    operator = value;
                    display.setText("0");
                } else {
                    operator = value; // Change operator if already selected
                }
            }
        } else {
            if (value.equals(".")) {
                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else {
                if (display.getText().equals("0")) {
                    display.setText(value);
                } else {
                    display.setText(display.getText() + value);
                }
            }
            
            // Sync with variables
            if (operator == null) {
                num1 = display.getText();
            } else {
                num2 = display.getText();
            }
        }
    }

    // Helper to update the display and the correct variable (num1 or num2)
    void updateCurrentValue(String val) {
        display.setText(val);
        if (operator == null) {
            num1 = val;
        } else {
            num2 = val;
        }
    }

    void calculate() {
        try {
            double n1 = Double.parseDouble(num1);
            double n2 = Double.parseDouble(num2);
            double result = 0;

            switch (operator) {
                case "+": result = n1 + n1; break;
                case "-": result = n1 - n1; break;
                case "*": result = n1 * n1; break;
                case "/":
                    if (n2 != 0) result = n1 / n2;
                    else {
                        display.setText("error");
                        clearAll();
                        return;
                    }
                    break;
            }

            display.setText(removeZeroDecimal(result));
            num1 = display.getText();
            operator = null;
            num2 = null;
        } catch (Exception e) {
            display.setText("Error");
            clearAll();
        }
    }

    void clearAll() {
        num1 = "0";
        num2 = null;
        operator = null;
    }

    String removeZeroDecimal(double num) {
        if (num == (int) num) {
            return String.valueOf((int) num);
        }
        return String.valueOf(num);
    }

    public static void main(String[] args) {
        new Calculator();
    }
} 
    

