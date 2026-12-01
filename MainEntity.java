class SIM {
    String brand;
    String plan;
    double price;
 SIM(String brand, String plan, double price)
   {
        this.brand = brand;
        this.plan = plan;
        this.price = price;
    }
    void Simview()
    {
     System.out.println("Brand :"+brand+" Plan: "+plan+"  Price : "+price);
    }

}

class TV {
    String tvbrand;
    String tVtype;
    double tvprice;
 TV(String tvbrand, String tVtype, double tvprice) 
    {
        this.tvbrand = tvbrand;
        this.tVtype = tVtype;
        this.tvprice = tvprice;
    }
    

}

class Shop {
    String shopName;
    String location;
    String shopid;
 Shop(String shopName, String location, String shopid)
  {
        this.shopName = shopName;
        this.location = location;
        this.shopid = shopid;
    }
}

class MainEntity {
    public static void main(String[] args) {
        SIM s1=new SIM("jio","666",899);
        TV  t1=new TV("Sony,","OLED",4555);
        Shop Sh1=new Shop("local", "trr","67777");
        s1.Simview();
    }
}