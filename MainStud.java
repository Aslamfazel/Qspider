class Student {
    int sid;
    String Name;
    double mark;
}

class MainStud {
    public static void main(String[] args) {
        Student p1 = new Student(), p2 = new Student();
        p1.sid = 12209;
        p1.mark = 900.00;
        p1.Name = "Eggos";
        p2.sid = 11123;
        p2.mark = 7800.11;
        p2.Name = "JSON ";
        System.out.println("Student ID for  Student1  = " + p1.sid);
        System.out.println("Mark for Studentt1  = " + p1.mark);
        System.out.println("Student Name is " + p1.Name);
        System.out.println("Student ID for Student2  = " + p2.sid);
        System.out.println("Mark for Student2  = " + p2.mark);
        System.out.println("Student Name is " + p2.Name);

    }
}