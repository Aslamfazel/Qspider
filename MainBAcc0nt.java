class BAcc0nt {
    int accno;
    String name;
    double bal;

    BAcc0nt() {
        System.out.println("Nothing to Display");
    }

    BAcc0nt(int accno, String name, double bal) {
       this.accno = accno;
        this.name = name;
        this.bal = bal;
    }
    void details()
    {
        System.out.println("Account No : "+accno);
        System.out.println("Name :    "+name);
        System.out.println("Balance  :  "+bal);
    }

}
class MainBAcc0nt
{
    public static void main(String[] args) 
    {
        BAcc0nt B1=new BAcc0nt(),B2=new BAcc0nt(123,"DESS",1333244.);
        B1.details();
        B2.details();
        
    }

}