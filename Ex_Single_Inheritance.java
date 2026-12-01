/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex_single_inheritance;

/**
 *
 * @author Jyothis
 */
class Room {
    float length, breadth;

    Room(float a, float b) {

        length = a;
        breadth = b;
    }

    float area() {
        return (length * breadth);
    }
}

class BedRoom extends Room {
    float height;

    BedRoom(float a, float b, float c) {
        super(a, b);
        height = c;
    }

    float volume() {
        return (length * breadth * height);
    }

}

public class Ex_Single_Inheritance {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BedRoom room1 = new BedRoom(14, 12, 10);
        float area = room1.area();
        float volume = room1.volume();
        System.out.println("room1 Area =    " + area);
        System.out.println("room1 Volume =  " + volume);
    }

}
