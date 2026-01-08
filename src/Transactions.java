import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Transactions extends JFrame implements ActionListener {


    JButton deposit,balanceenquiry,fastcash,ministatement,pinchange,withdrawl,exit;
     String pinnumber;
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text =new JLabel("Please Select Your Transcation");
        text.setBounds(375,275,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,12));
        image.add(text);

         deposit =new JButton("Deposit");
        deposit.setBounds(375,340,80,25);
        deposit.addActionListener(this);
        image.add(deposit);

         balanceenquiry =new JButton("Balance Enquiry");
        balanceenquiry.setBounds(375,380,80,25);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

         fastcash =new JButton(" FastCash");
        fastcash.setBounds(375,420,80,25);
        fastcash.addActionListener(this);
        image.add(fastcash);

         ministatement =new JButton("MiniStatement");
        ministatement.setBounds(460,340,100,25);
        ministatement.addActionListener(this);
        image.add(ministatement);

         pinchange =new JButton("Pinchange");
        pinchange.setBounds(460,380,100,25);
        pinchange.addActionListener(this);
        image.add(pinchange);

        withdrawl =new JButton("withdrawl");
        withdrawl.setBounds(460,420,100,25);
        withdrawl.addActionListener(this);
        image.add(withdrawl);

         exit =new JButton("Exit");
        exit.setBounds(375,450,80,25);
        exit.addActionListener(this);
        image.add(exit);



        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);


    }

    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == exit){
            System.exit(0);
        }else if(ae.getSource() == deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource() == withdrawl){
            setVisible(false);
            new Withdrawl(pinnumber).setVisible(true);
        }else if(ae.getSource() == fastcash){
            setVisible(false);
            new fastcash(pinnumber).setVisible(true);
        }else if (ae.getSource()== pinchange){
            setVisible(false);
            new Pinchange(pinnumber).setVisible(true);
        }else if(ae.getSource()==balanceenquiry){
            setVisible(false);
            new BalanceEnquery(pinnumber).setVisible(true);
        }else if(ae.getSource()==ministatement){
            setVisible(false);
            new Ministatement(pinnumber).setVisible(true);
        }
    }


    public static void main(String[] args) {
        new Transactions("");
    }
}
