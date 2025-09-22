package IQtestApplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Score extends JFrame implements ActionListener {

    JLabel lastMsg,last2,last3,last4,last5,last6,last7;

    Score(String name, int score) {
        super("IQ TEST APPLICATION");

        setUndecorated(true);
        setBounds(400,150,750,550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/score.png"));
        Image i2 = i1.getImage().getScaledInstance(300,250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(10,200,300,250);
        add(image);

        JLabel heading = new JLabel("Thank you, " + name + " for playing IQ game");
        heading.setBounds(185,40,700,30);
        heading.setFont(new Font("Mongolian Baiti",Font.PLAIN,25));
        add(heading);

        JLabel fscore = new JLabel("Your score is " + score + "/100");
        fscore.setBounds(430,200,300,40);
        fscore.setFont(new Font("Mongolian Baiti",Font.BOLD,25));
        add(fscore);

      if (score >=10 && score <30) {
          lastMsg = new JLabel("Your IQ is very low. Try again!");
          lastMsg.setBounds(430,245,300,40);
          lastMsg.setForeground(Color.RED);
          lastMsg.setFont(new Font("Mongolian Baiti",Font.PLAIN,18));
          add(lastMsg);
      } else if (score >=30 && score <50) {
          last2 = new JLabel("Your IQ is low.");
          last2.setBounds(450,245,300,40);
          last2.setForeground(Color.RED);
          last2.setFont(new Font("Mongolian Baiti",Font.PLAIN,20));
          add(last2);
      } else if (score >=50 && score <= 50) {
          last3 = new JLabel("Your IQ is below average.");
          last3.setBounds(430,245,300,40);
          last3.setForeground(Color.BLUE);
          last3.setFont(new Font("Mongolian Baiti",Font.PLAIN,18));
          add(last3);
      } else if (score >= 70 && score <80) {
          last4 = new JLabel("Your IQ is Normal.");
          last4.setBounds(430,245,300,40);
          last4.setForeground(Color.BLACK);
          last4.setFont(new Font("Mongolian Baiti",Font.PLAIN,18));
          add(last4);
      } else if (score >= 80 && score <90) {
          last5 = new JLabel("Your IQ is Normal.");
          last5.setBounds(430,245,300,40);
          last5.setForeground(Color.BLACK);
          last5.setFont(new Font("Mongolian Baiti",Font.PLAIN,18));
          add(last5);
      } else if (score >= 90 && score <100) {
          last6 = new JLabel("Your IQ is high.");
          last6.setBounds(440,245,300,40);
          last6.setForeground(Color.BLACK);
          last6.setFont(new Font("Mongolian Baiti",Font.BOLD,18));
          add(last6);
      } else {
          last7 = new JLabel("Your IQ is Genius.");
          last7.setBounds(430,245,300,40);
          last7.setForeground(Color.DARK_GRAY);
          last7.setFont(new Font("Mongolian Baiti",Font.BOLD,22));
          add(last7);
      }
//
        JButton playAgain = new JButton("Play Again");
        playAgain.setBounds(450,310,120,30);
        playAgain.setBackground(new Color(131,181,237));
        playAgain.setForeground(new Color(5, 28, 50));
        playAgain.addActionListener(this);
        add(playAgain);


        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Login();
    }

    public static void main(String[] args) {
        new Score("user", 0);
    }
}
