
class Planes {
    int pid;
    String Name;
    double Price;
}

class MainPlane {
    public static void main(String[] args) {
        Planes p1 = new Planes(), p2 = new Planes();
        p1.pid = 12209;
        p1.Price = 900000.00;
        p1.Name = "MiRack";
        p2.pid = 11123;
        p2.Price = 7800.11;
        p2.Name = "JSON ";
        System.out.println("Plane ID for  Plane 1  = " + p1.pid);
        System.out.println("Price for Plane1  = " + p1.Price);
        System.out.println("Plane Name is " + p1.Name);
        System.out.println("Plane ID for Plane2  = " + p2.pid);
        System.out.println("Price for Plane2  = " + p2.Price);
        System.out.println("Plane  Name is " + p2.Name);

    }
}