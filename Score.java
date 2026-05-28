package quiz.application;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Score extends JFrame implements ActionListener{
    Score(String name, int score){
        setBounds(400,150,750,550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/score.png"));
        Image i2 = i1.getImage().getScaledInstance(300,250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,200,300,250);
        add(image);
        
        JLabel heading = new JLabel("Thank you "+name+" for completing Mind Wrecker.");
        heading.setBounds(45,30,700,30);
        heading.setFont(new Font("Viner Hand ITC",Font.PLAIN,30));
        add(heading);
        
        JLabel disscore = new JLabel("Your Score is : "+score);
        disscore.setBounds(350,200,300,30);
        disscore.setFont(new Font("Times New Roman",Font.PLAIN,26));
        add(disscore);
        
        JButton  submit = new JButton("Play Again");
        submit.setBounds(380,270,120,50);
        submit.setFont(new Font("Tahoma",Font.PLAIN, 16));
        submit.setBackground(Color.BLUE);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Login();
    }
    public static void main(String[] args){
        new Score("User",0);
    }
}
