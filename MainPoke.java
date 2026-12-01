class Pokemon {
    int pid;
    String Name;
    double Price;
}

class MainPoke {
    public static void main(String[] args) {
        Pokemon p1 = new Pokemon(), p2 = new Pokemon();
        p1.pid = 1212;
        p1.Price = 9000.00;
        p1.Name = "Pikachu";
        p2.pid = 1111;
        p2.Price = 7800.11;
        p2.Name = "Charizard";
        System.out.println("Pokemon ID for  Pokemon1  = " + p1.pid);
        System.out.println("Price for Pokemon1  = " + p1.Price);
        System.out.println("Pokemon Name is " + p1.Name);
        System.out.println("Pokemon ID for Pokemon2  = " + p2.pid);
        System.out.println("Price for Pokemon2  = " + p2.Price);
        System.out.println("Pokemon  Name is " + p2.Name);

    }
}