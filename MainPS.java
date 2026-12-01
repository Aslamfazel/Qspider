
class PlayStation {
    int pid;
    String Name;
    double Price;
}

class MainPS {
    public static void main(String[] args) {
        PlayStation p1 = new PlayStation(), p2 = new PlayStation();
        p1.pid = 127;
        p1.Price = 9070.00;
        p1.Name = "Xbox";
        p2.pid = 111;
        p2.Price = 7800.11;
        p2.Name = "Nintendo ";
        System.out.println("PlayStation ID for  PS1  = " + p1.pid);
        System.out.println("Price for PS1  = " + p1.Price);
        System.out.println("PlayStatiion Name is " + p1.Name);
        System.out.println("PLayStationID for PlayStaion2  = " + p2.pid);
        System.out.println("Price for PS2  = " + p2.Price);
        System.out.println("PLaystation  Name is " + p2.Name);

    }
}