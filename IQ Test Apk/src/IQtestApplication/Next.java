package IQtestApplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Next extends JFrame implements ActionListener {

    String name;
    JButton startBtn, backBtn;

    Next(String name) {
        super("IQ TEST APPLICATION");
        this.name = name;




        JLabel heading = new JLabel("Let's chake you're IQ " + name );
        heading.setFont(new Font("Mongolian Baiti",Font.BOLD,28));
        heading.setForeground(new Color(131, 181, 237));
        heading.setBounds(220,20,700,30);
        add(heading);

        JLabel info = new JLabel("INSTRUCTIONS - Please Read Carefully");
        info.setFont(new Font("Raleway",Font.BOLD,15));
        info.setForeground(new Color(236, 101, 101, 228));
        info.setBounds(25,80,700,30);
        add(info);



        JLabel rules = new JLabel();
        rules.setBounds(20,125,700,350);
        rules.setFont(new Font("Tahoma",Font.PLAIN,16));
        rules.setForeground(new Color(250,250,246));
        rules.setText(
                "<html>"+
                        "1. You will get 10 questions in this IQ Test." + "<br><br>" +
                        "2. Each question has 4 options-only 1 correct answer." + "<br><br>" +
                        "3. You will grt 60 seconds per question." + "<br><br>" +
                        "4. If you do not answer within the time limit, the question will be automatically skipped." + "<br><br>" +
                        "5. Once you move to the next question, You cannot go back." + "<br><br>" +
                        "6. Each correct answer gives you +10 point, incorrect or skipped answer get 0 point. " + "<br><br>" +
                        "7. At the end, Your total score and performance level will be displayed." + "<br><br>" +
                        "8. Useful for aptitide preparation (job interviews, entrance exams)." + "<br><br>" +
                        "<html>"
        );
        add(rules);


        startBtn = new JButton("Start");
        startBtn.setBounds(420,510,120,30);
        startBtn.setForeground(new Color(5, 28, 50));
        startBtn.setBackground(new Color(131, 181, 237));
        startBtn.setFont(new Font("Raleway",Font.BOLD,13));
        startBtn.addActionListener(this);
        add(startBtn);


        backBtn = new JButton("Back");
        backBtn.setBounds(225,510,120,30);
        backBtn.setForeground(new Color(5, 28, 50));
        backBtn.setBackground(new Color(131,181,237));
        backBtn.setFont(new Font("Raleway",Font.BOLD,13));
        backBtn.addActionListener(this);
        add(backBtn);


        setUndecorated(true);
        getContentPane().setBackground(new Color(5, 28, 50));
        setSize(800,650);
        setLocation(350,100);
        setLayout(null);
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == startBtn) {
            setVisible(false);
            new Test(name);
        } else {
            setVisible(false);
            new Login();
        }

    }

    public static void main(String[] args) {
        new Next("user");
    }
}
