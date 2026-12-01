/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_nesting_method;

/**
 *
 * @author Jyothis
 */

class Nesting
{
    int m , n;
    Nesting(int x, int y)
    {
        m = x;
        n = y;
    }
    int largest()
    {
        if (m >= n)
            return (m);
        else
            return (n);
    }
    void display()
    {
        int large = largest();
        System.out.println("Largest value =  " + large);
    
    }
}
public class Ex_Nesting_Method {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Nesting nest = new Nesting(5, 10);
        nest.display();
    }
    
}
