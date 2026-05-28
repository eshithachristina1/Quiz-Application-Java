package quiz.application;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Quiz extends JFrame implements ActionListener{
    
    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    
    JLabel qno,question;
    JButton next,clue,submit;
    ButtonGroup groupoptions ;
    JRadioButton opt1,opt2,opt3,opt0;
    
    public static int timer = 15;
    public static int ans_given =0;
    public static int count =0;
    public static int score = 0;
    
    String name;
    
    Quiz(String name){
        this.name = name;
        setBounds(50,0,1440,850);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/quiz.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0,0,1440,392);
        add(image);
        
        qno = new JLabel();
        qno.setBounds(100,450,50,30);
        qno.setFont(new Font("Tahoma",Font.PLAIN,24));
        add(qno);
        
        question = new JLabel();
        question.setBounds(150,450,900,30);
        question.setFont(new Font("Tahoma",Font.PLAIN,24));
        add(question);
        
        questions[0][0] = "Which keyword is used to inherit a class in Java?";
        questions[0][1] = "implements";
        questions[0][2] = "extends";
        questions[0][3] = "import";
        questions[0][4] = "inherits";

        questions[1][0] = "Which method is the entry point of a Java program?";
        questions[1][1] = "start()";
        questions[1][2] = "run()";
        questions[1][3] = "main()";
        questions[1][4] = "init()";

        questions[2][0] = "Which operator is used to compare two values in Java?";
        questions[2][1] = "=";
        questions[2][2] = "==";
        questions[2][3] = "!=";
        questions[2][4] = "&&";

        questions[3][0] = "Which keyword is used to create an object in Java?";
        questions[3][1] = "class";
        questions[3][2] = "this";
        questions[3][3] = "new";
        questions[3][4] = "object";

        questions[4][0] = "Which data type is used to store true or false values?";
        questions[4][1] = "int";
        questions[4][2] = "String";
        questions[4][3] = "boolean";
        questions[4][4] = "char";

        questions[5][0] = "Which loop is guaranteed to execute at least once?";
        questions[5][1] = "for loop";
        questions[5][2] = "while loop";
        questions[5][3] = "do-while loop";
        questions[5][4] = "enhanced for loop";

        questions[6][0] = "Which symbol is used to end a statement in Java?";
        questions[6][1] = ".";
        questions[6][2] = ",";
        questions[6][3] = ";";
        questions[6][4] = ":";

        questions[7][0] = "Which package is automatically imported in every Java program?";
        questions[7][1] = "java.util";
        questions[7][2] = "java.lang";
        questions[7][3] = "java.io";
        questions[7][4] = "java.net";

        questions[8][0] = "Which keyword is used to define a constant variable in Java?";
        questions[8][1] = "final";
        questions[8][2] = "static";
        questions[8][3] = "const";
        questions[8][4] = "fixed";

        questions[9][0] = "Which exception occurs when a number is divided by zero?";
        questions[9][1] = "IOException";
        questions[9][2] = "ArithmeticException";
        questions[9][3] = "NullPointerException";
        questions[9][4] = "ClassNotFoundException";

        answers[0][1] = "extends";
        answers[1][1] = "main()";
        answers[2][1] = "==";
        answers[3][1] = "new";
        answers[4][1] = "boolean";
        answers[5][1] = "do-while loop";
        answers[6][1] = ";";
        answers[7][1] = "java.lang";
        answers[8][1] = "final";
        answers[9][1] = "ArithmeticException";

        opt0 = new JRadioButton();
        opt0.setBounds(170,520,700,30);
        opt0.setBackground(Color.WHITE);
        opt0.setFont(new Font("Dialog",Font.PLAIN, 20));
        add(opt0);
        
        opt1 = new JRadioButton();
        opt1.setBounds(170,560,700,30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Dialog",Font.PLAIN, 20));
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(170,600,700,30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Dialog",Font.PLAIN, 20));
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(170,640,700,30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Dialog",Font.PLAIN, 20));
        add(opt3);
        
        groupoptions = new ButtonGroup();
        groupoptions.add(opt0);
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);     
        
        next = new JButton("Next");
        next.setBounds(1100,550,200,40);
        next.setFont(new Font("Tahoma",Font.PLAIN, 22));
        next.setBackground(Color.BLUE);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);
        
        clue = new JButton("Clue");
        clue.setBounds(1100,630,200,40);
        clue.setFont(new Font("Tahoma",Font.PLAIN, 22));
        clue.setBackground(Color.BLUE);
        clue.setForeground(Color.WHITE);
        clue.addActionListener(this);
        add(clue);

        submit = new JButton("Submit");
        submit.setBounds(1100,710,200,40);
        submit.setFont(new Font("Tahoma",Font.PLAIN, 22));
        submit.setBackground(Color.BLUE);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);
        
        start(count);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
                if(ae.getSource()==next){
                  repaint();
                  opt0.setEnabled(true);
                  opt1.setEnabled(true);
                  opt2.setEnabled(true);
                  opt3.setEnabled(true);
                  ans_given = 1;
                  if (groupoptions.getSelection()==null){
                    useranswers[count][0]="";
                }else{
                    useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                }
                if(count == 8){
                    next.setEnabled(false);
                    submit.setEnabled(true);
                }
                  count++;
                  
                  start(count);
                }else if(ae.getSource()==clue){
                    if(count == 2||count == 4||count==6||count==8||count==9){
                        opt1.setEnabled(false);
                        opt2.setEnabled(false);
                    }
                    else
                    {
                        opt0.setEnabled(false);
                        opt3.setEnabled(false);
                    }    
                    clue.setEnabled(false);
                }else if (ae.getSource()==submit){
                    ans_given = 1;
                    if (groupoptions.getSelection()==null){
                        useranswers[count][0]="";
                    }else{
                        useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                    }
                    for(int i = 0; i< useranswers.length;i++)
                    {
                        if (useranswers[i][0].equals(answers[i][1])){
                         score +=10;
                        }
                    }
                    setVisible(false);
                    new Score(name,score);
                }
    }
    public void paint(Graphics g){
        super.paint(g);
        
        String time = "Time Left : "+timer+" seconds";
        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma",Font.BOLD,24));
        
        if(timer>0)
        {
            g.drawString(time,1100,500);
            
        }else{
            g.drawString("Time's up!!", 1100, 500);
        }
        
        timer--;
        
        try{
            Thread.sleep(1000);
            repaint();
            
        }catch(Exception e){
            
            e.printStackTrace();
        }
        if(ans_given == 1){
            ans_given=0;
            timer = 15;
        }
        else if(timer < 0)
        {
            timer = 15;
            opt0.setEnabled(true);
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            
             if(count == 8){
                    next.setEnabled(false);
                    submit.setEnabled(true);
            }
            if (count==9)
            {
                if (groupoptions.getSelection()==null){
                    useranswers[count][0]="";
                }else{
                    useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                
                }
                for(int i = 0; i< useranswers.length;i++)
                {
                    if (useranswers[i][0].equals(answers[i][1])){
                        score +=10;
                    }
                }
                setVisible(false);
                new Score(name,score);
                
            }else {
                if (groupoptions.getSelection()==null){
                        useranswers[count][0]="";
                    }else{
                        useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                    }
                count++;
                start(count);
            }
        }
    }
    public void start(int count){
        qno.setText(""+(count + 1)+".");
        question.setText(questions[count][0]);
        opt0.setText(questions[count][1]);
        opt0.setActionCommand(questions[count][1]);
        
        opt1.setText(questions[count][2]);
        opt1.setActionCommand(questions[count][2]);
        
        opt2.setText(questions[count][3]);
        opt2.setActionCommand(questions[count][3]);
        
        opt3.setText(questions[count][4]);
        opt3.setActionCommand(questions[count][4]);
        
        groupoptions.clearSelection();
        
    }

    public static void main(String[] args){
        new Quiz("user");
        count=0;
    }
}
