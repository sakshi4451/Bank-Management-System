package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;


public class Login extends JFrame implements ActionListener {    //actionlistner is used to make the buttons working(or the alert that recieves a notification whenver any action performed)
    JLabel label1, label2, label3;              //globally declared
    JTextField textField2;
    JPasswordField passwordField3;
    JButton button1, button2, button3;


    Login() {
        super("Bank Management System");     // to give title at the top of frame

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));   //to store image in i1 from memory
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);      //to take complete image we give it first size or scale it
        ImageIcon i3 = new ImageIcon(i2);                               //to visible the image in frame we use i3 icon to convert it again into image icon and then print
        JLabel image = new JLabel(i3);                                 //to see the image on system
        image.setBounds(350, 10, 100, 100);              //image system pa kaha visible krvani h
        add(image);                                                      //to add the image in frame


        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));       //card image
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(630, 350, 100, 100);
        add(iimage);

        // welcome to atm label------------
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);                   //to give clr to the label
        label1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        label1.setBounds(230, 125, 450, 40);
        add(label1);


        //-----------------card number label--------------------------------------
        label2 = new JLabel("Card NO:");
        label2.setFont(new Font("Raleway", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150, 190, 375, 30);
        add(label2);

        //----- textfield
        textField2 = new JTextField(15);
        textField2.setBounds(325, 190, 230, 30);
        textField2.setFont(new Font("Arial", Font.BOLD, 14));
        add(textField2);


        //-------------------------pin number label------------------------------------
        label3 = new JLabel("Pin No:");
        label3.setFont(new Font("Raleway", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150, 250, 375, 30);
        add(label3);

        //-----passwordfield
        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325, 250, 230, 30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 14));
        add(passwordField3);


        //----------------buttons--------------------------------------------------------
        button1 = new JButton("LOG IN");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        add(button3);


        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));    //bg image
        Image iii2 = iii1.getImage().getScaledInstance(800, 500, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0, 0, 800, 500);
        add(iiimage);


        setLayout(null);
        setSize(800, 500);            //to give size to the frame
        setLocation(450, 200);//to open it from center
        setUndecorated(true);         //to remove fullscreen and reove option from navigation bar
        setVisible(true);                        //to see the frame

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == button1) {
                Conn con1=new Conn();
                String cardno=textField2.getText();
                String pin=passwordField3.getText();
                String query="select * from login where card_no = '"+cardno+"' and pin='"+pin+"'";
                ResultSet resultSet=con1.statement.executeQuery(query);
                if (resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }

            } else if (e.getSource() == button2) {
                textField2.setText("");
                passwordField3.setText("");
            } else if (e.getSource() == button3) {
                new Signup();
                setVisible(false);
            }
        } catch (Exception E) {
            E.printStackTrace();                    //used to handle exceptions and errors
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
