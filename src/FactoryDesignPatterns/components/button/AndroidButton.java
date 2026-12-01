package FactoryDesignPatterns.components.button;

public class AndroidButton implements  Button{

    @Override
    public void clink() {
        System.out.println("AndroidButton clink");
    }

    @Override
    public void show() {

        System.out.println("AndroidButton show");

    }
}
