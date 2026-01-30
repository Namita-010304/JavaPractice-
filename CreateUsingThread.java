package class_practice;

public class CreateUsingThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running...");
        System.out.println("Thread Name : " + getName()); 
        System.out.println("Thread ID   : " + getId());        
        System.out.println("Priority    : " + getPriority());

        try {
            System.out.println("Thread going to sleep...");
            Thread.sleep(1000);   // sleep for 1 second
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Thread resumed after sleep");
    }

    public static void main(String[] args) {

        System.out.println("Main thread started");
        System.out.println("Main Thread Name: " + Thread.currentThread().getName());

        CreateUsingThread t = new CreateUsingThread();

        // setName()
        t.setName("MyThread");

        // setPriority()
        t.setPriority(Thread.MAX_PRIORITY);

        // start()
        t.start();

        // isAlive()
        System.out.println("Is thread alive? " + t.isAlive());

        try {
            // join()
            t.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Is thread alive after join? " + t.isAlive());
        System.out.println("Main thread ended");
    }
}
