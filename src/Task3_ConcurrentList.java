import java.util.concurrent.CopyOnWriteArrayList;

public class Task3_ConcurrentList {

    public static void main(String[] args) throws InterruptedException {

        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        Runnable writer = () -> {
            for (int i = 1; i <= 5; i++) {
                list.add(i);
                System.out.println("Added: " + i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Runnable reader = () -> {
            for (Integer val : list) {
                System.out.println("Read: " + val);
            }
        };

        Thread t1 = new Thread(writer);
        Thread t2 = new Thread(writer);
        Thread t3 = new Thread(reader);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        t3.start();
    }
}
