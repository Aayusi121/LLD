package SingletoneDesignPattersn;//object wil be created when request comes for the first time and for the second tme it will be using the same object

public class SingletoneLazyInitialization {


    //static varible

    private static SingletoneLazyInitialization instances;

    // private constructor

    private SingletoneLazyInitialization() {
        System.out.println("Creating Singleton instance");
    }

    //static method
    //process 1: lazy initialization
    public static SingletoneLazyInitialization getInstance() {
        if (instances == null) {
            instances = new SingletoneLazyInitialization();
        }
        return instances;

    }

    public static void main(String[] args){


        SingletoneLazyInitialization s1 = SingletoneLazyInitialization.getInstance();
        SingletoneLazyInitialization s2 = SingletoneLazyInitialization.getInstance();
        SingletoneLazyInitialization s3 = SingletoneLazyInitialization.getInstance();


        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
    }


}


