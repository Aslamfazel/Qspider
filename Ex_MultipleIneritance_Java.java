/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_multipleineritance_java;

/**
 *
 * @author Jyothis
 */
class student {
    int rollNumber;

    void getNumber(int n) {
        rollNumber = n;
    }

    void putNumber() {
        System.out.println("Roll Number  :  " + rollNumber);
    }
}

class Test extends student {
    float part1, part2;

    void getMarks(float m1, float m2) {
        part1 = m1;
        part2 = m2;
    }

    void putMarks() {
        System.out.println("Marks Obtained ");
        System.out.println("Part1 =   " + part1);
        System.out.println("Part2 =   " + part2);
    }
}

interface Sports {
    float sportWt = 6;

    void putWt();
}

class Results extends Test implements Sports {
    float total;

    public void putWt() {
        System.out.println("Sports Wt =   " + sportWt);
    }

    void display() {
        total = part1 + part2 + sportWt;
        putNumber();
        putMarks();
        putWt();
        System.out.println("Total Score  =   " + total);
    }
}

public class Ex_MultipleIneritance_Java {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Results student1 = new Results();
        student1.getNumber(1234);
        student1.getMarks(25.5f, 30.5f);
        student1.display();

    }

}
