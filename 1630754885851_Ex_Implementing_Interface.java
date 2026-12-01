/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_implementing_interface;

/**
 *
 * @author Jyothis
 */
interface Area
{
 final static float pi = 3.14f;
 float compute(float x, float y);
}
class Rectangle implements Area
{
    public float compute(float x, float y)
    {
        return(x*y);
    }
}

class Circle implements Area
{

 public float compute(float x, float y)
    {
        return(pi*x*x);
    }
}
public class Ex_Implementing_Interface {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        Circle cir = new Circle();
        System.out.println("Area of rectangle = " + rect.compute(10,20));
         Area ar;
         ar = cir;
         System.out.println("Area of Circle = " + ar.compute(10,20));
    }
    
}
