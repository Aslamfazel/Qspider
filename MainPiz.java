
class Pizza {
    int pid;
    String Name;
    double Price;
}

class MainPiz {
    public static void main(String[] args) {
        Pizza p1 = new Pizza(), p2 = new Pizza();
        p1.pid = 12209;
        p1.Price = 900.00;
        p1.Name = "Eggos";
        p2.pid = 11123;
        p2.Price = 7800.11;
        p2.Name = "JSON ";
        System.out.println("Pokemon ID for  Pokemon1  = " + p1.pid);
        System.out.println("Price for Pokemon1  = " + p1.Price);
        System.out.println("Pokemon Name is " + p1.Name);
        System.out.println("Pokemon ID for Pokemon2  = " + p2.pid);
        System.out.println("Price for Pokemon2  = " + p2.Price);
        System.out.println("Pokemon  Name is " + p2.Name);

    }
}