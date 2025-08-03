package multithreading.problems.oddeven;

public class OddEvenMain {

    public static void main(String[] args) {

        OddEven.number =10;
        OddEven oddEven = new OddEven();
        Thread thread1 = new Thread(oddEven::printEvenNumber);

        Thread thread2 = new Thread(oddEven::printOdd);

        thread1.start();
        thread2.start();
    }

}
