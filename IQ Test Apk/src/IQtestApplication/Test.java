package IQtestApplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test extends JFrame implements ActionListener {

    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String userAnswer[][] = new String[10][1];
    JLabel qno, question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup buttonGroup;
    JButton nextBtn, restartBtn, submitBtn;

    public static int timer = 60;
    public static int ans_given = 0;
    public static int count = 0;
    public static int score = 0;
    String name;


    Test(String name){
        super("IQ TEST APPLICATION");
        this.name = name;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/iq.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1330,400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1350,300);
        add(image);

        qno = new JLabel();
        qno.setBounds(100,350,50,30);
        qno.setFont(new Font("Tahoma",Font.PLAIN,24));
        add(qno);

        question = new JLabel();
        question.setBounds(150,350,900,30);
        question.setFont(new Font("Arial",Font.PLAIN,24));
        add(question);

        questions[0][0] = "Choose the word that best completes the analogy: " +
                "Book : Read :: Pen : ?";
        questions[0][1] = "Write";
        questions[0][2] = "Ink";
        questions[0][3] = "Paper";
        questions[0][4] = "Draw";

        questions[1][0] = "Series: ▲, ▼, ▲▲, ▼▼, ▲▲▲, ? ";
        questions[1][1] = "▼";
        questions[1][2] = "▲▲▲▲";
        questions[1][3] = "▼▼▼";
        questions[1][4] = "▲";

        questions[2][0] = "Find the missing number: " +
                "2, 6, 12, 20, 30, ?";
        questions[2][1] = "36";
        questions[2][2] = "40";
        questions[2][3] = "42";
        questions[2][4] = "48";

        questions[3][0] = "If “MANGO” = 13, 1, 14, 7, 15, then “APPLE” = ? (Sum of positions)";
        questions[3][1] = "48";
        questions[3][2] = "50";
        questions[3][3] = "52";
        questions[3][4] = "54";

        questions[4][0] = "A says: “The woman in the picture is my mother’s only son’s wife.” Who is she to A?";
        questions[4][1] = "Mother";
        questions[4][2] = "Sister";
        questions[4][3] = "Wife";
        questions[4][4] = "Daughter";

        questions[5][0] = "Part is to trap as net is to:";
        questions[5][1] = "Ten";
        questions[5][2] = "Whole";
        questions[5][3] = "Web";
        questions[5][4] = "Cover";

        questions[6][0] = "if CAT = 24, DOG = 26, then BAT = ?";
        questions[6][1] = "23";
        questions[6][2] = "24";
        questions[6][3] = "25";
        questions[6][4] = "26";

        questions[7][0] = "A dice is rolled once. What is the probability of getting an even number ?";
        questions[7][1] = "1/2";
        questions[7][2] = "1/3";
        questions[7][3] = "1/6";
        questions[7][4] = "2/3";

        questions[8][0] = "A clock shows 3:15. What is the angle between hour and minute hand ?";
        questions[8][1] = "8.5\u00B0";
        questions[8][2] = "8\u00B0";
        questions[8][3] = "7.5\u00B0";
        questions[8][4] = "7\u00B0";

        questions[9][0] = "if (x-1)(x-2)(x-3) = 24, what is x ?";
        questions[9][1] = "6";
        questions[9][2] = "5";
        questions[9][3] = "4";
        questions[9][4] = "7";

        answers[0][1] = "Write";
        answers[1][1] = "▼▼▼";
        answers[2][1] = "42";
        answers[3][1] = "50";
        answers[4][1] = "Wife";
        answers[5][1] = "Web";
        answers[6][1] = "23";
        answers[7][1] = "1/2";
        answers[8][1] = "7.5\u00B0";
        answers[9][1] = "5";


        opt1 = new JRadioButton();
        opt1.setBounds(120,440,700,30);
        opt1.setFont(new Font("Arial",Font.BOLD,15));
        opt1.setBackground(Color.WHITE);
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(120,480,700,30);
        opt2.setFont(new Font("Arial",Font.BOLD,15));
        opt2.setBackground(Color.WHITE);
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(120,520,700,30);
        opt3.setFont(new Font("Arial",Font.BOLD,15));
        opt3.setBackground(Color.WHITE);
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(120,560,700,30);
        opt4.setFont(new Font("Arial",Font.BOLD,15));
        opt4.setBackground(Color.WHITE);
        add(opt4);

        buttonGroup = new ButtonGroup();
        buttonGroup.add(opt1);
        buttonGroup.add(opt2);
        buttonGroup.add(opt3);
        buttonGroup.add(opt4);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(1000,460,200,40);
        nextBtn.setForeground(new Color(5, 28, 50));
        nextBtn.setBackground(new Color(131,181,237));
        nextBtn.setFont(new Font("Raleway",Font.PLAIN,18));
        nextBtn.addActionListener(this);
        add(nextBtn);

        restartBtn = new JButton("Restart");
        restartBtn.setBounds(1000,530,200,40);
        restartBtn.setForeground(new Color(5, 28, 50));
        restartBtn.setBackground(new Color(131,181,237));
        restartBtn.setFont(new Font("Raleway",Font.PLAIN,18));
        restartBtn.addActionListener(this);
        add(restartBtn);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(1000,600,200,40);
        submitBtn.setForeground(new Color(5, 28, 50));
        submitBtn.setBackground(new Color(131,181,237));
        submitBtn.setFont(new Font("Raleway",Font.PLAIN,18));
        submitBtn.addActionListener(this);
        submitBtn.setEnabled(false);
        add(submitBtn);

        start(count);



        setUndecorated(true);
        setBounds(90,20,1350,770);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == nextBtn) {
            repaint();

            ans_given = 1;
            if (buttonGroup.getSelection() == null) {
                userAnswer[count][0] = "";
            } else {
                userAnswer[count][0] = buttonGroup.getSelection().getActionCommand();
            }

            if (count == 8) {
                nextBtn.setEnabled(false);
                submitBtn.setEnabled(true);
            }

            count++;
            start(count);
        } else if (e.getSource() == restartBtn) {
            ans_given = 1;
            setVisible(false);
            new Login();
        } else if (e.getSource() == submitBtn ){
            if(buttonGroup.getSelection() == null) {
                userAnswer[count][0] = "";

            } else {
                userAnswer[count][0] = buttonGroup.getSelection().getActionCommand();
            }
            for (int i = 0; i < userAnswer.length; i++) {
                if (userAnswer[i][0].equals(answers[i][1])) {
                    score += 10;
                } else {
                    score += 0;
                }
            }

            setVisible(false);
            new Score(name, score);
        }
    }

    public void paint(Graphics g) {
        super.paint(g);

        String time = "Time left - " + timer + " second";//60
        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma",Font.BOLD,18));

        if(timer > 0) {
            g.drawString(time,1100,360);
        } else {
            g.drawString("Times up!",1050,410);
        }

        timer--;//59

        try {
            Thread.sleep(1000);
            repaint();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if(ans_given == 1) {
            ans_given = 0;
            timer = 60;
        } else if (timer < 0) {
            timer = 60;

            if (count == 0) {
                nextBtn.setEnabled(false);
                submitBtn.setEnabled(true);
            }
            if (count == 9) { // automatic submit

                if(buttonGroup.getSelection() == null) {
                    userAnswer[count][0] = "";

                } else {
                    userAnswer[count][0] = buttonGroup.getSelection().getActionCommand();
                }
                for (int i = 0; i < userAnswer.length; i++) {
                    if (userAnswer[i][0].equals(answers[i][1])) {
                        score += 10;
                    } else {
                        score += 0;
                    }
                }

                setVisible(false);
                new Score(name, score);

            } else { // next button

            if(buttonGroup.getSelection() == null) {
                userAnswer[count][0] = "";

            } else {
                userAnswer[count][0] = buttonGroup.getSelection().getActionCommand();
            }
            count++;//0//1
            start(count);

            }
        }

    }

    public void start(int count) {
        qno.setText("" + (count + 1) + ". ");
        question.setText(questions[count][0]);
        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);

        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);

        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);

        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);

        buttonGroup.clearSelection();
    }

    public static void main(String[] args) {
        new Test("user");
    }
}
