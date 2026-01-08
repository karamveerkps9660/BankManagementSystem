import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Random;

public class signupTwo extends JFrame implements ActionListener {

        long random;
        JTextField pan,aadhar;
        JButton button;
        JRadioButton syes,sno,eyes,eno;
        JComboBox religion,category,income,valeduation,occupation;
        String formno;
        signupTwo(String formno) {
            this.formno=formno;
            setLayout(null);

            getContentPane().setBackground(Color.WHITE);

            setTitle("NEW ACCOUNT APPLICATION PAGE --2");


            JLabel additionaldetail = new JLabel("Page 2: Additional Details ");
            additionaldetail.setFont(new Font("Raleway", Font.BOLD, 22));
            additionaldetail.setBounds(290, 80, 400, 30);
            add(additionaldetail);

            JLabel name = new JLabel("Religion: ");
            name.setFont(new Font("Raleway", Font.BOLD, 20));
            name.setBounds(100, 120, 100, 30);
            add(name);

            String valreligion[]={"Hindu","Muslim","Christian","sikh"};
             religion=new JComboBox(valreligion);
            religion.setBounds(300, 120, 400, 30);
            religion.setBackground(Color.WHITE);
            add(religion);


            JLabel Category = new JLabel("Category: ");
            Category.setFont(new Font("Raleway", Font.BOLD, 20));
            Category.setBounds(100, 170, 200, 30);
            add(Category);

            String valcategory[]={"General","ST/SC","OBC"};
            category=new JComboBox(valcategory);
            category.setBackground(Color.WHITE);
            category.setBounds(300, 170, 400, 30);
            add(category);


            JLabel Income = new JLabel("Income: ");
            Income.setFont(new Font("Raleway", Font.BOLD, 20));
            Income.setBounds(100, 220, 150, 30);
            add(Income);

            String valincome[]={"Null","<100000","<150000","up to 150000"};
            income=new JComboBox(valincome);
            income.setBackground(Color.WHITE);
            income.setBounds(300, 220, 400, 30);
            add(income);


            JLabel education = new JLabel("Educational");
            education.setFont(new Font("Raleway", Font.BOLD, 20));
            education.setBounds(100, 270, 200, 30);
            add(education);

            String educationvalues[]={"8th","10th","12th","Graduate"};
             valeduation=new JComboBox(educationvalues);
            valeduation.setBackground(Color.WHITE);
            valeduation.setBounds(300, 280, 400, 30);
            add(valeduation);

            JLabel qualification = new JLabel("Qualification: ");
            qualification.setFont(new Font("Raleway", Font.BOLD, 20));
            qualification.setBounds(100, 295, 300, 30);
            add(qualification);


            JLabel Occupation = new JLabel("Occupation: ");
            Occupation.setFont(new Font("Raleway", Font.BOLD, 20));
            Occupation.setBounds(100, 370, 200, 30);
            add(Occupation);

            String occupationvalues[]={"Salaried","Self-employed","Business man","Farmer"};
             occupation=new JComboBox(occupationvalues);
            occupation.setBackground(Color.WHITE);
            occupation.setBounds(300, 370, 400, 30);
            add(occupation);


            JLabel Pan = new JLabel("PAN NO: ");
            Pan.setFont(new Font("Raleway", Font.BOLD, 20));
            Pan.setBounds(100, 420, 200, 30);
            add(Pan);

            pan = new JTextField();
            pan.setFont(new Font("Raleway", Font.BOLD, 14));
            pan.setBounds(300, 420, 400, 30);
            add(pan);

            JLabel Aadhar = new JLabel("Aadhar No: ");
            Aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
            Aadhar.setBounds(100, 470, 200, 30);
            add(Aadhar);

            aadhar = new JTextField();
            aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
            aadhar.setBounds(300, 470, 400, 30);
            add(aadhar);

            JLabel senior= new JLabel("Senior Citizen: ");
            senior.setFont(new Font("Raleway", Font.BOLD, 20));
            senior.setBounds(100, 520, 200, 30);
            add(senior);

            syes = new JRadioButton("Yes");
            syes.setBounds(300, 520, 120, 30);
            syes.setBackground(Color.WHITE);
            add(syes);

            sno = new JRadioButton("No");
            sno.setBounds(440, 520, 120, 30);
            sno.setBackground(Color.WHITE);
            add(sno);

            ButtonGroup buttongroup1 = new ButtonGroup();
            buttongroup1.add(syes);
            buttongroup1.add(sno);


            JLabel exist = new JLabel("Exisiting Account: ");
            exist.setFont(new Font("Raleway", Font.BOLD, 20));
            exist.setBounds(100, 570, 200, 30);
            add(exist);

            eyes = new JRadioButton("Yes");
            eyes.setBounds(300, 570, 120, 30);
            eyes.setBackground(Color.WHITE);
            add(eyes);

            eno = new JRadioButton("No");
            eno.setBounds(440, 570, 120, 30);
            eno.setBackground(Color.WHITE);
            add(eno);

            ButtonGroup buttongroup2 = new ButtonGroup();
            buttongroup1.add(syes);
            buttongroup1.add(sno);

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
            String sreligion = (String) religion.getSelectedItem();
            String scategory = (String) category.getSelectedItem();
            String sincome = (String) income.getSelectedItem();
            String seducation = (String) valeduation.getSelectedItem();
            String soccupation = (String) occupation.getSelectedItem();
            String senior = null;
            if (syes.isSelected()) {
                senior = "Yes";
            } else if (sno.isSelected()) {
                senior = "No";
            }
            String span = pan.getText();
            String exixting = null;
            if (eyes.isSelected()) {
                exixting = "Yes";
            } else if (eno.isSelected()) {
                exixting = "No";
            }
            String saadhar = aadhar.getText();


            try {
                conn c = new conn();
                String query = "insert into signup2 values('" + formno + "' ,'" + sreligion + "' ,'" + scategory + "' ,'" + sincome + "' ,'" + seducation + "' ,'" + soccupation + "' ,'" + senior + "' ,'" + span + "' ,'" + exixting + "','" + saadhar + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new signupThree(formno).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
        public static void main (String[] args){

            new signupTwo("");
        }
    }


