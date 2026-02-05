import javax.swing.*;
import java.awt.*;

public class BinarySwingCalculator extends JFrame {

    //  Fields
    private JTextField mainDisplay;
    private JLabel expressionLabel;

    private JLabel hexValue;
    private JLabel decValue;
    private JLabel octValue;
    private JLabel binValue;

    private String firstBinary = "";
    private String secondBinary = "";
    private String operator = "";
    private boolean enteringSecond = false;

    // Constructor
    public BinarySwingCalculator() {
        setTitle("Calculator");
        setSize(420, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(createTopBar(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createKeypad(), BorderLayout.SOUTH);
    }

    //  Top Bar
    private JPanel createTopBar() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JLabel menu = new JLabel("≡");
        menu.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JLabel title = new JLabel("Programmer");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        top.add(menu);
        top.add(Box.createHorizontalStrut(10));
        top.add(title);

        return top;
    }

    // Center Panel
    private JPanel createCenterPanel() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        // Expression label (NEW)
        expressionLabel = new JLabel(" ");
        expressionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        expressionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        expressionLabel.setForeground(Color.GRAY);
        expressionLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        mainDisplay = new JTextField("0");
        mainDisplay.setFont(new Font("Segoe UI", Font.BOLD, 36));
        mainDisplay.setHorizontalAlignment(JTextField.RIGHT);
        mainDisplay.setEditable(false);
        mainDisplay.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));

        center.add(expressionLabel);
        center.add(mainDisplay);
        center.add(Box.createVerticalStrut(10));
        center.add(createBasePanel());
        center.add(Box.createVerticalStrut(10));
        center.add(createFunctionBar());

        return center;
    }

    // Base Panel
    private JPanel createBasePanel() {
        JPanel basePanel = new JPanel(new GridLayout(4, 2, 10, 5));

        hexValue = new JLabel("0");
        decValue = new JLabel("0");
        octValue = new JLabel("0");
        binValue = new JLabel("0");

        basePanel.add(new JLabel("HEX"));
        basePanel.add(hexValue);

        basePanel.add(new JLabel("DEC"));
        basePanel.add(decValue);

        basePanel.add(new JLabel("OCT"));
        basePanel.add(octValue);

        JLabel binLabel = new JLabel("BIN");
        binLabel.setForeground(Color.BLUE);
        basePanel.add(binLabel);
        basePanel.add(binValue);

        return basePanel;
    }

    //  Function Bar
    private JPanel createFunctionBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        bar.add(new JButton("Bitwise"));
        bar.add(new JButton("Bit shift"));
        bar.add(new JLabel("QWORD"));
        bar.add(new JButton("MS"));
        bar.add(new JButton("M"));

        return bar;
    }

    //  Keypad
    private JPanel createKeypad() {
        JPanel keypad = new JPanel(new GridLayout(6, 5, 8, 8));
        keypad.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        String[] keys = {
                "A", "<<", ">>", "C", "←",
                "B", "(", ")", "%", "÷",
                "C", "7", "8", "9", "×",
                "D", "4", "5", "6", "−",
                "E", "1", "2", "3", "+",
                "F", "±", "0", ".", "="
        };

        for (String key : keys) {
            JButton btn = new JButton(key);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 16));

            if (!key.matches("[01+−×÷=C←]")) {
                btn.setEnabled(false);
            }

            if (key.equals("=")) {
                btn.setBackground(new Color(0, 120, 215));
                btn.setForeground(Color.WHITE);
            }

            if (btn.isEnabled()) {
                btn.addActionListener(e -> processInput(key));
            }

            keypad.add(btn);
        }

        return keypad;
    }

    //  Logic
    private void processInput(String key) {
        try {
            if (key.equals("0") || key.equals("1")) {
                if (!enteringSecond) {
                    firstBinary += key;
                    mainDisplay.setText(firstBinary);
                    expressionLabel.setText(firstBinary);
                    updateBases(firstBinary);
                } else {
                    secondBinary += key;
                    mainDisplay.setText(secondBinary);
                    expressionLabel.setText(firstBinary + " " + operator + " " + secondBinary);
                    updateBases(secondBinary);
                }
            }

            else if (key.matches("[+−×÷]")) {
                operator = key;
                enteringSecond = true;
                expressionLabel.setText(firstBinary + " " + operator);
            }

            else if (key.equals("←")) {
                if (!enteringSecond && !firstBinary.isEmpty()) {
                    firstBinary = firstBinary.substring(0, firstBinary.length() - 1);
                    mainDisplay.setText(firstBinary.isEmpty() ? "0" : firstBinary);
                    expressionLabel.setText(firstBinary);
                    updateBases(firstBinary);
                }
                else if (enteringSecond && !secondBinary.isEmpty()) {
                    secondBinary = secondBinary.substring(0, secondBinary.length() - 1);
                    mainDisplay.setText(secondBinary.isEmpty() ? "0" : secondBinary);
                    expressionLabel.setText(firstBinary + " " + operator + " " + secondBinary);
                    updateBases(secondBinary);
                }
            }

            else if (key.equals("=")) {
                BinaryOperation operation;

                switch (operator) {
                    case "+":
                        operation = new AddOperation(firstBinary, secondBinary);
                        break;
                    case "−":
                        operation = new SubtractOperation(firstBinary, secondBinary);
                        break;
                    case "×":
                        operation = new MultiplyOperation(firstBinary, secondBinary);
                        break;
                    case "÷":
                        operation = new DivideOperation(firstBinary, secondBinary);
                        break;
                    default:
                        throw new IllegalStateException("Invalid operation");
                }

                String result = operation.compute();

                if (Integer.parseInt(result, 2) < 0) {
                    throw new ArithmeticException("Negative result");
                }

                expressionLabel.setText(firstBinary + " " + operator + " " + secondBinary + " =");
                mainDisplay.setText(result);
                updateBases(result);

                firstBinary = result;
                secondBinary = "";
                enteringSecond = false;
            }

            else if (key.equals("C")) {
                firstBinary = "";
                secondBinary = "";
                operator = "";
                enteringSecond = false;
                expressionLabel.setText(" ");
                mainDisplay.setText("0");
                updateBases("0");
            }

        } catch (Exception ex) {
            mainDisplay.setText("ERROR");
        }
    }

    private void updateBases(String binary) {
        if (binary == null || binary.isEmpty()) binary = "0";

        int decimal = Integer.parseInt(binary, 2);

        binValue.setText(binary);
        decValue.setText(String.valueOf(decimal));
        octValue.setText(Integer.toOctalString(decimal));
        hexValue.setText(Integer.toHexString(decimal).toUpperCase());
    }

    //  Main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new BinarySwingCalculator().setVisible(true)
        );
    }
}
