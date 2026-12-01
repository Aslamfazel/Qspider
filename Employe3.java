class Employe3 {
    int Eid;
    String Position;
    String Ename;
    double sal;
}

class EmpPro {
    public static void main(String[] args) {
        Employe3 e1 = new Employe3(), e2 = new Employe3();
        e1.Eid = 12209;
        e1.sal = 900.00;
        e1.Position = "Serial Killer ";
        e1.Ename = "Eggos";
        e2.Eid = 11123;
        e2.sal = 7800.11;
        e2.Position = "President ";
        e2.Ename = "JSON ";
        System.out.println("Product ID for Product1  = " + e1.Eid);
        System.out.println("Price for Product1  = " + e1.price);
        System.out.println("Product  Description is " + e1.Positon);
        System.out.println("Product Brand is " + e1.Ename);
        System.out.println("Product ID for Product2  = " + e2.Eid);
        System.out.println("Price for Product2  = " + e2.sal);
        System.out.println("Product  Description is " + e2.Position);
        System.out.println("Product Brand is " + e2.Ename);

    }
}