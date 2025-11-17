import java.awt.*;
import java.awt.event.*;

public class Gridbagcalc extends Frame implements ActionListener {
    TextField display;
    String operator = "";
    double num1 = 0, num2 = 0, result = 0;

    Gridbagcalc() {
        setTitle("AWT Calculator");
        setSize(300, 400);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Display Field
        display = new TextField(20);
        display.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
		gbc.insets = new Insets(5, 5, 5, 5);  // 5px gap on all sides

        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(display, gbc);

        // Buttons
        String buttons[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        int k = 0;
        for (int i = 1; i <= 4; i++) {
            for (int j = 0; j < 4; j++) {
                gbc.gridx = j;
                gbc.gridy = i;
                Button btn = new Button(buttons[k]);
                btn.addActionListener(this);
                add(btn, gbc);
                k++;
            }
        }

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]")) {
            display.setText(display.getText() + cmd);
        } else if (cmd.equals("C")) {
            display.setText("");
            num1 = num2 = result = 0;
            operator = "";
        } else if (cmd.equals("=")) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": result = num2 != 0 ? num1 / num2 : 0; break;
            }
            display.setText("" + result);
            operator = "";
        } else { // Operator (+, -, *, /)
            num1 = Double.parseDouble(display.getText());
            operator = cmd;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new Gridbagcalc();
    }
}