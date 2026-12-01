class GPS {
    double xaxis;
    double yaxis;
    double zaxis;

    void display() {
        System.out.println("(" + xaxis + "," + yaxis + ","+zaxis+ " )");
    }

    void update(double x, double y, double z) {
        xaxis = x;
        yaxis = y;
        zaxis = z;
    }
}

class MainGPS {
    public static void main(String[] args) {
        System.out.println("Main Started");
        GPS g1 = new GPS(), g2 = new GPS();
        g1.xaxis = 1.2;
        g2.yaxis = 9.8;
        g1.zaxis = 2.91;
        g2.zaxis = 8.9;
        g1.yaxis = 2.3;
        g2.xaxis = 6.8;
        g1.display();
        g2.display();
        System.out.println("Updating");
        g2.update(8.88, 9.3, 6.33);
        g2.display();
        System.out.println("Main Exit");
    }

}