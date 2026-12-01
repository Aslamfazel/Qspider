/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_.thread_runnable_interface;

/**
 *
 * @author Jyothis
 */
class X implements Runnable
{
public void run()
{
    for(int i = 1;i<=20;i++)
{
    System.out.println("\t threadX : i = " + i);
}
System.out.println("End of ThreadX");
}
}

public class Ex_Thread_Runnable_Interface {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        X mythread = new X();
        Thread threadX = new Thread(mythread);
        threadX.start();
        
        for(int k = 1;k<=20;k++)
{
    System.out.println("\t From  Main Thread : k = " + k);
}
        System.out.println("End of K  values");
    }
    
}
