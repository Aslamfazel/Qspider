class Graph {
    double xaxis;
    double yaxis;

    void display() {
        System.out.println("(" + xaxis + "," + yaxis + ")");
    }

    void update(double x, double y) {
        xaxis = x;
        yaxis = y;
    }
}

class Cartesian {
    public  static void main(String[] args) 
    {
        System.out.println("Main Started");
        Graph g1=new Graph(),g2=new Graph();
        g1.xaxis=1.2;
        g2.yaxis=9.8;
        g1.yaxis=2.3;
        g2.xaxis=6.8;
        g1.display();
        g2.display();
        System.out.println("Updating");
        g2.update(8.88,9.3);
        g2.display();
        System.out.println("Main Exit");
    }

}