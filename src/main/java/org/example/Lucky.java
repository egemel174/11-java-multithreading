package org.example;

public class Lucky {

    static class LuckyThread extends Thread {

        private final int start;
        private final int end;

        private int count = 0;
        private final StringBuilder result = new StringBuilder();

        public LuckyThread(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public void run() {

            for (int x = start; x <= end; x++) {

                int sum1 = (x % 10)
                        + (x / 10) % 10
                        + (x / 100) % 10;

                int sum2 = (x / 1000) % 10
                        + (x / 10000) % 10
                        + (x / 100000) % 10;

                if (sum1 == sum2) {
                    result.append(x).append("\n");
                    count++;
                }
            }
        }

        public int getCount() {
            return count;
        }

        public String getResult() {
            return result.toString();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        LuckyThread t1 = new LuckyThread(1, 333333);
        LuckyThread t2 = new LuckyThread(333334, 666666);
        LuckyThread t3 = new LuckyThread(666667, 999999);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.print(t1.getResult());
        System.out.print(t2.getResult());
        System.out.print(t3.getResult());

        int total = t1.getCount()
                + t2.getCount()
                + t3.getCount();

        System.out.println("Total: " + total);
    }
}