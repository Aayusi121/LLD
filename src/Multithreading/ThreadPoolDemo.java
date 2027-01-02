
package Multithreading;

import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

public class ThreadPoolDemo {

    // Queue stores all tasks waiting to be executed.
    private final Queue<Runnable> taskQueue;

    // List stores all worker threads in our thread pool.
    private final List<Worker> workers;

    // Indicates whether the thread pool is shutting down.
    private boolean isShutdown = false;


    // Constructor: creates a thread pool with the given number of workers.
    public ThreadPoolDemo(int poolSize) {

        // Creating a queue to hold submitted tasks.
        taskQueue = new LinkedList<>();

        // Creating a list to maintain worker threads.
        workers = new ArrayList<>();

        // Creating and starting multiple worker threads.
        for (int i = 0; i < poolSize; i++) {

            // Creating a worker with a unique name.
            Worker worker = new Worker("Worker-" + i);

            // Adding worker to our worker list.
            workers.add(worker);

            // Starting the worker thread.
            worker.start();
        }
    }


    // Submit method: adds a new task to the task queue.
    public synchronized void submit(Runnable task) {

        // Do not accept tasks if the pool is shut down.
        if (isShutdown) {
            throw new IllegalStateException("ThreadPool is shutdown");
        }

        // Add the task to the queue.
        taskQueue.offer(task);

        // Notify waiting workers that a task is available.
        notifyAll();
    }


    // Worker calls this method to fetch the next available task.
    private synchronized Runnable getTask() {

        // Wait while the queue is empty and pool is not shutdown.
        while (taskQueue.isEmpty() && !isShutdown) {

            try {
                // Worker waits until a task arrives or shutdown happens.
                wait();

            } catch (InterruptedException e) {

                // Restore interrupted status and stop this worker.
                Thread.currentThread().interrupt();

                return null;
            }
        }

        // Return the next task, or null if no tasks remain.
        return taskQueue.poll();
    }


    // Shutdown method: stops accepting new tasks.
    public synchronized void shutdown() {

        // Mark the thread pool as shutdown.
        isShutdown = true;

        // Wake up all workers waiting for tasks.
        notifyAll();
    }


    // Worker class: each worker is an independent thread.
    private class Worker extends Thread {

        // Constructor to assign a name to the worker.
        public Worker(String name) {

            // Pass worker name to the Thread constructor.
            super(name);
        }


        // Run method executes automatically after worker.start().
        @Override
        public void run() {

            // Keep running until shutdown and all queued tasks are completed.
            while (true) {

                // Get the next available task from the shared queue.
                Runnable task = getTask();

                // Null means shutdown has happened and queue is empty.
                if (task == null) {
                    break;
                }

                try {
                    // Execute the task outside the synchronized queue lock.
                    task.run();

                } catch (RuntimeException e) {

                    // Prevent one failed task from killing the worker.
                    e.printStackTrace();
                }
            }
        }
    }


    // Main method to test our custom thread pool.
    public static void main(String[] args) {

        // Create a thread pool with 3 worker threads.
        ThreadPoolDemo pool = new ThreadPoolDemo(3);

        // Submit task 1.
        pool.submit(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing Task 1"
            );
        });

        // Submit task 2.
        pool.submit(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing Task 2"
            );
        });

        // Submit task 3.
        pool.submit(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing Task 3"
            );
        });

        // Submit task 4.
        pool.submit(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing Task 4"
            );
        });

        // Initiate graceful shutdown.
        pool.shutdown();
    }
}
