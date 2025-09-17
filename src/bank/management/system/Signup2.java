package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
    JComboBox comboBox, comboBox2, comboBox3, comboBox4, comboBox5;
    JTextField textPan,textAad;
    JRadioButton r1,r2,r3,r4;
    JButton next;
    String formno;

    Signup2(String formno) {

        super("APPLICATION FORM");

        //----------------------------------------------image-------------------------
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100, 5, 100, 100);
        add(image);

        this.formno = formno;

        //----------------------label for page 2--------------------------------------
        JLabel l1 = new JLabel("Page 2 :-");
        l1.setFont(new Font("Raleway", Font.BOLD, 28));
        l1.setBounds(390, 10, 600, 60);
        add(l1);


        //--------------------------label for additional details--------------------------
        JLabel l2 = new JLabel("Additional Details ");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(330, 80, 600, 40);
        add(l2);


        //---------------------------label for religion-------------------------
        JLabel l3 = new JLabel("Religion :");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100, 150, 100, 30);
        add(l3);
        //combo box for religion
        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        comboBox = new JComboBox(religion);
        comboBox.setBackground(new Color(252, 208, 76, 255));
        comboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox.setBounds(350, 150, 320, 30);
        add(comboBox);


        //----------------------------label for catrgory--------------------
        JLabel l4 = new JLabel("Category :");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(100, 200, 100, 30);
        add(l4);

        String Category[] = {"General", "OBC", "SC", "ST", "Other"};
        comboBox2 = new JComboBox(Category);
        comboBox2.setBackground(new Color(252, 208, 76, 255));
        comboBox2.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox2.setBounds(350, 200, 320, 30);
        add(comboBox2);


        //----------------------------label for income---------------------
        JLabel l5 = new JLabel("Income :");
        l5.setFont(new Font("Raleway", Font.BOLD, 18));
        l5.setBounds(100, 250, 100, 30);
        add(l5);

        String Income[] = {"Null", "<1,50,000", "<2,50,000", "5,00,000", "Upto 10,00,000", "Above 10,00,000"};
        comboBox3 = new JComboBox(Income);
        comboBox3.setBackground(new Color(252, 208, 76, 255));
        comboBox3.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox3.setBounds(350, 250, 320, 30);
        add(comboBox3);


        //------------------------------label for Educational-----------------
        JLabel l6 = new JLabel("Educational :");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(100, 300, 150, 30);
        add(l6);

        String Educational[] = {"Non-Graduate", "Post-Graduate", "Doctrate", "Others,"};
        comboBox4 = new JComboBox(Educational);
        comboBox4.setBackground(new Color(252, 208, 76, 255));
        comboBox4.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox4.setBounds(350, 300, 320, 30);
        add(comboBox4);


        //----------------------------label for occupation--------------------
        JLabel l7 = new JLabel("Occupation :");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(100, 350, 150, 30);
        add(l7);

        String Occupation[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        comboBox5 = new JComboBox(Occupation);
        comboBox5.setBackground(new Color(252, 208, 76, 255));
        comboBox5.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox5.setBounds(350, 350, 320, 30);
        add(comboBox5);


        //------------------------------label for PAN number-----------------
        JLabel l8 = new JLabel("PAN Number:");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(100, 400, 150, 30);
        add(l8);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway", Font.BOLD, 18));
        textPan.setBounds(350, 400, 150, 30);
        add(textPan);



        //------------------------------label for adhar number-----------------
        JLabel l9 = new JLabel("Aadhar Number:");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(100, 450, 150, 30);
        add(l9);

        textAad = new JTextField();
        textAad.setFont(new Font("Raleway", Font.BOLD, 18));
        textAad.setBounds(350, 450, 150, 30);
        add(textAad);


        //-----------------------------label for senior citizen-------------
        JLabel l10 = new JLabel("Senior Citizen:");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(100, 500, 150, 30);
        add(l10);

        r1=new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBounds(350, 500, 150, 30);
        r1.setBackground(new Color(252,208,76));
        add(r1);

        r2=new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBounds(560, 500, 150, 30);
        r2.setBackground(new Color(252,208,76));
        add(r2);

        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(r1);
        buttonGroup1.add(r2);



        //-----------------------------label for senior citizen-------------
        JLabel l11 = new JLabel("Existing Account:");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(100, 550, 200, 30);
        add(l11);

        r3=new JRadioButton("Yes");
        r3.setFont(new Font("Raleway", Font.BOLD, 14));
        r3.setBounds(350, 550, 150, 30);
        r3.setBackground(new Color(252,208,76));
        add(r3);

        r4=new JRadioButton("No");
        r4.setFont(new Font("Raleway", Font.BOLD, 14));
        r4.setBounds(560, 550, 150, 30);
        r4.setBackground(new Color(252,208,76));
        add(r4);

        ButtonGroup buttonGroup2=new ButtonGroup();
        buttonGroup2.add(r3);
        buttonGroup2.add(r4);



        //-------------------------------label for form number---------------
        JLabel l12 = new JLabel("Form No:");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(700, 10, 100, 30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(765, 10, 100, 30);
        add(l13);



        //---------------------------nextbutton--------------------
        next=new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,18));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);


        setLayout(null);
        setSize(850, 750);
        setLocation(450, 80);
        getContentPane().setBackground(new Color(252, 208, 76, 169));
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
         String rel=(String) comboBox.getSelectedItem();
         String cate=(String) comboBox2.getSelectedItem();
         String inc=(String)comboBox3.getSelectedItem();
         String edu=(String) comboBox4.getSelectedItem();
         String occu=(String) comboBox5.getSelectedItem();

         String pan=textPan.getText();
         String adhar=textAad.getText();
         String scitizen=null;
         if (r1.isSelected()){
             scitizen="Yes";
         } else if (r2.isSelected()) {
             scitizen="No";
         }

        String eAccount=null;
        if (r1.isSelected()){
            eAccount="Yes";
        } else if (r2.isSelected()) {
            eAccount="No";
        }

        try{
           if (textPan.getText().equals("") || textAad.getText().equals("")){
               JOptionPane.showMessageDialog(null,"fill all the fields");
           }
           else {
               Conn con1=new Conn();
               String query="insert into signup2 values('"+formno+"','"+rel+"','"+cate+"','"+inc+"','"+edu+"','"+occu+"','"+pan+"','"+adhar+"','"+scitizen+"','"+eAccount+"')";

               con1.statement.executeUpdate(query);
               new Signup3(formno);
               setVisible(false);
           }
        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
