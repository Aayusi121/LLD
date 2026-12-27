package Multithreading;
import java.util.LinkedList;
import java.util.Queue;


// This class manages the shared buffer between Producer and Consumer
class BufferConcurrenyControl {

    // Shared buffer: Both Producer and Consumer will access this queue
    private final Queue<Integer> buffer = new LinkedList<>();

    // Maximum number of elements the buffer can store
    private final int capacity = 3;


    // PRODUCER METHOD
    // synchronized ensures only one thread at a time can execute
    // this method on the same BufferConcurrenyControl object
    public synchronized void produce(int value) throws InterruptedException {

        // Check whether the buffer is full
        // while is used because after waking up, condition must be checked again
        while (buffer.size() == capacity) {

            // Producer waits until Consumer removes an element
            // wait() releases the object's lock
            wait();
        }

        // Add the produced value to the queue
        buffer.offer(value);

        System.out.println("Produced: " + value);

        // Notify all threads waiting on this object's monitor
        // They can compete to acquire the lock
        notifyAll();
    }


    // CONSUMER METHOD
    // synchronized ensures safe access to the shared buffer
    public synchronized int consumer() throws InterruptedException {

        // Check whether the buffer is empty
        while (buffer.isEmpty()) {

            // Consumer waits until Producer adds an element
            // wait() releases the object's lock
            wait();
        }

        // Remove the first element from the queue
        // poll() also returns the removed element
        int value = buffer.poll();

        // Print the consumed value
        System.out.println("Consumed: " + value);

        // Notify waiting threads that buffer space is available
        notifyAll();

        // Return the consumed value
        return value;
    }
}


// Main class: Execution starts from main()
public class ProducerConsumerDemo {

    public static void main(String[] args) {

        // Create one shared buffer object
        // Both Producer and Consumer use this SAME object
        BufferConcurrenyControl buffer = new BufferConcurrenyControl();


        // Create Producer thread
        Thread producer = new Thread(() -> {

            // Produce numbers from 1 to 10
            for (int i = 1; i <= 10; i++) {

                try {

                    // Call produce() to add an element
                    buffer.produce(i);

                } catch (InterruptedException e) {

                    // Restore interrupt status
                    Thread.currentThread().interrupt();

                    // Stop this thread
                    return;
                }
            }
        });


        // Create Consumer thread
        Thread consumer = new Thread(() -> {

            // Consume 10 elements
            for (int i = 1; i <= 10; i++) {

                try {

                    // Call consumer() to remove an element
                    buffer.consumer();

                } catch (InterruptedException e) {

                    // Restore interrupt status
                    Thread.currentThread().interrupt();

                    // Stop this thread
                    return;
                }
            }
        });


        // Start Producer thread
        // JVM schedules the producer independently
        producer.start();

        // Start Consumer thread
        // JVM schedules the consumer independently
        consumer.start();
    }
}
