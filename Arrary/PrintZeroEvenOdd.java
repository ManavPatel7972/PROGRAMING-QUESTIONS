import java.util.function.IntConsumer;

public class PrintZeroEvenOdd {

    public static void main(String[] args) {

    }

}

class ZeroEvenOdd {

    private int n;
    private int curr = 1;
    private boolean isZeroTurn = true;

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    public synchronized void zero(IntConsumer printNumber) throws InterruptedException {

        for (int i = 1; i <= n; i++) {

            while (!isZeroTurn) {
                wait();
            }

            printNumber.accept(0);

            isZeroTurn = false;

            notifyAll();
        }
    }

    public synchronized void even(IntConsumer printNumber) throws InterruptedException {

        for (int i = 2; i <= n; i += 2) {

            if (isZeroTurn || curr % 2 != 0) {
                wait();
            }

            printNumber.accept(i);
            curr++;
            isZeroTurn = true;
            notifyAll();
        }
    }

    public synchronized void odd(IntConsumer printNumber) throws InterruptedException {

        for (int i = 1; i <= n; i += 2) {

            if (isZeroTurn || curr % 2 == 0) {
                wait();
            }

            printNumber.accept(i);
            curr++;
            isZeroTurn = true;

            notifyAll();

        }
    }
}
