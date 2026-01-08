
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;



public class signupone extends JFrame implements ActionListener  {

    long random;
    JTextField nametextfield,fnametextfield,emailtextfield,addreshtextfield,citytextfield,statetextfield,pintextfield,dobtextfield;
    JButton button;
    JRadioButton male,female,other,married,unmarried;
    JDateChooser dateChooser;
    signupone() {

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000l) + 1000l);
        JLabel formno = new JLabel("APPLICATION FORM No.  " + random);
        formno.setFont(new Font("Raleway", Font.BOLD, 36));
        formno.setBounds(120, 20, 650, 40);
        add(formno);

        JLabel personaldetail = new JLabel("Page 1: Personal Details ");
        personaldetail.setFont(new Font("Raleway", Font.BOLD, 22));
        personaldetail.setBounds(290, 80, 400, 30);
        add(personaldetail);

        JLabel name = new JLabel("Name: ");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 120, 100, 30);
        add(name);

         nametextfield = new JTextField();
        nametextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        nametextfield.setBounds(300, 120, 400, 30);
        add(nametextfield);

        JLabel fname = new JLabel("Father Name: ");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 170, 200, 30);
        add(fname);

         fnametextfield = new JTextField();
        fnametextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        fnametextfield.setBounds(300, 170, 400, 30);
        add(fnametextfield);

        JLabel DOB = new JLabel("Date of Birth: ");
        DOB.setFont(new Font("Raleway", Font.BOLD, 20));
        DOB.setBounds(100, 220, 150, 30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 220, 400, 30);
        dateChooser.setForeground(Color.BLACK);
        add(dateChooser);

        JLabel gender = new JLabel("Gender: ");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 270, 200, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 270, 60, 30);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(400, 270, 120, 30);
        female.setBackground(Color.WHITE);
        add(female);

        other = new JRadioButton("Other");
        other.setBounds(530, 270, 60, 30);
        other.setBackground(Color.WHITE);
        add(other);

        ButtonGroup buttongroup = new ButtonGroup();
        buttongroup.add(male);
        buttongroup.add(female);
        buttongroup.add(other);

        JLabel email = new JLabel("Email: ");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 320, 300, 30);
        add(email);

        emailtextfield = new JTextField();
        emailtextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        emailtextfield.setBounds(300, 320, 400, 30);
        add(emailtextfield);

        JLabel maritalstatus = new JLabel("Marital Status: ");
        maritalstatus.setFont(new Font("Raleway", Font.BOLD, 20));
        maritalstatus.setBounds(100, 370, 200, 30);
        add(maritalstatus);

        married = new JRadioButton("Married");
        married.setBounds(300, 370, 120, 30);
        married.setBackground(Color.WHITE);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(440, 370, 120, 30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        ButtonGroup buttongroup1 = new ButtonGroup();
        buttongroup1.add(married);
        buttongroup1.add(unmarried);


        JLabel address = new JLabel("Address: ");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 420, 200, 30);
        add(address);

        addreshtextfield = new JTextField();
        addreshtextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        addreshtextfield.setBounds(300, 420, 400, 30);
        add(addreshtextfield);

        JLabel city = new JLabel("City: ");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 470, 200, 30);
        add(city);

        citytextfield = new JTextField();
        citytextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        citytextfield.setBounds(300, 470, 400, 30);
        add(citytextfield);

        JLabel state = new JLabel("State: ");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 520, 200, 30);
        add(state);

        statetextfield = new JTextField();
        statetextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        statetextfield.setBounds(300, 520, 400, 30);
        add(statetextfield);

        JLabel pincode = new JLabel("Pin Code: ");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 570, 200, 30);
        add(pincode);

        pintextfield = new JTextField();
        pintextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        pintextfield.setBounds(300, 570, 400, 30);
        add(pintextfield);

        button = new JButton("Next");
        button.setForeground(Color.white);
        button.setBackground(Color.black);
        button.setFont(new Font("Raleway", Font.BOLD, 16));
        button.setBounds(450, 650, 100, 30);
        button.addActionListener(this);
        add(button);

        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae) {
        String formno = "" + random;
        String name = nametextfield.getText();
        String fname = fnametextfield.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (male.isSelected()) {
            gender = "male";
        } else if (female.isSelected()) {
            gender = "female";
        } else if (other.isSelected()) {
            gender = "other";
        }
        String email = emailtextfield.getText();
        String marital = null;
        if (married.isSelected()) {
            marital = "marrried";
        } else if (unmarried.isSelected()) {
            marital = "unmarried";
        }
        String addresh = addreshtextfield.getText();
        String city = citytextfield.getText();
        String state = statetextfield.getText();
        String pin = pintextfield.getText();

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"Name is required");
            }else{
                conn c=new conn();
                String query="insert into signup values('"+formno+"' ,'"+name+"' ,'"+fname+"' ,'"+dob+"' ,'"+gender+"' ,'"+email+"' ,'"+marital+"' ,'"+addresh+"' ,'"+city+"' ,'"+state+"' ,'"+pin+"')";
                c.s.executeUpdate(query);
            }
        }catch(Exception e){
            System.out.println(e);
        }
        setVisible(false);
        new signupTwo(formno).setVisible(true);
    }
    public static void main (String[] args){

        new signupone();
            }
}
