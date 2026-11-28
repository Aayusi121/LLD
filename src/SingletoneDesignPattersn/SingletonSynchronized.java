package SingletoneDesignPattersn;

//it prevents creating multiple objects
public class SingletonSynchronized {

    // 1. Static variable
    private static SingletonSynchronized instance;

    // 2. Private constructor
    private SingletonSynchronized() {
        System.out.println("Object Created");
    }

    // 3. Static synchronized method
    public static synchronized SingletonSynchronized getInstance() {

        // Check whether object already exists
        if (instance == null) {
            instance = new SingletonSynchronized();
        }

        // Return existing object
        return instance;
    }

    // 4. SingletoneDesignPattersn.Main method
    public static void main(String[] args) {

        SingletonSynchronized obj1 = SingletonSynchronized.getInstance();

        SingletonSynchronized obj2 = SingletonSynchronized.getInstance();

        SingletonSynchronized obj3 = SingletonSynchronized.getInstance();

        // Check whether all references point to the same object
        System.out.println(obj1 == obj2);
        System.out.println(obj2 == obj3);
        System.out.println(obj1 == obj3);
    }
}
