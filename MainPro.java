class Prodt {
    int pid;
    String brand;
    String desc;
    double price;
}

class MainPro {
    public static void main(String[] args) {
        Prodt p1 = new Prodt(), p2 = new Prodt();
        p1.pid = 12209;
        p1.price = 900.00;
        p1.desc = "Healthy Tasty ";
        p1.brand = "Eggos";
        p2.pid = 11123;
        p2.price = 7800.11;
        p2.desc = "You MYRE , A&D ";
        p2.brand = "JSON ";
        System.out.println("Product ID for Product1  = " +p1.pid);
        System.out.println("Price for Product1  = "+p1.price);
        System.out.println("Product  Description is " +p1.desc);
        System.out.println("Product Brand is " +p1.brand);
        System.out.println("Product ID for Product2  = " +p2.pid);
        System.out.println("Price for Product2  = "+p2.price);
        System.out.println("Product  Description is " +p2.desc);
        System.out.println("Product Brand is " +p2.brand);

    }
}