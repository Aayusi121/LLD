package FactoryDesignPatterns.components.button;

public class WindowsButton implements Button {

    @Override
    public void clink() {
        System.out.println("Windows clink");
    }

    @Override
    public void show() {
        System.out.println("Windows show");

    }
}
