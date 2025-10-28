class Demo extends Thread {
    public void run() {
        while (true) {
            System.out.println("Welcome");
        }
    }
}

public class Main extends Thread {
    public void run() {
        while (true) {
            System.out.println("Good Morning");
        }
    }

    public static void main(String[] args) {
        Demo t1 = new Demo();
        Main m1 = new Main();
        t1.start();
        m1.start();
    }
}
