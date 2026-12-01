class Demo5 {
    int x = 10, y = 20;

    void test() {
        System.out.println("test() called");
    }
}

class MainClass5 {
    public static void main(String[] args) {
        System.out.println("Main Started");
        Demo5 d1 = new Demo5();
        System.out.println("x value in object is " + d1.x);
        System.out.println(" y value in object is " + d1.y);
        d1.test();
        Demo5 d2;
        d2 = new Demo5();
        System.out.println("x value in object is " + d2.x);
        System.out.println(" y value in object is " + d2.y);
        d2.test();
        System.out.println("Main closed");
    }

}