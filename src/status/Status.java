/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

import java.util.Scanner;

/**
 * MidTerm Exam - Modified using Enum
 * Author : Hala Issa Ayoub
 */

/** This class takes String input from user 
 * and calls method statusDetail to print the 
 * status of User-Rejected,Pending,Processing and Approved.
 * if the input is not given in String, 
 * program will accept and produce wrong results. 
 * change the code to use enums which avoids String input 
 * then print the status details. 
 * @author srinivsi 
 */


public class Status {
    
    enum UserStatus{
        REJECTED, PENDING, PROCESSING, APPROVED
        
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
    Scanner in =new Scanner(System.in);
    System.out.println("Enter the user status (REJECTED, PENDING, PROCESSING, APPROVED)");
    String code = in.next().toUpperCase();
    
    UserStatus status = UserStatus.valueOf(code);
    StatusUser t= new StatusUser ();
    t.statusDetail(status);
            
    }
    
}
