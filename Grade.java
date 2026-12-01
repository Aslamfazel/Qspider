class Grade
{
    public static void main(String[] args)
    {
        char grade='I';
        switch(grade)
        {
            case('A'):System.out.println("Excellent");
                     break;
            case('B'):System.out.println("Good");
                     break;
            case('C'):System.out.println("Average");
                     break;
             case('D'):System.out.println("Failed");
                     break;
            default:System.out.println("Invalid");
        }
    }
}