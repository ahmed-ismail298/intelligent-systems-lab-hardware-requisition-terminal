import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class MyFrame extends JFrame implements ActionListener{

    private Base ESP32 = new Base("ESP32 IoT Kit", 35);
    private Base Raspberry = new Base("Raspberry Pi 5 Edge Kit", 85);
    private Base STM32 = new Base("STM32 Robotics Kit", 60);
    private Base studentBase;

    private AddOn LiDAR =  new AddOn("LiDAR Sensor", 45);
    private AddOn OLED =  new AddOn("OLED Display Pack", 12);
    private AddOn IMU =  new AddOn("IMU 9-Axis Module", 18);
    private ArrayList<AddOn> studentAddOn;

    private Pickup lab = new Pickup("Main Engineering Lab Pickup", 0);
    private Pickup locker = new Pickup("Express Campus Locker", 5);
    private Pickup Courier = new Pickup("Overnight Courier", 15);
    private Pickup studentPickup;

    private Student student;
    private ArrayList<Image> icons = new ArrayList<>();
    private ImageIcon gear ;
    private JPanel signIn;
    private JLabel nameLabel;
    private JTextField name;
    private JLabel idLabel;
    private JTextField id;
    private JButton submit;
    private JLabel error;
    private JButton reset;
    
    private ImageIcon rawcheck = new ImageIcon(getClass().getResource("/assets/check.png"));
    private ImageIcon rawXicon = new ImageIcon(getClass().getResource("/assets/X.png"));

    private Image scaledCheck = rawcheck.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
    private Image scaledXicon = rawXicon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

    private ImageIcon check;
    private ImageIcon Xicon;

    private JPanel choiceRadio;
    private JLabel guide1;
    private JRadioButton choiceESP32;
    private JRadioButton choiceRaspberry;
    private JRadioButton choiceSTM32;
    private ButtonGroup choiceBase;

    private JPanel choiceBox;
    private JLabel guide2;
    private JCheckBox choiceLiDAR;
    private JCheckBox choiceOLED;
    private JCheckBox choiceIMU;

    MyFrame(){

        gear = new ImageIcon(getClass().getResource("/assets/gear.png"));
        icons.add(gear.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH));
        icons.add(gear.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH));

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
        this.setSize(1000,1000);    
        this.setResizable(false);
        this.getContentPane().setBackground(new Color(0x2E3E64));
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
        
        error = new JLabel("Make sure To enter Your full name and a 7-digit id!");
        error.setBounds(360, 0, 650, 200);
        error.setVerticalTextPosition(JLabel.TOP);
        error.setVisible(false);
        error.setFont(new Font("Arial", Font.BOLD, 25));
        error.setForeground(Color.red);

        check = new ImageIcon(scaledCheck);
        Xicon = new ImageIcon(scaledXicon);

        guide1 = new JLabel("Choose one ONLY");
        guide1.setFont(new Font("Arial", Font.BOLD, 20));

        guide2 = new JLabel("Choose one or multiple");
        guide2.setFont(new Font("Arial", Font.BOLD, 20));

        choiceESP32 = new JRadioButton();
        choiceESP32.setText(ESP32.toString());
        choiceESP32.setFont(new Font("Arial", Font.BOLD, 20));
        choiceESP32.setFocusable(false);
        choiceESP32.setIcon(Xicon);
        choiceESP32.setSelectedIcon(check);
        choiceESP32.addActionListener(this);

        choiceRaspberry = new JRadioButton();
        choiceRaspberry.setText(Raspberry.toString());
        choiceRaspberry.setFont(new Font("Arial", Font.BOLD, 20));
        choiceRaspberry.setFocusable(false);
        choiceRaspberry.setIcon(Xicon);
        choiceRaspberry.setSelectedIcon(check);
        choiceRaspberry.addActionListener(this);

        choiceSTM32 = new JRadioButton();
        choiceSTM32.setText(STM32.toString());
        choiceSTM32.setFont(new Font("Arial", Font.BOLD, 20));
        choiceSTM32.setFocusable(false);
        choiceSTM32.setIcon(Xicon);
        choiceSTM32.setSelectedIcon(check);
        choiceSTM32.addActionListener(this);

        choiceBase = new ButtonGroup();
        choiceBase.add(choiceESP32);
        choiceBase.add(choiceRaspberry);
        choiceBase.add(choiceSTM32);
        
        choiceRadio = new JPanel();
        choiceRadio.setBounds(5, 250, 350, 200);
        choiceRadio.setBackground(Color.lightGray);
        choiceRadio.setLayout(new GridLayout(4,1));
        choiceRadio.add(guide1);
        choiceRadio.add(choiceESP32);
        choiceRadio.add(choiceRaspberry);
        choiceRadio.add(choiceSTM32);
        setPanelDisabled(choiceRadio);

        choiceLiDAR = new JCheckBox();
        choiceLiDAR.setText(LiDAR.toString());
        choiceLiDAR.setFont(new Font("Arial", Font.BOLD, 20));
        choiceLiDAR.setFocusable(false);
        choiceLiDAR.setIcon(Xicon);
        choiceLiDAR.setSelectedIcon(check);
        choiceLiDAR.addActionListener(this);

        choiceOLED = new JCheckBox();
        choiceOLED.setText(OLED.toString());
        choiceOLED.setFont(new Font("Arial", Font.BOLD, 20));
        choiceOLED.setFocusable(false);
        choiceOLED.setIcon(Xicon);
        choiceOLED.setSelectedIcon(check);
        choiceOLED.addActionListener(this);

        choiceIMU = new JCheckBox();
        choiceIMU.setText(IMU.toString());
        choiceIMU.setFont(new Font("Arial", Font.BOLD, 20));
        choiceIMU.setFocusable(false);
        choiceIMU.setIcon(Xicon);
        choiceIMU.setSelectedIcon(check);
        choiceIMU.addActionListener(this);

        choiceBox = new JPanel();
        choiceBox.setBounds(5, 455, 350, 200);
        choiceBox.setBackground(Color.lightGray);
        choiceBox.setLayout(new GridLayout(4,1));
        choiceBox.add(guide2);
        choiceBox.add(choiceLiDAR);
        choiceBox.add(choiceOLED);
        choiceBox.add(choiceIMU);
        setPanelDisabled(choiceBox);

        this.add(signIn);
        this.add(error);
        this.add(choiceRadio);
        this.add(choiceBox);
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
                setPanelEnabled(choiceRadio);
                setPanelEnabled(choiceBox);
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
            setPanelDisabled(choiceRadio);
            setPanelDisabled(choiceBox);
            studentBase = null;
            studentAddOn = null;
            studentPickup = null;
        }

        if(e.getSource() == choiceESP32){
            studentBase = ESP32;
        }
        else if(e.getSource() == choiceRaspberry){
            studentBase = Raspberry;
        }
        else if(e.getSource() == choiceSTM32){
            studentBase = STM32;
        }

        if(e.getSource() == choiceLiDAR){
            if(choiceLiDAR.isSelected()){
                studentAddOn.add(LiDAR);
            }
            else{
                studentAddOn.remove(LiDAR);
            }
        }
        else if(e.getSource() == choiceOLED){
            if(choiceLiDAR.isSelected()){
                studentAddOn.add(OLED);
            }
            else{
                studentAddOn.remove(OLED);
            }
        }
        else if(e.getSource() == choiceIMU){
            if(choiceLiDAR.isSelected()){
                studentAddOn.add(IMU);
            }
            else{
                studentAddOn.remove(IMU);
            }
        }
    }
    
    public void setPanelEnabled(JPanel panel){
        for(Component comp : panel.getComponents()){
            comp.setEnabled(true);
        }
    }

    public void setPanelDisabled(JPanel panel){
        for(Component comp : panel.getComponents()){
            comp.setEnabled(false);
        }
    }
}
