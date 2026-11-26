

import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class Index extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4; // Changed JLable to JLabel
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    Font f, f1;

    Index() {
        super("Home Page");
        setLocation(100, 100);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Added to close the application

        l1 = new JLabel("Fee Report"); // Changed JLable to JLabel
        l2 = new JLabel("Admin Login Report"); // Changed JLable to JLabel
        l3 = new JLabel("Accountant Login"); // Changed JLable to JLabel

        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.BLUE); // Changed setForground to setForeground

        bt1 = new JButton("Admin Login"); // Changed button text for clarity
        bt2 = new JButton("Accountant Login"); // Changed button text for clarity

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        f = new Font("Arial", Font.BOLD, 20);
        f1 = new Font("Arial", Font.BOLD, 15);

        l1.setFont(f);
        l2.setFont(f1);
        bt1.setFont(f1);
        bt2.setFont(f1);

        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("FeeReportManagement/icons/login.jpg"));
        Image img = i.getScaledInstance(130, 100, Image.SCALE_DEFAULT);
        ImageIcon ii = new ImageIcon(img); // Changed Imageicon to ImageIcon
        l4 = new JLabel(ii); // Changed JLable to JLabel

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(2, 2, 10, 10));
        p2.add(l2);
        p2.add(bt1);
        p2.add(l3);
        p2.add(bt2);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));
        p3.add(l4);

        setLayout(new BorderLayout(0, 0));
        add(p1, "North");
        add(p2, "Center");
        add(p3, "West");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            // Handle Admin Login
            System.out.println("Admin Login Clicked");
        } else if (e.getSource() == bt2) {
            // Handle Accountant Login
            System.out.println("Accountant Login Clicked");
        }
    }

    public static void main(String[] arg) {
        new Index().setVisible(true); // Added missing semicolon
    }
}

