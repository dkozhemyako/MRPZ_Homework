public class ThreeThreadsSleep {
    static class DigitPrinter implements Runnable {
        private final String digit;
        private final long delayMs;
        private final int times;

        DigitPrinter(String digit, long delayMs, int times) {
            this.digit = digit;
            this.delayMs = delayMs;
            this.times = times;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < times; i++) {
                    System.out.print(digit);
                    Thread.sleep(delayMs);
                }
            } catch (InterruptedException e) {
                
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int times = 10;

        Thread t1 = new Thread(new DigitPrinter("1", 1000, times));
        Thread t2 = new Thread(new DigitPrinter("2", 2000, times));
        Thread t3 = new Thread(new DigitPrinter("3", 3000, times));

        t1.start();
        t2.start();
        t3.start();


        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nDone.");
    }
}