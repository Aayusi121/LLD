package FactoryDesignPatterns.components.button;

public class IosButton implements Button {
    @Override
    public void clink() {
        System.out.println("IosButton clink");
    }

    @Override
    public void show() {
        System.out.println("IosButton show");

    }
}
