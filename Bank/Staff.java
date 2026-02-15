 package Bank;

public class Staff {
    String StaffName;
    String StaffId;
    String StaffPosition;
String  StaffQualification;
   public Staff(String n,String Id, String s, String  q){
        this.StaffName = n;
        this.StaffId = Id;
        this.StaffPosition = s;
        this.StaffQualification = q;
    }
    //("Ali", "S123", "Cashier", "Masters")
    public void ShowStaffInfo(){
        System.out.println("STAFF NAME:"+(this.StaffName));
        System.out.println("STAFF ID:"+(this.StaffId));
        System.out.println("STAFF POSITION:"+(this.StaffPosition));
        System.out.println("STAFF QUALIFICATION:"+(this.StaffQualification));
    }
    
}  