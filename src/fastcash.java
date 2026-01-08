import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class fastcash extends JFrame implements ActionListener {


    JButton deposit,balanceenquiry,fastcash,ministatement,pinchange,withdrawl,exit;
    String pinnumber;
    fastcash(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text =new JLabel("Select Withdrawl Amount");
        text.setBounds(375,275,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,14));
        image.add(text);

        deposit =new JButton("Rs 100");
        deposit.setBounds(375,340,80,25);
        deposit.addActionListener(this);
        image.add(deposit);

        balanceenquiry =new JButton("Rs 500");
        balanceenquiry.setBounds(375,380,80,25);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

        fastcash =new JButton("Rs 1000");
        fastcash.setBounds(375,420,80,25);
        fastcash.addActionListener(this);
        image.add(fastcash);

        ministatement =new JButton("Rs 2000");
        ministatement.setBounds(460,340,100,25);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange =new JButton("Rs 5000");
        pinchange.setBounds(460,380,100,25);
        pinchange.addActionListener(this);
        image.add(pinchange);

        withdrawl =new JButton("Rs 10000");
        withdrawl.setBounds(460,420,100,25);
        withdrawl.addActionListener(this);
        image.add(withdrawl);

        exit =new JButton("Back");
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
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else {
            String amount=((JButton)ae.getSource()).getText().substring(3);
            conn c=new conn();
            try{

                ResultSet rs=c.s.executeQuery("select * from bank where pin = '"+pinnumber+"' ");
                int balance =0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance +=Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != exit && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }
                Date date =new Date();
                String query = "insert into bank values('" + pinnumber + "','" + date + "' , 'Withdrawl' ,'" + amount + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs " + amount + "Debited Successfully");

                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
            }catch (Exception e){
                System.out.println(e);
            }
        }
    }


    public static void main(String[] args) {

        new fastcash("");
    }
}
