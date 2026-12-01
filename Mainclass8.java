
class Demo8 {
    int x = 10, y = 20;

    void test() {
        System.out.println("test() called");
    }
}

class MainClass8 {
    public static void main(String[] args) {
        System.out.println("Main Started");
        Demo8 d1 = new Demo8(), d2;
        d2 = d1;
        System.out.println("x value in object is " + d1.x);
        System.out.println(" y value in object is " + d1.y);
        System.out.println("Modifying x & y");
        d1.x = 30;
        d1.y = 40;
        System.out.println("x value in object is " + d2.x);
        System.out.println(" y value in object is " + d2.y);
        System.out.println("Main closed");
    }

}