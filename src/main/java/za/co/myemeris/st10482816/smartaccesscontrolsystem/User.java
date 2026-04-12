package za.co.myemeris.st10482816.smartaccesscontrolsystem;

import java.time.LocalDateTime;


public class User {
    
    private String username;
    private String pin;
    private int role;
    private LocalDateTime createdTimestamp;
//    private boolean isLocked;
    
    public User(String username, String pin, int role){
        this.username = username;
        this.pin = pin;
        this.role = role;
        this.createdTimestamp = LocalDateTime.now();
    }
    
    
    //Getters
    public String getUsername(){
        return username;
    }
    public String getPin(){
        return pin;
    }
    public int getRole(){
        return role;
    }
}
