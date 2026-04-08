/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.accountcreaction;
import java.util.Scanner;
/**
 *
 * @author phophi
 */
public class AccountCreaction {

    public static void main(String []args){ 
        Scanner scanner=new Scanner(System.in);
        
        // Gathering User Input
        System.out.println("--- Account Registration ---");
        System.out.println("Enter Username:");
        String username = scanner.nextLine();
        
        System.out.println("Enter Password:");
        String Password = scanner.nextLine();
        
        System.out.println("Enter South Africa cell phone number:");
        String phone = scanner.nextLine();
        
        System.out.println("\n--- Validation Results---");
        
        //Validate Username
        if (checkUsername(username)){
            System.out.println("User successfully captured");
        }else{
            System.out.println("Username is not correctly formatted;please ensure that your username contains an underscore and is no more than five characters in length.");
        }
       
        }
    
}
// Validate Password
if (checkPasswordComplexity(password)){

System.out.println("Password succussfully captured");
}else{
System.out.println("Password is not correctiy formatted;please ensure that the password contains at least eight characters,a capital letter ,a number,and a special character");

scanner.close();

}

/**
* Checks if username contains an underscore and is <=5 characters.
* /
pulic static booleon checkUsername(


        
        
        
        
       