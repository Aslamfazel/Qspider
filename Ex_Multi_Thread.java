/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_multi_thread;

/**
 *
 * @author Jyothis
 */
class A extends Thread
{
public void run()
{
for(int i = 1;i<=20;i++)
{
    System.out.println("\t From Thread A : i = " + i);
}
System.out.println("Exit from A");
}
}
class B extends Thread
{
public void run()
{
for(int j = 1;j<=20;j++)
{
    System.out.println("\t From Thread B : j = " + j);
}
System.out.println("Exit from B");
}
}
class C extends Thread
{
public void run()
{
for(int k = 1;k<=20;k++)
{
    System.out.println("\t From Thread C : k = " + k);
}
System.out.println("Exit from C");
}
}
public class Ex_Multi_Thread {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        A ThreadA = new A();
        ThreadA.start();
        
        //new B().start();
        new C().start();
        //new A().start();
        
       // new C().run();
        //new A().run();
    }
    
}
