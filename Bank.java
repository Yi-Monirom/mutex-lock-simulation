package class_activity;

public class Bank implements Runnable {

    private static int balance = 0;

    public synchronized void deposit() {
        balance += 100;
    }

    public synchronized void withdraw() {
        balance -= 100;
    }

    public synchronized int getValue() {
        return balance;
    }

    @Override
    public void run() {
        synchronized (Bank.class) {
            deposit();
            System.out.println(
                "Value for Thread after deposit "
                + Thread.currentThread().getName()
                + " " + getValue()
            );

            withdraw();
            System.out.println(
                "Value for Thread after withdraw "
                + Thread.currentThread().getName()
                + " " + getValue()
            );
        }
    }
}
