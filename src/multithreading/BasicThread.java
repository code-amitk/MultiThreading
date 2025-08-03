package multithreading;

import multithreading.threads.Thread1;
import multithreading.threads.Thread2;

public class BasicThread {

    public static void main(String[] args) {

        Thread thread1 = new Thread1();
        Thread thread2 = new Thread2();

        thread1.start();
        thread2.start();
    }

}