/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package poe_part1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Intel Ultra
 */
public class LoginTest {
    
    public LoginTest() {
    }
    
   

    /**
     * Test of checkusername method, of class Login.
     */
    @Test
    public void testCheckusername() {
        System.out.println("checkusername");
        String username = "iulii";
        boolean expResult = false;
        boolean result = Login.checkusername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of checkcellphone method, of class Login.
     */
    @Test
    public void testCheckcellphone() {
        System.out.println("checkcellphone");
        String phone = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkcellphone(phone);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "";
        String password = "";
        String cellphone = "";
        Login instance = new Login();
        String expResult = "";
        String result = instance.registerUser(username, password, cellphone);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "";
        String password = "";
        String cellphone = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUser(username, password, cellphone);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean success = false;
        Login instance = new Login();
        String expResult = "";
        String result = instance.returnLoginStatus(success);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUserAuth method, of class Login.
     */
    @Test
    public void testLoginUserAuth() {
        System.out.println("loginUserAuth");
        String loginUserAuth = "";
        String loginPass = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUserAuth(loginUserAuth, loginPass);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
