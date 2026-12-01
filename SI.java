class SI
{
    public static double SI(double  p,double n ,double r)
    {
        double  c=p*n*r;
        return c;
    }
    public static void main(String[] args)
    {    
        double  x;
        x=SI(90,70,8.009);
        System.out.println(x);
    }
}