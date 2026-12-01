class Acc0nt {
    int Accno;
    String Name;
    String br;
    double bal;

    void display()
    {
        System.out.println("---------Details----------------------");
        System.out.println("Account Number      :   " +Accno);
        System.out.println("Account  Name     :       " +Name);
        System.out.println("Account  Branch           : "+br);
        System.out.println("Account  Balance   :    "+bal);
        System.out.println("-----------------------------------------");
    }

    void withdraw(double cash) {
        System.out.println("Withdrawing    " + cash);
        if (cash <= bal) {
            bal = bal - cash;
            System.out.println("Your balance is " + bal);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void Deposit(double dep) {
        System.out.println("Depositing........");
        bal = bal + dep;
        System.out.println("Deposited  " + dep);

    }

}

class MainBank {
    public static void main(String[] args) {
        Acc0nt a1 = new Acc0nt(), a2 = new Acc0nt();
        a1.Accno = 123;
        a2.Accno = 321;
        a1.Name = "Stewie";
        a2.Name = "Polybius";
        a1.br = "USA";
        a2.br = "Alapux";
        a1.bal = 99999999.00;
        a2.bal = 888877776677.99;
        a1.display();
        a2.display();
        a1.withdraw(45555);
        a2.withdraw(65536);
    }

}