import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class MyFrame extends JFrame implements ActionListener{

    Student student;
    ArrayList<Image> icons = new ArrayList<>();
    ImageIcon gear ;
    JPanel signIn;
    JLabel nameLabel;
    JTextField name;
    JLabel idLabel;
    JTextField id;
    JButton submit;
    JLabel error;
    JButton reset;

    MyFrame(){

        gear = new ImageIcon(getClass().getResource("/assets/gear.png"));
        icons.add(gear.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH));

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
        this.setSize(1000,1000);    
        this.setResizable(false);
        this.getContentPane().setBackground(Color.lightGray);
        this.setLayout(null);
        this.setIconImages(icons);
        
        signIn = new JPanel();
        signIn.setBounds(5, 5, 350, 240);
        signIn.setBackground(Color.lightGray);
        signIn.setLayout(new GridLayout(6,1));

        nameLabel = new JLabel("Enter Your Full name");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        name = new JTextField();
        name.setFont(new Font("Arial", Font.BOLD, 20));


        idLabel = new JLabel("Enter Your university Id");
        idLabel.setFont(new Font("Arial", Font.BOLD, 20));
        id = new JTextField();
        id.setFont(new Font("Arial", Font.BOLD, 20));

        submit = new JButton("Submit");
        submit.setFocusable(false);
        submit.addActionListener(this);

        reset = new JButton("reset");
        reset.setFocusable(false);
        reset.addActionListener(this);
        reset.setEnabled(false);
        
        signIn.add(nameLabel);
        signIn.add(name);
        signIn.add(idLabel);
        signIn.add(id);
        signIn.add(submit);
        signIn.add(reset);
        
        error = new JLabel("Make sure To enter Your full name and a 7-digit id");
        error.setBounds(360, 0, 650, 200);
        error.setVerticalTextPosition(JLabel.TOP);
        error.setVisible(false);
        error.setFont(new Font("Arial", Font.BOLD, 25));
        error.setForeground(Color.red);
        

        this.add(signIn);
        this.add(error);
        this.setVisible(true);   
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == submit){
            try{
                student = new Student(name.getText(), Integer.parseInt(id.getText()));
                name.setEditable(false);
                id.setEditable(false);
                submit.setEnabled(false);
                reset.setEnabled(true);
                signIn.setBackground(Color.green);
                error.setVisible(false);
            }
            catch(IllegalArgumentException s){
                error.setVisible(true);
            }
        }
        else if(e.getSource() == reset){
            student.reset();
            student = null;
            name.setEditable(true);
            name.setText("");
            id.setEditable(true);
            id.setText("");
            submit.setEnabled(true);
            signIn.setBackground(Color.lightGray);
            reset.setEnabled(false);
        }
    }
    
}
