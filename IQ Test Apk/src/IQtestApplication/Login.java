package IQtestApplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {

    JButton ruleBtn, exitBtn;
    JTextField textName;

    Login() {

        super("IQ TEST APPLICATION");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/page1.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0,0,600,500);
        add(image);

//        Mongolian Baiti
//        Viner Hand ITC
        JLabel heading = new JLabel("WELCOME TO IQ TEST");
        heading.setFont(new Font("Viner Hand ITC",Font.BOLD,30));
        heading.setForeground(new Color(78, 152, 239));
        heading.setBounds(740,95,800,30);
        add(heading);

        JLabel name = new JLabel("Enter Your name");
        name.setFont(new Font("Mongolian Baiti",Font.BOLD,18));
        name.setForeground(new Color(78, 152, 239));
        name.setBounds(840,155,300,30);
        add(name);

        textName = new JTextField();
        textName.setBounds(770,205,300,25);
        textName.setFont(new Font("Raleway", Font.BOLD,17));
        add(textName);

        ruleBtn = new JButton("Next");
        ruleBtn.setBounds(780,270,120,25);
        ruleBtn.setForeground(new Color(5, 28, 50));
        ruleBtn.setBackground(new Color(63, 228, 70));
        ruleBtn.addActionListener(this);
        add(ruleBtn);


        exitBtn = new JButton("Exit");
        exitBtn.setBounds(930,270,120,25);
        exitBtn.setForeground(new Color(5, 28, 50));
        exitBtn.setBackground(new Color(227, 43, 43));
        exitBtn.addActionListener(this);
        add(exitBtn);



        setUndecorated(true);
        getContentPane().setBackground(new Color(5, 28, 50));
        setLocation(180,150);
        setSize(1200,500);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == ruleBtn) {
            String name = textName.getText();
            setVisible(false);
            new Next(name);
        } else if (e.getSource() == exitBtn) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
