package Multithreading;

class Counter{
    int count = 0;
    public void increment() {
         count = count +1;

    }

    public void finishTask(){
        System.out.println("finish task");
    }

}


public class RaceConditionDemo {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Runnable task = () -> {

            for(int i =0; i< 100000; i++){
                counter.increment();
            }

            counter.finishTask();


        };


        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t1.join();
        t2.start();
        t2.join();

        System.out.println("Main is joined");
    }
}
