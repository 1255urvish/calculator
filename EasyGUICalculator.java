import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EasyGUICalculator extends JFrame implements ActionListener {
    JTextField textField;
    double num1, num2, result;
    char operator;

    public EasyGUICalculator() {
        // Title and Window settings
        setTitle("Calculator");
        setSize(250, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display area
        textField = new JTextField();
        textField.setEditable(false);
        add(textField, BorderLayout.NORTH);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        String[] btns = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String b : btns) {
            JButton button = new JButton(b);
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // If number clicked
        if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            textField.setText(textField.getText() + cmd);
        }
        // Clear
        else if (cmd.equals("C")) {
            textField.setText("");
            num1 = num2 = result = 0;
        }
        // Equal
        else if (cmd.equals("=")) {
            num2 = Double.parseDouble(textField.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 != 0) result = num1 / num2;
                    else {
                        textField.setText("Error");
                        return;
                    }
                    break;
            }
            textField.setText(String.valueOf(result));
        }
        // Operator
        else {
            num1 = Double.parseDouble(textField.getText());
            operator = cmd.charAt(0);
            textField.setText("");
        }
    }

    public static void main(String[] args) {
        EasyGUICalculator calc = new EasyGUICalculator();
        calc.setVisible(true);
    }
}
