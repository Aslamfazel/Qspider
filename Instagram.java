class ID {
    String nam, email, alias;
    long Phn;

    void view()
    {
        System.out.println("----------Instagram ID-------------");
        System.out.println("  Name            :      "+nam );
        System.out.println(" Email     :      "+email) ;
        System.out.println ("Instagram name:"+alias);
        System.out.println("Phone no : "+Phn); 
        System.out.println("-------------------------------------------");
     }
}

class Instagram {
    public static void main(String[] args) {
        ID i1 = new ID(), i2 = new ID();
        i1.nam = "Allen ";
        i2.nam = "Dallas";
        i1.email = "allen@gmail.com";
        i2.email = "dall2@gmail.com";
        i1.alias = "Smokey_Spider";
        i2.alias = "King_Dallas";
        i1.Phn = 1234567891L;
        i2.Phn = 9987654321L;
        i1.view();
        i2.view();
    }
}