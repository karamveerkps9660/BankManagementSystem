import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;


public class signupThree extends JFrame implements ActionListener {

    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton sumbit ,cancel;
    String formno;

     signupThree(String formno){
         this.formno=formno;
         setLayout(null);

        JLabel l1=new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(280,40,400,40);
        add(l1);

         JLabel type=new JLabel("Account type");
         type.setFont(new Font("Raleway",Font.BOLD,22));
         type.setBounds(100,140,200,40);
         add(type);

         r1=new JRadioButton("Saving Account");
         r1.setFont(new Font("Raleway",Font.BOLD,20));
         r1.setBackground(Color.WHITE);
         r1.setBounds(100,190,240,20);
         add(r1);

         r2=new JRadioButton("Fixed Deposite Account");
         r2.setFont(new Font("Raleway",Font.BOLD,20));
         r2.setBackground(Color.WHITE);
         r2.setBounds(350,190,240,20);
         add(r2);

         r3=new JRadioButton("Current Account");
         r3.setFont(new Font("Raleway",Font.BOLD,20));
         r3.setBackground(Color.WHITE);
         r3.setBounds(100,220,240,20);
         add(r3);

         r4=new JRadioButton("Reccuring Deposite Account");
         r4.setFont(new Font("Raleway",Font.BOLD,20));
         r4.setBackground(Color.WHITE);
         r4.setBounds(350,220,240,20);
         add(r4);

         ButtonGroup groupaccount=new ButtonGroup();
         groupaccount.add(r1);
         groupaccount.add(r2);
         groupaccount.add(r3);
         groupaccount.add(r4);

         JLabel card=new JLabel("Card Number");
         card.setFont(new Font("Raleway",Font.BOLD,22));
         card.setBounds(100,300,250,40);
         add(card);

         JLabel number=new JLabel("XXXX-XXXX-XXXX-4135");
         number.setFont(new Font("Raleway",Font.BOLD,22));
         number.setBounds(350,300,300,30);
         add(number);

         JLabel carddetail=new JLabel("Your 16 digit card number");
         carddetail.setFont(new Font("Raleway",Font.BOLD,12));
         carddetail.setBounds(100,330,300,30);
         add(carddetail);

         JLabel pin=new JLabel("Pin: ");
         pin.setFont(new Font("Raleway",Font.BOLD,22));
         pin.setBounds(100,370,250,30);
         add(pin);

         JLabel pnumber=new JLabel("XXXX");
         pnumber.setFont(new Font("Raleway",Font.BOLD,22));
         pnumber.setBounds(350,370,100,30);
         add(pnumber);

         JLabel pindetail=new JLabel("Your 4 digit pin number");
         pindetail.setFont(new Font("Raleway",Font.BOLD,12));
         pindetail.setBounds(100,400,300,30);
         add(pindetail);

         JLabel services=new JLabel("Services Provider: ");
         services.setFont(new Font("Raleway",Font.BOLD,22));
         services.setBounds(100,470,250,30);
         add(services);

         c1=new JCheckBox("ATM Card");
         c1.setFont(new Font("Raleway",Font.BOLD,16));
         c1.setBackground(Color.WHITE);
         c1.setBounds(100,520,200,30);
         add(c1);

         c2=new JCheckBox("E-statement");
         c2.setFont(new Font("Raleway",Font.BOLD,16));
         c2.setBackground(Color.WHITE);
         c2.setBounds(350,520,200,30);
         add(c2);
         c3=new JCheckBox("Internet Banking");
         c3.setFont(new Font("Raleway",Font.BOLD,16));
         c3.setBackground(Color.WHITE);
         c3.setBounds(100,570,200,30);
         add(c3);
         c4=new JCheckBox("Mobile Banking");
         c4.setFont(new Font("Raleway",Font.BOLD,16));
         c4.setBackground(Color.WHITE);
         c4.setBounds(350,570,200,30);
         add(c4);
         c5=new JCheckBox("Email and Bussiness alerts");
         c5.setFont(new Font("Raleway",Font.BOLD,16));
         c5.setBackground(Color.WHITE);
         c5.setBounds(100,620,200,30);
         add(c5);
         c6=new JCheckBox("Check Book");
         c6.setFont(new Font("Raleway",Font.BOLD,16));
         c6.setBackground(Color.WHITE);
         c6.setBounds(350,620,200,30);
         add(c6);
         c7=new JCheckBox("I hereby declares that the above entered details are correct two the best of my knowledge");
         c7.setFont(new Font("Raleway",Font.BOLD,12));
         c7.setBackground(Color.WHITE);
         c7.setBounds(100,670,700,30);
         add(c7);

         sumbit=new JButton(("Submit"));
         sumbit.setFont(new Font("Raleway",Font.BOLD,14));
         sumbit.setBackground(Color.BLACK);
         sumbit.setForeground(Color.WHITE);
         sumbit.setBounds(250,710,100,30);
         sumbit.addActionListener(this);
         add(sumbit);

         cancel=new JButton(("Cancel"));
         cancel.setFont(new Font("Raleway",Font.BOLD,14));
         cancel.setBackground(Color.BLACK);
         cancel.setForeground(Color.WHITE);
         cancel.setBounds(370,710,100,30);
         cancel.addActionListener(this);
         add(cancel);

         getContentPane().setBackground(Color.WHITE);
        setSize(800,820);
        setLocation(350,0);
        setVisible(true);

         }
         public void actionPerformed(ActionEvent ae){
         if(ae.getSource()==sumbit){
                String accounttype=null;
                if(r1.isSelected()){
                    accounttype="Saving Account";
                }else if(r2.isSelected()){
                    accounttype="Fixed Deposite Account";
                }else if(r3.isSelected()) {
                    accounttype = "Current Account";
                }else if(r4.isSelected()){
                    accounttype="Reccuring Deposite Account";
                }
                Random random=new Random();
                String cardnumber=""+ Math.abs((random.nextLong() % 90000000L) + 50409000000000L);

                String pinnumber=""+ Math.abs((random.nextLong() % 9000L) +1000L);

                String facility="";
                if(c1.isSelected()){
                    facility=facility+"ATM Card";
                }else if(c2.isSelected()){
                    facility=facility+"E-Statement";
                }else if(c3.isSelected()) {
                    facility = facility + "Internet Banking";
                }else if(c4.isSelected()) {
                    facility = facility + "Mobile Banking";
                }else if(c5.isSelected()) {
                    facility = facility + "Email and Bussiness alerts";
                }else if(c6.isSelected()) {
                    facility = facility + "Check Book";
                }

                try{
                    if(accounttype.equals("")){
                        JOptionPane.showMessageDialog(null,"Account type is required");
                    }else{
                        conn c=new conn();
                        String query1="Insert into signupthree values('"+formno+"','"+accounttype+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')";
                        String query2="Insert into login values('"+formno+"','"+cardnumber+"','"+pinnumber+"')";
                        c.s.executeUpdate(query1);
                        c.s.executeUpdate(query2);

                        JOptionPane.showMessageDialog(null,"Card Number: "+cardnumber+ "\n Pin: "+pinnumber);

                        setVisible(false);
                        new Deposit(pinnumber).setVisible(true);

                    }
                }catch (Exception e){
                    System.out.println(e);
                }

         }else if(ae.getSource()==cancel){
             setVisible(false);
             new Login().setVisible(true);
         }
         }


    public static void main(String[] args) {
        new signupThree("");
    }

}
