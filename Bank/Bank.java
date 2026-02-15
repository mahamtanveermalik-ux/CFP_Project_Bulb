package Bank;

public class Bank {
    String Name;
    String BranchNo;
    String Location;
    int IDE;

     public Bank(String n, String b, String l, int i) { // Parameterized constructor
        this.Name = n;
        this.BranchNo = b;
        this.Location = l;
        this.IDE = i;
    }
   // ("MCB","123","Karachi", 4567)

    public void ShowInfo() {
        System.out.println("BANK NAME:" + this.Name);
        System.out.println("BRANCH NAME :" + this.BranchNo);
        System.out.println("LOCATION OF BANK:" + this.Location);
        System.out.println("INTELLIGENCE ACCESS NUMBER:" + this.IDE);
    }
}
