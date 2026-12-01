class Demo7
{
    int x=10,y=20;
    void test()
    {
        System.out.println("test() called");
    }
}
class MainClass7
{
    public static void main(String[] args) 
    {
       System.out.println("Main Started");
       Demo7 d1 = new Demo7();
       System.out.println("x value in object is " +d1.x);
       System.out.println(" y value in object is " +d1.y);
       System.out.println("Modifying x & y");
       d1.x=30;
       d1.y=40;
       System.out.println("x value in object is " +d1.x);
       System.out.println(" y value in object is " +d1.y);
       System.out.println("Main closed");
    }
        
        
    
}