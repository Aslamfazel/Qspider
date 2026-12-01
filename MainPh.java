class Phone {
    int pid;
    String Name;
    double Price;
}

class MainPh {
    public static void main(String[] args) {
        Phone p1 = new Phone(), p2 = new Phone();
        p1.pid = 12209;
        p1.Price = 9000.00;
        p1.Name = "Samsung";
        p2.pid = 11123;
        p2.Price = 7800.11;
        p2.Name = "Nokia ";
        System.out.println("Phone ID for  Phone1  = " + p1.pid);
        System.out.println("Price for Phone1  = " + p1.Price);
        System.out.println("Phone Name is " + p1.Name);
        System.out.println("Phone ID for Phone2  = " + p2.pid);
        System.out.println("Price for Phone2  = " + p2.Price);
        System.out.println("Phone Name is " + p2.Name);

    }
}