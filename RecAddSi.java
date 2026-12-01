class RecAddSi
{
 public static void Add()
 {
    int a=90,b=89;
    int c=a+b;
    System.out.println(c+" is the Add");
    SI();
 }
 public static void SI()
 {
    double i,p=13300,n=8,r=3.7;
    i=(p*n*r)/100;
    System.out.println(i+"is the interest");
    Add();
 }
 public static void main(String[] args)
 {
    System.out.println("Chain");
    SI();
    Add();
    System.out.println("closed Chain");
 }
}