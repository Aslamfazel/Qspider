/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package example_consttructor;

/**
 *
 * @author Jyothis
 */
class Perimeter
{
int length, breadth;
//default constructor
Perimeter()
{
 length = 0;
 breadth = 0 ;
}
//Parameterized constructor
 Perimeter(int x, int y)
{
    length = x;
    breadth = y;

}
Perimeter(Perimeter P)
{
length = P.length;
breadth = P.breadth;
}

int CalculatePerimeter()
{
  return(2*(length + breadth));  
}
        
}

public class Example_Consttructor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Perimeter p1;
              p1  = new Perimeter();
             
      Perimeter p2 = new Perimeter(10,5);
      Perimeter p3 = new Perimeter(p2);
        System.out.println("Perimeter of first rectangle is  " + p1.CalculatePerimeter());
        System.out.println("Perimeter of second rectangle is  " + p2.CalculatePerimeter());
        System.out.println("Perimeter of third rectangle is  " + p3.CalculatePerimeter());
    }
    
}
