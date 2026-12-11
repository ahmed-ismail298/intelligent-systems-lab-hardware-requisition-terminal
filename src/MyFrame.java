import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;

public class MyFrame extends JFrame implements ActionListener{

    ArrayList<Image> icons = new ArrayList<>();
    ImageIcon gear ;
    JPanel signIn;
    JTextField name;
    JTextField id;

    MyFrame(){

        gear = new ImageIcon(getClass().getResource("/assets/gear.png"));
        icons.add(gear.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH));
        this.setIconImages(icons);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
        this.setSize(1000,1000);    
        this.setResizable(false);
        this.getContentPane().setBackground(Color.lightGray);
        this.setLayout(new BorderLayout());
        this.setIconImage(gear.getImage());
        
        signIn = new JPanel();

        name = new JTextField("Enter Your Full name");
        id = new JTextField("Enter Your university Id");



        signIn.add(name);
        signIn.add(id);

        this.add(signIn);
        this.setVisible(true);   
    }


    @Override
    public void actionPerformed(ActionEvent arg0) {
        
    }
    
}
