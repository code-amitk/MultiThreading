package multithreading.threads;

public class ThreadPoolClass implements Runnable{

    private String message;
    ThreadPoolClass(String message){
        this.message=message;
    }

    public void run(){
        System.out.println(Thread.currentThread().getName() + "(msg)"+ message);
        processingMsg();
        System.out.println(Thread.currentThread().getName()+" (End)");
    }

   void processingMsg(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ie){
           ie.printStackTrace();
        }
   }
}
