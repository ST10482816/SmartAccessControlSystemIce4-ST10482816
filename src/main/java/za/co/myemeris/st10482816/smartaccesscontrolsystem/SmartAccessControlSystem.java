

package za.co.myemeris.st10482816.smartaccesscontrolsystem;

import java.util.ArrayList;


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
    }
}
