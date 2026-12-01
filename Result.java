class Result
{
    public static void main(String[] args)
    {
        int mark=43;
        if(mark>=80 && mark<=100)
        {
            System.out.println("Passed with distinction");
        }
        else   if(mark>=60 && mark<=79)
        {
            System.out.println("Passed with First Class");
        }
        else   if(mark>=50 && mark<=59)
        {
            System.out.println("Second  Class");
        }
        else   if(mark>=35 && mark<=49)
        {
            System.out.println("Passed ");
        }
        else   if(mark>=0 && mark<=34)
        {
            System.out.println("failed");
        }
        else
        {
            System.out.println("Invalid");  
        }
    }
}