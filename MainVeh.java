class Vehicles {
    String type;
    String ID;
    String Owner;
}

class MainVeh {
    public static void main(String[] args) {
        Vehicles v1 = new Vehicles(), v2 = new Vehicles();
        v1.type = "Heavy Vehicle";
        v2.type = "SUV";
        v1.ID = "XA 23H 7863";
        v2.ID = "DX  67N 9087";
        v1.Owner = "Ambani";
        v2.Owner = "Adani";
        System.out.println("----------------------------------Vehicle Details--------------------");
        System.out.println("+--------------------------------------------------------------------");
        System.out.println("----Vehicle ID----------Vehicle Type--------------------Owner---------");
        System.out.println("    " + v1.ID + "          " + v1.type + "              " + v1.Owner);
        System.out.println("    " + v2.ID + "          " + v2.type + "              " + v2.Owner);
        System.out.println("+--------------------------------------------------------------------");
    }
}