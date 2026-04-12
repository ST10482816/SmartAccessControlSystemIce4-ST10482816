

package za.co.myemeris.st10482816.smartaccesscontrolsystem;

import java.awt.event.*;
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
      private User findUser(String username, String pin){
            for(User user: users){
                if(user.getUsername().equals(username) && user.getPin().equals(pin)){
                    return user;
                }
            }
            return null;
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
        
        
        //method checks inputs against valid users
        buttonLogin.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String username = textUsername.getText();
                String pin = new String(textPin.getPassword());
                
                User found = findUser(username, pin);
                
                if(found != null){
                    frame.dispose();
                    showWelcomeMsg(found);
                } else {
                    JOptionPane.showMessageDialog(frame, "Attempt failed, try again");
                }
            }
        });
    }
    private void showWelcomeMsg(User user){
        String username = user.getUsername();
        int role = user.getRole();
        
        String roleMessage = "";

        // Switch case based on role
        switch (role) {
            case 1:
                roleMessage = "You're on the Admin menu";
                break;
            case 2:
                roleMessage = "You're on the Staff menu";
                break;
            case 3:
                roleMessage = "You're on the Visitor menu";
                break;
        }
        JFrame welcomeFrame = new JFrame("Welcome");
        welcomeFrame.setSize(400, 600);
        welcomeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        welcomeFrame.setLocationRelativeTo(null);
        
        JLabel welcomeLabel = new JLabel("Welcome " + username, SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 60, 400, 50);

        JLabel roleLabel = new JLabel(roleMessage, SwingConstants.CENTER);
        roleLabel.setBounds(0, 100, 450, 30);
        
        welcomeFrame.add(welcomeLabel);
        welcomeFrame.add(roleLabel);
        welcomeFrame.setLayout(null);
        welcomeFrame.setVisible(true);
    }
    
}
