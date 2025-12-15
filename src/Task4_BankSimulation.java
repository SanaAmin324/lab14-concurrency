import java.util.concurrent.atomic.AtomicInteger;
import java.util.Random;

public class Task4_BankSimulation {

    static class BankAccount {
        private AtomicInteger balance = new AtomicInteger(1000);

        public void deposit(int amount) {
            balance.addAndGet(amount);
        }

        public void withdraw(int amount) {
            balance.addAndGet(-amount);
        }

        public int getBalance() {
            return balance.get();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();
        Random random = new Random();

        Runnable client = () -> {
            for (int i = 0; i < 5; i++) {
                int amount = random.nextInt(200);
                if (random.nextBoolean()) {
                    account.deposit(amount);
                    System.out.println("Deposited: " + amount);
                } else {
                    account.withdraw(amount);
                    System.out.println("Withdrew: " + amount);
                }
            }
        };

        Thread c1 = new Thread(client);
        Thread c2 = new Thread(client);
        Thread c3 = new Thread(client);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
