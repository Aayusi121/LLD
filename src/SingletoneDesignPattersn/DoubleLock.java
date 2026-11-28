package SingletoneDesignPattersn;

/*
Two important benefits of the volatile keyword:

1. Visibility: When one thread updates a variable, the updated value becomes visible to other threads.

2. Ordering: volatile provides memory-ordering guarantees that prevent unsafe instruction reordering around volatile reads and writes. This helps ensure that an object is safely published.

In simple words:

The volatile keyword ensures that the shared instance is properly published so that other threads can see the fully initialized object.

Remember: volatile alone does not guarantee the Singleton Pattern. We also need synchronized locking to prevent multiple threads from creating multiple objects simultaneously.
 */
public class DoubleLock {

    // 1. Static volatile variable
    private static volatile DoubleLock instance;

    // 2. Private constructor
    private DoubleLock() {
        System.out.println("Object Created");
    }

    // 3. Double-Checked Locking method
    public static DoubleLock getInstance() {

        // First check (without locking)
        if (instance == null) {

            // Class-level lock
            synchronized (DoubleLock.class) {

                // Second check (with locking)
                if (instance == null) {

                    instance = new DoubleLock();
                }
            }
        }

        return instance;
    }

    // 4. SingletoneDesignPattersn.Main method
    public static void main(String[] args) {

        DoubleLock obj1 = DoubleLock.getInstance();

        DoubleLock obj2 = DoubleLock.getInstance();

        DoubleLock obj3 = DoubleLock.getInstance();

        System.out.println(obj1 == obj2);
        System.out.println(obj2 == obj3);
        System.out.println(obj1 == obj3);
    }
}


