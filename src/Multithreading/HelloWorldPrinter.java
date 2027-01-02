package Multithreading;

public class HelloWorldPrinter implements Runnable
{
    @Override
    public void run() {
        System.out.println("Hello World Printer"+ " " + "Printed by " + Thread.currentThread().getName());
    }
}
