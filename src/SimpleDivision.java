

import javax.swing.*;
import java.awt.event.*;

    public class SimpleDivision {
        public static void main(String[] args) {

            JFrame f = new JFrame("Divide");

            JTextField t1 = new JTextField();
            JTextField t2 = new JTextField();
            JTextField ans = new JTextField();
            JButton btn = new JButton("Divide");

            t1.setBounds(30, 30, 120, 25);
            t2.setBounds(30, 70, 120, 25);
            btn.setBounds(30, 110, 120, 25);
            ans.setBounds(30, 150, 120, 25);
            ans.setEditable(false);

            f.add(t1); f.add(t2); f.add(btn); f.add(ans);

            btn.addActionListener(e -> {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());

                    if (b == 0)
                        throw new ArithmeticException("Divide by zero");

                    ans.setText(a / b + "");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Enter valid integers!");
                } catch (ArithmeticException ex) {
                    JOptionPane.showMessageDialog(f, ex.getMessage());
                }
            });

            f.setSize(200, 250);
            f.setLayout(null);
            f.setVisible(true);
        }
    }


