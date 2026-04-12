

package za.co.myemeris.st10482816.smartaccesscontrolsystem;

import java.util.ArrayList;
import javax.swing.*;

public class SmartAccessControlSystem {

      private ArrayList<User> users;
      
      public SmartAccessControlSystem(){
          users = new ArrayList<>();
          initialiseUsers();
      }
        
      private void initialiseUsers(){
          users.add(new User("eadmin", "99999", 1)); //emeergencey admin
          users.add(new User("hamack", "12345", 2)); //staff
          users.add(new User("jodoe", "55555", 1)); // admin
          users.add(new User("josmith", "54321", 3)); //visitor
          
      }
    
    public static void main(String[] args) {
         SmartAccessControlSystem system = new SmartAccessControlSystem();
            system.displayLoginFrame();
    }
    
    
    
    public void displayLoginFrame(){
        JFrame frame = new JFrame("Login");
        frame.setSize(350,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        JLabel labelUsername = new JLabel("Username: ");
        JLabel labelPin = new JLabel("PIN: ");
        
        JTextField textUsername = new JTextField(15);
        JPasswordField textPin = new JPasswordField(15);
        
        JButton buttonLogin = new JButton("Login");
        
        labelUsername.setBounds(50, 40, 100, 25);
        textUsername.setBounds(150, 40, 130, 25);
        
        labelPin.setBounds(50, 80, 100, 25);
        textPin.setBounds(150, 80, 130, 25);
        
        buttonLogin.setBounds(130, 130, 80, 30);
        
        
        frame.add(labelUsername);
        frame.add(textUsername);
        frame.add(labelPin);
        frame.add(textPin);
        frame.add(buttonLogin);

        frame.setLayout(null);
        frame.setVisible(true);
    }
    
    
}
