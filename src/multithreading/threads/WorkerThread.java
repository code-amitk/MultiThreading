package multithreading.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WorkerThread {

    public static void main(String[] args) {

        ThreadGroup tg = new ThreadGroup("Group-A");
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i<10;i++){
            ThreadPoolClass thread = new ThreadPoolClass(""+i);
            executorService.execute(thread);
        }

        executorService.shutdown();
        while(!executorService.isTerminated()){
        }

        System.out.println("Threads Running Stopped...");
    }

}
