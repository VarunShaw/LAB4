abstract class student {
    int rollno;
    long regno;

    void getinput(int r, long reg) {
        rollno = r;
        regno = reg;
    }

    abstract void course();
}

class kiitian extends student {
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }
}

public class CODES1 {
    public static void main(String[] args) {

        kiitian obj = new kiitian();

        obj.getinput(2205180, 1234567890L);

        System.out.println("Rollno - " + obj.rollno);
        System.out.println("Registration no - " + obj.regno);

        obj.course();
    }
}