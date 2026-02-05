class MyThread extends Thread {

    private String threadName;

    MyThread(String name) {
        threadName = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " is running - Count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted");
            }
        }
    }
}

public class PackageThreadDemo {

    public static void main(String[] args) {

        MyThread t1 = new MyThread("Thread-One");
        MyThread t2 = new MyThread("Thread-Two");

        t1.start();
        t2.start();
    }
}
