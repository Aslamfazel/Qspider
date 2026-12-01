class Cars {
    String type;
    String ID;
    String Owner;
    int wheels;
    String br;
}

class MainCars {
    public static void main(String[] args) {
        Cars v1 = new Cars(), v2 = new Cars();
        v1.type = "Heavy Vehicle";
        v2.type = "SUV";
        v1.ID = "XA 23H 7863";
        v2.ID = "DX  67N 9087";
        v1.Owner = "Ambani";
        v2.Owner = "Adani";
        v1.wheels = 6;
        v2.wheels = 4;
        v1.br = "Merc";
        v2.br = "BMW";
        System.out.println("------------------------------------------------Vehicle Details-----------------------");
        System.out.println("+--------------------------------------------------------------------------------------");
        System.out.println(
                "----Vehicle ID----------Vehicle Type--------------------Owner---------------Brand------------Wheels--");
        System.out.println("    " + v1.ID + "          " + v1.type + "              " + v1.Owner + "    " + v1.br
                + "        " + v1.wheels);
        System.out.println("    " + v2.ID + "          " + v2.type + "              " + v2.Owner + "    " + v2.br
                + "      " + v2.wheels);
        System.out.println(
                "+------------------------------------------------------------------------------------------------------");
    }
}