
package Bank;
public class Account {//here we can use  access modifiers like  default and public. but cannnever be private and protected..
String UserName;
int AccountNo;
String AccountType;
Double Balance;
private String Password;//can never be accessed  but can be accessed through getter and setter methods

   public Account(String u, int a, String t, Double b, String p) {
      this.UserName = u;
      this.AccountNo = a ;
      this.AccountType = t;
      this.Balance = b;
      this.Password = p;
   }

   public void ShowAccountInfo() {
      System.out.println("USER NAME:" + this.UserName);
      System.out.println("ACCOUNT NUMBER:" + this.AccountNo);
      System.out.println("ACCOUNT TYPE:" + this.AccountType);
      System.out.println("BALANCE IN ACCOUNT:" + this.Balance);
   }

   public String getPassword() {
      return this.Password;
   }

   public void setPassword(String newPassword) {//set password usually donot have a return type
      this.Password = newPassword;
   }

  public Boolean CheckPassword(String c){ //returns true or false and is of 1 byte
    return this.Password.equals(c);
}

   public  Double Deposit(Double amount){
    if(amount>0){
        this.Balance = this.Balance + amount;
    return this.Balance;
    }
    else{
        System.out.println("Invalid Deposit Amount");
        return this.Balance;
    }
}
public Double Withdraw(Double amount ){
    if(amount>0 && amount <= this.Balance){
        this.Balance = this.Balance - amount; 
        return this.Balance;
    }
    else{
        System.out.println("Invalid Withdraw Amount");
        return this.Balance;
    }
   }
}

