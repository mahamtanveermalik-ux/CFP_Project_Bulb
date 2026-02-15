import java.util.*;
import Bank.Bank;
import Bank.Account;
import Bank.Staff;


public class Main {
     public static void main(String[] args) {
        System.out.println("Welcome to the Bank Management System");
        System.out.println("Main Menu:");
        System.out.println();
        System.out.println("Enter your Choice:" );
        Scanner sc = new Scanner(System.in);
        int Choice = sc.nextInt(); //nextInt() for taking input of integers
        sc.nextLine(); // Consume the newline character
        switch(Choice){
            case 1:
          
            System.out.println("--------1.Bank Credentials-----------------");
        Bank b = new Bank("MCB","123","Karachi", 4567);
        b.ShowInfo();
            break;
            case 2:
System.out.println("---------2.Account Credentials----------------");
Account a = new Account("Maham",34457, "Current", 5000.00, "Maham123");
        a.ShowAccountInfo();
        a.setPassword("NewPass123");
       // System.out.println(a.getPassword());//getters indirectly access the value of password and is called in main make it readable..

        System.out.println("Checking Password:");
        System.out.println("Enter Password to Verify:");
        String inputPassword = sc.nextLine();//nextLine() for taking input of string

        if(a.CheckPassword(inputPassword)) {
    System.out.println("Password Verified");
    System.out.println("Welcome to your Desired Account:");
      double newBalance = a.Deposit(500000.00);//Double is the type and newBalance is the object
System.out.println("Balance after deposit: " + (newBalance));
Double  UpdatedBalance = a.Withdraw(200.000);
        System.out.println("Balance after withdrawal: " + (UpdatedBalance));
} 
else {
    System.out.println("Wrong Password");
}
            break;
            case 3:
         System.out.println("----------3.Staff Credentials---------------");
        Staff s = new Staff("Ali", "S123", "Cashier", "Masters");
        s.ShowStaffInfo();

            break;
            default:
            System.out.println("Invalid Choice");
        }
        sc.close();
}
}
