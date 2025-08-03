package multithreading.problems.oddeven;

import java.util.logging.Level;
import java.util.logging.Logger;

public class OddEven {

    static Logger logger = Logger.getLogger(OddEven.class.getName());
    int counter=1;
    static int number;
    public void printOdd(){

        synchronized (this){
            while (counter < number){

                while (counter % 2 ==0){

                    try {
                        wait();
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }

                }

               logger.log(Level.INFO, "Counter value: {0}", counter);
                counter +=1;
                notifyAll();
            }
        }
    }

    public void printEvenNumber(){

        synchronized (this){

            while (counter < number){

                while(counter%2==1){

                    try {
                        wait();
                    } catch (InterruptedException interruptedException){
                       Thread.currentThread().interrupt();
                        logger.log(Level.SEVERE, "Thread interrupted", interruptedException);
                    }
                }
                logger.log(Level.INFO, "Counter value: {0}", counter);
                counter+=1;
                notifyAll();
            }
        }
    }
}
