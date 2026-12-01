class email {
    String emailid;
    String eName;
    String password;
    long Phno;

    void display() {
        System.out.println("email ID: " + emailid + " Name: " + eName + " password :" + password + " Phone number : "+Phno);
    }
}

class Mainemail {
    public static void main(String[] args)
     {
        email e1 = new email(), e2 = new email();
        e1.emailid = "string@gmail.com";
        e2.emailid = "spider@gmail.com";
        e1.eName = "S Tring";
        e2.eName = "S pider";
        e1.password = "123447";
        e2.password = "ui4389";
        e1.Phno = 1234567890L;
        e2.Phno = 5621118990L;
        e1.display();
        e2.display();

    }
}