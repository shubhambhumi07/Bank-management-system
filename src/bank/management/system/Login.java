package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;

    JButton button1, button2, button3;

    Login() {

        super("Bank Management System");

        try {
    UIManager.setLookAndFeel(
        UIManager.getCrossPlatformLookAndFeelClassName()
    );
} catch (Exception e) {
    e.printStackTrace();
}

        // Background Image
        ImageIcon bg1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image bg2 = bg1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon bg3 = new ImageIcon(bg2);

        JLabel background = new JLabel(bg3);
        background.setBounds(0, 0, 850, 480);
        setContentPane(background);
        background.setLayout(null);

        // Bank Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        background.add(image);

        // ATM Card Image
        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);

        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(630, 350, 100, 100);
        background.add(iimage);

        // Welcome Label
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Arial", Font.BOLD, 38));
        label1.setBounds(230, 125, 450, 40);
        background.add(label1);

        // Card Number
        label2 = new JLabel("Card No:");
        label2.setFont(new Font("Arial", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150, 190, 375, 30);
        background.add(label2);

        textField2 = new JTextField(15);
        textField2.setBounds(325, 190, 230, 30);
        textField2.setFont(new Font("Arial", Font.BOLD, 14));
        background.add(textField2);

        // PIN
        label3 = new JLabel("PIN:");
        label3.setFont(new Font("Arial", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150, 250, 375, 30);
        background.add(label3);

        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325, 250, 230, 30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 14));
        background.add(passwordField3);

        // SIGN IN
        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        background.add(button1);

        // CLEAR
        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        background.add(button2);

        // SIGN UP
        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        background.add(button3);

        setSize(850, 480);
        setLocation(450, 200);
        setLayout(null);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == button1) {

                Connn c = new Connn();

                String cardno = textField2.getText();
                String pin = passwordField3.getText();

                String q = "select * from login where card_number = '" +
                        cardno + "' and pin = '" + pin + "'";

                ResultSet resultSet = c.statement.executeQuery(q);

                if (resultSet.next()) {
                    setVisible(false);
                    new main_Class(pin);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Incorrect Card Number or PIN");
                }

            } else if (e.getSource() == button2) {

                textField2.setText("");
                passwordField3.setText("");

            } else if (e.getSource() == button3) {

                new Signup();
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}