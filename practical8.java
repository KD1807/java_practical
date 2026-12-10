package krupa;

class MyTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Runnable Thread: " + i);
        }
    }
}
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread Class: " + i);
        }
    }
}
public class ThreadDemo {
    public static void main(String[] args)
            throws InterruptedException {

        MyTask task = new MyTask();
        Thread t1 = new Thread(task);

        MyThread t2 = new MyThread();

        t1.setPriority(5);
        t2.setPriority(8);
        System.out.println("T1 Priority: " + t1.getPriority());
        System.out.println("T2 Priority: " + t2.getPriority());

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        System.out.println("Main thread completed.");
    }
}
