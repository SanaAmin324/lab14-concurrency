public class Task1_Multithreading {

    public static void main(String[] args) {

        // Thread using Runnable (numbers)
        Runnable numberTask = () -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        // Thread using Runnable (squares)
        Runnable squareTask = () -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square: " + (i * i));
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(numberTask);
        Thread t2 = new Thread(squareTask);

        t1.start();
        t2.start();
    }
}
