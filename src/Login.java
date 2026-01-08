import org.w3c.dom.events.Event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login,clear,signup;
    JTextField cardtextfield;
    JPasswordField pintextfield;
    Login(){
        setLayout(null);

        setTitle("AUTOMATED TELLER MACHINE");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("bank.jpg"));
        Image i2= i1.getImage().getScaledInstance(100,100,100);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);
        getContentPane().setBackground(Color.WHITE);

        JLabel text=new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD,38));
        text.setBounds(200,40,400,40);
        add(text);

        JLabel cardno=new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD,38));
        cardno.setBounds(120,150,150,40);
        add(cardno);

         cardtextfield=new JTextField();
        cardtextfield.setBounds(300,150,250,40);
        cardtextfield.setFont(new Font("Arial",Font.BOLD,26));
        add(cardtextfield);

        JLabel Pin=new JLabel("PIN:");
        Pin.setFont(new Font("Raleway", Font.BOLD,38));
        Pin.setBounds(120,220,150,100);
        add(Pin);

         pintextfield=new JPasswordField();
        pintextfield.setBounds(300,250,250,40);
        pintextfield.setFont(new Font("Arial",Font.BOLD,26));
        add(pintextfield);

        login=new JButton("SIGN IN");
        login.setBounds(300,310,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

         clear=new JButton("CLEAR");
        clear.setBounds(450,310,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

         signup=new JButton("SIGN UP");
        signup.setBounds(300,370,250,30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);

        setSize(800,480);
        setVisible(true);
        setLocation(350,280);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == clear){
            cardtextfield.setText("");
            pintextfield.setText("");
        }else if(ae.getSource() == login){
            conn c=new conn();
            String Cardnumber=cardtextfield.getText();
            String Pinnumber=pintextfield.getText();
            String query = "select * from login where cardnumber = '"+Cardnumber+"' and pinnumber = '"+Pinnumber+"'";
            try{
                ResultSet rs =c.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transactions(Pinnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
                }
            }catch (Exception e){
                System.out.println(e);
            }

        }else if(ae.getSource()==signup){
            setVisible(false);
            new signupone().setVisible(true);
        }

    }

    public static void main(String[] args) {
        Login lg=new Login();
    }
}
