

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MiniCalculator implements ActionListener {
    JFrame frame;
    JLabel titleLabel, num1Label, num2Label, resultLabel;
    JTextField text1, text2;
    JButton addBtn, subBtn, clearBtn;

    MiniCalculator() {
        frame = new JFrame("Mini Calculator");

        // 1. Components create kora
        titleLabel = new JLabel("Simple Calculator");
        titleLabel.setForeground(Color.WHITE); // Black background-e white text

        num1Label = new JLabel("Number 1:");
        num1Label.setForeground(Color.WHITE);
        text1 = new JTextField();

        num2Label = new JLabel("Number 2:");
        num2Label.setForeground(Color.WHITE);
        text2 = new JTextField();

        addBtn = new JButton("Add (+)");
        subBtn = new JButton("Sub (-)");
        clearBtn = new JButton("Clear");

        resultLabel = new JLabel("Result: ");
        resultLabel.setForeground(Color.YELLOW);

        // 2. Position set kora (x, y, width, height)
        titleLabel.setBounds(220, 20, 200, 30);

        num1Label.setBounds(100, 70, 100, 30);
        text1.setBounds(200, 70, 200, 30);

        num2Label.setBounds(100, 115, 100, 30);
        text2.setBounds(200, 115, 200, 30);

        addBtn.setBounds(100, 170, 100, 40);
        subBtn.setBounds(220, 170, 100, 40);
        clearBtn.setBounds(340, 170, 100, 40);

        resultLabel.setBounds(200, 235, 250, 30);

        // 3. Frame-e add kora
        frame.add(titleLabel);
        frame.add(num1Label);
        frame.add(text1);
        frame.add(num2Label);
        frame.add(text2);
        frame.add(addBtn);
        frame.add(subBtn);
        frame.add(clearBtn);
        frame.add(resultLabel);

        // 4. Button-e ActionListener add kora
        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        // 5. Frame settings (Tomar report-er moto)
        frame.setSize(550, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearBtn) {
            text1.setText("");
            text2.setText("");
            resultLabel.setText("Result: ");
            return;
        }

        try {
            double n1 = Double.parseDouble(text1.getText());
            double n2 = Double.parseDouble(text2.getText());

            if (e.getSource() == addBtn) {
                resultLabel.setText("Result: " + (n1 + n2));
            } else if (e.getSource() == subBtn) {
                resultLabel.setText("Result: " + (n1 - n2));
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new MiniCalculator();
    }
}