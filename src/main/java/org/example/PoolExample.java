package org.example;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class PoolExample {

    public static void main(String[] args) throws InterruptedException {

        // Создаем пул из 3 потоков с очередью на 3 задачи
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                3, 3, 1, TimeUnit.SECONDS, new LinkedBlockingQueue<>(3));

        // Количество выполненных задач
        AtomicInteger count = new AtomicInteger(0);

        // Количество выполняемых задач
        AtomicInteger inProgress = new AtomicInteger(0);

        // Отправляем задачи на выполнение
        for (int i = 0; i < 30; i++) {
            final int number = i;
            Thread.sleep(10);

            // Ожидаем появления свободного места в очереди
            while (executor.getQueue().remainingCapacity() == 0) {
                Thread.sleep(10);
            }

            System.out.println("creating #" + number);

            executor.submit(() -> {
                int working = inProgress.incrementAndGet();

                System.out.println("start #" + number
                        + ", in progress: " + working);

                try {
                    // Выполнение ресурсоемкой задачи
                    Thread.sleep(Math.round(1000 + Math.random() * 2000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                working = inProgress.decrementAndGet();

                System.out.println("end #" + number
                        + ", in progress: " + working
                        + ", done tasks: " + count.incrementAndGet());

                return null;
            });
        }

        // Прекращаем прием новых задач
        executor.shutdown();

        // Ожидаем завершения всех задач
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        System.out.println("Total completed tasks: " + count.get());
    }
}