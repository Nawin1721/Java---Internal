class MyDaemon extends Thread {
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("Daemon Thread Running");
        } else {
            System.out.println("User Thread Running");
        }
    }
}

public class DaemonEx {
    public static void main(String[] args) {
        MyDaemon t1 = new MyDaemon();
        MyDaemon t2 = new MyDaemon();

        t1.setDaemon(true); // set as daemon thread

        t1.start();
        t2.start();
    }
}