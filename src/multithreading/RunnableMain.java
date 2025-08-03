package multithreading;

import multithreading.threads.RunnableThread1;
import multithreading.threads.RunnableThread2;

public class RunnableMain {

    public static void main(String[] args) {
        Runnable runnableThread1 = new RunnableThread1();
       // runnableThread1.run();
        Runnable runnableThread2 = new RunnableThread2();
       // runnableThread2.run();

        Thread th1 = new Thread(runnableThread1);
        th1.start();
        Thread th2 = new Thread(runnableThread2);
        th2.start();

    }


}
