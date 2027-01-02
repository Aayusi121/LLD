package Multithreading;

// Custom Read-Write Lock implementation
class CustomReadWriteLock {

    // Number of reader threads currently reading
    private int readers = 0;

    // Number of writer threads waiting to acquire the lock
    private int waitingWriters = 0;

    // Indicates whether a writer currently holds the lock
    private boolean isWriting = false;

    // Method to acquire the read lock
    public synchronized void readLock() throws InterruptedException {

        // Wait if a writer is writing OR any writer is waiting
        // This gives preference to writer threads
        while (isWriting || waitingWriters > 0) {

            // Print which reader is waiting
            System.out.println(
                    Thread.currentThread().getName()
                            + " Reader is waiting because writer is active or waiting"
            );

            // Release the monitor and wait for notification
            wait();
        }

        // No writer is active or waiting
        // Multiple readers can acquire the lock together
        readers++;

        System.out.println(
                Thread.currentThread().getName()
                        + " acquired READ lock. Total readers: " + readers
        );
    }

    // Method to release the read lock
    public synchronized void readUnlock() {

        // Decrease the number of active readers
        readers--;

        System.out.println(
                Thread.currentThread().getName()
                        + " released READ lock. Remaining readers: " + readers
        );

        // If this was the last reader, notify waiting writers
        if (readers == 0) {

            // Wake up all waiting threads
            notifyAll();
        }
    }

    // Method to acquire the write lock
    public synchronized void writeLock() throws InterruptedException {

        // Increase the number of waiting writers
        waitingWriters++;

        try {

            // Writer must wait until:
            // 1. No reader is active
            // 2. No other writer is writing
            while (readers > 0 || isWriting) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " Writer is waiting"
                );

                // Release monitor and wait
                wait();
            }

            // Writer can now acquire the lock
            isWriting = true;

            System.out.println(
                    Thread.currentThread().getName()
                            + " acquired WRITE lock"
            );

        } finally {

            // Decrease waiting writer count
            // This also executes if the thread is interrupted
            waitingWriters--;
        }
    }

    // Method to release the write lock
    public synchronized void writeUnlock() {

        // Writer has finished writing
        isWriting = false;

        System.out.println(
                Thread.currentThread().getName()
                        + " released WRITE lock"
        );

        // Notify all waiting readers and writers
        notifyAll();
    }
}

// Main class
public class ReadWriteLock {

    // Shared custom lock object
    private static final CustomReadWriteLock lock = new CustomReadWriteLock();

    // Shared resource
    private static int sharedData = 0;

    // Reader task
    static class Reader implements Runnable {

        @Override
        public void run() {

            try {

                // Acquire read lock
                lock.readLock();

                try {

                    // Multiple readers can execute this section together
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " is reading data: " + sharedData
                    );

                    // Simulate reading operation
                    Thread.sleep(1000);

                } finally {

                    // Always release read lock
                    lock.readUnlock();
                }

            } catch (InterruptedException e) {

                // Restore interrupt status
                Thread.currentThread().interrupt();
            }
        }
    }

    // Writer task
    static class Writer implements Runnable {

        @Override
        public void run() {

            try {

                // Acquire write lock
                lock.writeLock();

                try {

                    // Only one writer can execute this section
                    // No reader can read simultaneously
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " is writing data"
                    );

                    // Update shared resource
                    sharedData++;

                    // Simulate writing operation
                    Thread.sleep(1000);

                } finally {

                    // Always release write lock
                    lock.writeUnlock();
                }

            } catch (InterruptedException e) {

                // Restore interrupt status
                Thread.currentThread().interrupt();
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create reader threads
        Thread reader1 = new Thread(new Reader(), "Reader-1");
        Thread reader2 = new Thread(new Reader(), "Reader-2");
        Thread reader3 = new Thread(new Reader(), "Reader-3");

        // Create writer threads
        Thread writer1 = new Thread(new Writer(), "Writer-1");
        Thread writer2 = new Thread(new Writer(), "Writer-2");

        // Start all threads
        reader1.start();
        reader2.start();
        writer1.start();
        reader3.start();
        writer2.start();
    }
}