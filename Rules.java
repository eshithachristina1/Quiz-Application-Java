package quiz.application;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener{
    String name;
    JButton start, back;
    Rules(String name){
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Welcome "+name+" to Mind Wrecker");
        heading.setBounds(20,60,700,45);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD,40));
        heading.setForeground(new Color(30,144,252));
        add(heading);
        
        JLabel rules = new JLabel("Welcome "+name+" Mind Wrecker");
        rules.setBounds(20,90,700,350);
        rules.setFont(new Font("Tohama", Font.PLAIN,16));
        rules.setText(
                "<html>"+
                        "1. There are a total of 10 questions."+"<br><br>"+
                        "2. Each question has 4 options."+"<br><br>"+
                        "3. The time for each question is 15 seconds."+"<br><br>"+
                        "4. After selecting an option click on next."+"<br><br>"+
                        "5. You can use clue only once in the complete quiz to eliminate 2 options."+"<br><br>"+
                        "6. Submit option is only enabled after the last question."+"<br><br>"+
                 "<html>"       
        );
        add(rules);
        
        back = new JButton("Back");
        back.setBounds(250,500,100,30);
        back.setBackground(Color.blue);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back); 
        
        start = new JButton("Start");
        start.setBounds(400,500,100,30);
        start.setBackground(Color.blue);
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);
        
        setSize(800,650);
        setLocation(350,100);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource()==start)
        {   setVisible(false);
            new Quiz(name);
        }else{
            setVisible(false);
            new Login();
        }
    }
    public static void main(String[] args){
        new Rules("User");
    }
}
