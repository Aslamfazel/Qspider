
class Player {
    int pid;
    String Name;
    double height;
}

class MainPlay {
    public static void main(String[] args) {
        Player p1 = new Player(), p2 = new Player();
        p1.pid = 12;
        p1.height = 9.4;
        p1.Name = "Ronaldo";
        p2.pid = 11;
        p2.height = 7.8;
        p2.Name = "Messi ";
        System.out.println("Player ID for  Player1  = " + p1.pid);
        System.out.println("Height for Player1  = " + p1.height);
        System.out.println("Player Name is " + p1.Name);
        System.out.println("Player ID for Player2  = " + p2.pid);
        System.out.println("Heightfor Player2  = " + p2.height);
        System.out.println("Player Name is " + p2.Name);

    }
}