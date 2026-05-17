package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField nameText, ageText, salaryText, phoneText, aadharText, emailText;
    JRadioButton radioButtonM, radioButtonF;
    JComboBox<String> comboBox;
    JButton add, back;

    AddEmployee() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 490);
        panel.setLayout(null);
        panel.setBackground(new Color(3, 45, 48));
        add(panel);

        JLabel name = new JLabel("NAME");
        name.setBounds(60, 30, 150, 27);
        name.setForeground(Color.WHITE);
        panel.add(name);

        nameText = new JTextField();
        nameText.setBounds(200, 30, 150, 27);
        panel.add(nameText);

        JLabel age = new JLabel("AGE");
        age.setBounds(60, 80, 150, 27);
        age.setForeground(Color.WHITE);
        panel.add(age);

        ageText = new JTextField();
        ageText.setBounds(200, 80, 150, 27);
        panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(60, 120, 150, 27);
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(200, 120, 70, 27);
        radioButtonM.setBackground(new Color(3, 45, 48));
        radioButtonM.setForeground(Color.WHITE);
        panel.add(radioButtonM);

        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(280, 120, 100, 27);
        radioButtonF.setBackground(new Color(3, 45, 48));
        radioButtonF.setForeground(Color.WHITE);
        panel.add(radioButtonF);

        ButtonGroup bg = new ButtonGroup();
        bg.add(radioButtonM);
        bg.add(radioButtonF);

        JLabel job = new JLabel("JOB");
        job.setBounds(60, 170, 150, 27);
        job.setForeground(Color.WHITE);
        panel.add(job);

        comboBox = new JComboBox<>(new String[]{
                "Front Desk","Housekeeping","Kitchen Staff",
                "Room Service","Manager","Accountant","Chef"
        });
        comboBox.setBounds(200, 170, 150, 27);
        panel.add(comboBox);

        JLabel salary = new JLabel("SALARY");
        salary.setBounds(60, 220, 150, 27);
        salary.setForeground(Color.WHITE);
        panel.add(salary);

        salaryText = new JTextField();
        salaryText.setBounds(200, 220, 150, 27);
        panel.add(salaryText);

        JLabel phone = new JLabel("PHONE");
        phone.setBounds(60, 270, 150, 27);
        phone.setForeground(Color.WHITE);
        panel.add(phone);

        phoneText = new JTextField();
        phoneText.setBounds(200, 270, 150, 27);
        panel.add(phoneText);

        JLabel aadhar = new JLabel("AADHAR");
        aadhar.setBounds(60, 320, 150, 27);
        aadhar.setForeground(Color.WHITE);
        panel.add(aadhar);

        aadharText = new JTextField();
        aadharText.setBounds(200, 320, 150, 27);
        panel.add(aadharText);

        JLabel email = new JLabel("EMAIL");
        email.setBounds(60, 370, 150, 27);
        email.setForeground(Color.WHITE);
        panel.add(email);

        emailText = new JTextField();
        emailText.setBounds(200, 370, 150, 27);
        panel.add(emailText);

        JLabel title = new JLabel("ADD EMPLOYEE DETAILS");
        title.setBounds(420, 20, 400, 35);
        title.setFont(new Font("Tahoma", Font.BOLD, 25));
        title.setForeground(Color.WHITE);
        panel.add(title);

        add = new JButton("ADD");
        add.setBounds(200, 420, 100, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setFocusPainted(false);
        add.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); // 👈 WHITE BORDER
        add.setOpaque(true);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(80, 420, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); // 👈 WHITE BORDER
        back.setOpaque(true);
        back.addActionListener(this);
        panel.add(back);

        // Image
        try {
            ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
            Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
            JLabel label = new JLabel(new ImageIcon(image));
            label.setBounds(500, 100, 300, 300);
            panel.add(label);
        } catch (Exception e) {
            System.out.println("Image not found");
        }

        setUndecorated(true);
        setLayout(null);
        setSize(900, 490);

        // ✅ LEFT SIDE MIDDLE POSITION
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = 0;
        int y = (screenSize.height - getHeight()) / 2;
        setLocation(x, y);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add) {
            String name = nameText.getText();
            String age = ageText.getText();
            String salary = salaryText.getText();
            String phone = phoneText.getText();
            String email = emailText.getText();
            String aadhar = aadharText.getText();
            String job = (String) comboBox.getSelectedItem();

            String gender = null;
            if (radioButtonM.isSelected()) gender = "MALE";
            else if (radioButtonF.isSelected()) gender = "FEMALE";

            try {
                con c = new con();
                String q = "INSERT INTO employee VALUES('" + name + "','" + age + "','" + gender + "','" + job + "','" + salary + "','" + phone + "','" + email + "','" + aadhar + "')";

                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Employee Added Successfully ✅");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}