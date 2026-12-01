class Customer {
    int cusid;
    long cust_Phn;
    String CName;
    String gmail;
}

class MainCustomer {
    public static void main(String[] args) {
        Customer c1 = new Customer(), c2 = new Customer();
        c1.cusid = 1332;
        c2.cusid = 1223;
        c1.cust_Phn = 1234567890L;
        c2.cust_Phn = 1987654321L;
        c1.CName = "Ramesh";
        c2.CName = "Suresh";
        c1.gmail = "ramu12@gmail.com";
        c2.gmail = "Sumo123@gmail.com";
        System.out.println("=============Customer Details====================");
        System.out.println("Customer ID :" + c1.cusid + " Name : " + c1.CName + " gmai: " + c1.gmail + " Phone No: "
                + c1.cust_Phn + "  ");
        System.out.println("Customer ID :" + c2.cusid + " Name : " + c2.CName + " gmai: " + c2.gmail + " Phone No: "
                + c2.cust_Phn + "  ");
    }
}