class Accnt {
    int Accno;
    String Name;
    String br;
    double bal;
}

class MainAcc
{
    public static void main(String[] args)
    {
        Accnt a1=new Accnt(),a2=new Accnt();
        a1.Accno=123;
        a2.Accno=321;
        a1.Name="Stewie";
        a2.Name="Polybius";
        a1.br="USA";
        a2.br="Alapux";
        a1.bal= 99999999.00;
        a2.bal=888877776677.99;
        System.out.println("GDGRRH%HJEJJ"+a1.Accno);
        System.out.println(a1.Name);
        System.out.println(a1.br);
        System.out.println(a1.bal);
        System.out.println("GDGRRH%HJEJJ"+a2.Accno);
        System.out.println(a2.Name);
        System.out.println(a2.br);
        System.out.println(a2.bal);

    }
        
}
