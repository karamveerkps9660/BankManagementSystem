import javax.sql.RowSetListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Pinchange extends JFrame implements ActionListener {

    JPasswordField pin,repin;
    JButton change,back;

    String pinnumber;

    Pinchange(String pinnumber){

        this.pinnumber=pinnumber;
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text=new JLabel("CHANGE YOUR PIN");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(380,280,500,35);
        image.add(text);

        JLabel pintext=new JLabel("NEW PIN");
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System",Font.BOLD,14));
        pintext.setBounds(370,310,100,25);
        image.add(pintext);

         pin =new JPasswordField();
        pin.setFont(new Font("Raleway",Font.BOLD,14));
        pin.setBounds(460,310,90,25);
        image.add(pin);


        JLabel repintext=new JLabel("RE-ENTER ");
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System",Font.BOLD,14));
        repintext.setBounds(370,340,100,25);
        image.add(repintext);

        JLabel repintext2=new JLabel("NEW PIN");
        repintext2.setForeground(Color.WHITE);
        repintext2.setFont(new Font("System",Font.BOLD,14));
        repintext2.setBounds(370,360,100,25);
        image.add(repintext2);

         repin =new JPasswordField();
        repin.setFont(new Font("Raleway",Font.BOLD,14));
        repin.setBounds(460,340,90,25);
        image.add(repin);

         change=new JButton("CHANGE");
        change.setBounds(420,380,100,25);
        change.addActionListener(this);
        image.add(change);

         back=new JButton("BACK");
        back.setBounds(420,415,100,25);
        back.addActionListener(this);
        image.add(back);

        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);


    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == change) {
            try {
                String npin = pin.getText();
                String rpin = repin.getText();
                if (!rpin.equals(npin)) {
                    JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                    return;
                }
                if(npin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Enter PIN");
                    return;
                }
                if(rpin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Re-Enter new PIN");
                    return;
                }

                conn c=new conn();
                String query1="update bank set pin = '"+rpin+"' where pin = '"+pinnumber+"' ";
                String query2="update login set pinnumber = '"+rpin+"' where pinnumber = '"+pinnumber+"' ";
                String query3="update signupthree set pinnumber = '"+rpin+"' where pinnumber = '"+pinnumber+"' ";

                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                c.s.executeUpdate(query3);

                JOptionPane.showMessageDialog(null, "PIN change successfully");

                setVisible(false);
                new Transactions(rpin).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
        else{
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Pinchange("").setVisible(true);
    }
}
