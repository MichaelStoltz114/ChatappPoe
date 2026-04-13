/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

//This class looks at all the login and registration logics
public class Login {
    
    private UserAuth user;// Stores the registerd user
    
    //VALIDATING usernmae
    public static boolean checkusername(String username){
        // validates wheather input has "_" and is 5 characters long
        return username.contains("_") && username.length() <= 5;
    }
    
    //This checks the password complexity
    public boolean checkPasswordComplexity(String password) {
        //This loops through each character in password
        boolean hasUpper = false, hasNumber = false, hasSpecialCharacter= false;
        
        
        for (char ch : password.toCharArray()){
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isDigit(ch)) hasNumber = true;
            else if (! Character.isLetterOrDigit(ch)) hasSpecialCharacter =true;
        }
        return password.length() >= 8 && hasUpper && hasNumber && hasSpecialCharacter;
    }
    
    // THis Method registers the user
    public boolean checkcellphone(String phone) {
        return phone.startsWith("+27") && phone.length()<= 13;
    }
    
    //Validates username
    public String registerUser(String username, String password, String cellphone, String firstname, String lastname) {
        if (!checkusername(username)) {
            return "Username is not correctly formated; please make sure that your username contains an underscore and is not longer than five characters in lenght.";
        }
        
        //Validates password
        if (!checkPasswordComplexity(password)){
            return "Password is not correctly formatted; please ensure that the password contains at eight characters, a capital letter, and a special character.";
        }
        //Validates phone number
        if (!checkcellphone(cellphone)){
            return "Cell number isn't correctly formatted or dot contain an international code; please correct the number and please try again.";
        }
        
        //To check if all validations have passed
        user = new UserAuth(username,password,cellphone, firstname, lastname);
        return "User registered succesfully.";
    }
    
    //Method to check all logic credentials
    public boolean loginUser(String username, String password, String cellphone) {
        //This is ensure the user exists and if credentials match
        return user != null &&
                username.equals(user.username) &&
                password.equals(user.password);
    }
    
    //Mwthod to return login message
    public String returnLoginStatus(boolean success) {
        if (success) {
            //If login is successful
            return "Welcome " + user.getFirstname() + user.getLastname() + " it's great to have you";
        }
        else{
            //If login fails
            return "Username or password incorrect, please try again.";
        }
    }

    boolean loginUserAuth(String loginUserAuth, String loginPass) {
        
        if (user != null &&
                loginUserAuth.equals(user.username) &&
                loginPass.equals(user.password)) {
       
        return true;
       }
        else{
            return false;
        }
    }
}

