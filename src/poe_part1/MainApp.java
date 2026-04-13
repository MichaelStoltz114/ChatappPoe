/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

import java.util.Scanner;

//The class that runs the program 
public class MainApp {
   
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Login system = new Login();
        
        //Loops to keep the program running
        while (true) {
            //For displaying menu options
            System.out.println("\n=== MENU ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = input.nextInt();//Get user choice
            input.nextLine();//Fix newline issue
            
            switch (choice) {
                
                case 1:
                    //REGISTER
        
        System.out.println("=== REGISTER===");
        
        //Gets user details
        System.out.print("Username: ");
        String username = input.nextLine();
        
        System.out.print("Password: ");
        String password = input.nextLine();
        
        System.out.print("Phone (+27...): ");
        String phone = input.nextLine();
        
        System.out.print("Firstname: ");
        String firstname = input.nextLine();
        
        System.out.print ("Lastname: ");
        String lastname = input.nextLine();
        
        //Results
        System.out.println(system.registerUser(username, password, phone, firstname, lastname));
        
        break;
        
                case 2:
                    //LOGIN
        
        System.out.println("\n=== LOGIN ===");
        
        //Gets login details
        System.out.print("Username: ");
        String loginUser = input.nextLine();
        
        System.out.print("password: ");
        String loginPass = input.nextLine();
        
        
        
        boolean success = system.loginUserAuth(loginUser, loginPass);
        
        System.out.println(system.returnLoginStatus(success));
        
        break;
        
                case 3:
                    //EXIT
        System.out.println("Goodbye");
        input.close();// Close scanner
        return;//Ends the program
        
                default:
                    System.out.println("Invalid option.");
            
            }
        }
    }
}
    

