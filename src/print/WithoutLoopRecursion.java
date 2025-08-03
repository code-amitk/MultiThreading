package print;

public class WithoutLoopRecursion {
    public static void main(String[] args) {

      printNumbers(1,100);

    }

    static void printNumbers(int start, int max){

        if (start > max) {
            return;
        }
        System.out.println(start);

        printNumbers(start + 1,max);
    }
}
