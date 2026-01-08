import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquery extends JFrame implements ActionListener {

    JButton back;
    String pinnumber;

    BalanceEnquery( String pinnumber){

        this.pinnumber=pinnumber;

        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        back =new JButton("BACK");
        back.setBounds(375,450,80,25);
        back.addActionListener(this);
        image.add(back);

        conn c=new conn();
        int balance =0;
        try{

            ResultSet rs=c.s.executeQuery("select * from bank where pin = '"+pinnumber+"' ");
            while(rs.next()){
                if(rs.getString("type").equals("Deposit")){
                    balance +=Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            }catch (Exception e){
            System.out.println(e);
        }

        JLabel text =new JLabel("Your Current Amount Balance");
        text.setForeground(Color.WHITE);
        text.setBounds(370,380,200,45);
        image.add(text);

        JLabel text2 =new JLabel("is"+ balance);
        text2.setForeground(Color.WHITE);
        text2.setBounds(370,400,200,45);
        image.add(text2);

        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transactions(pinnumber).setVisible(true);
    }

    public static void main(String[] args) {
         new BalanceEnquery("");
    }
}
