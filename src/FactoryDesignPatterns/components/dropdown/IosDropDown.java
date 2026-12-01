package FactoryDesignPatterns.components.dropdown;

public class IosDropDown implements DropDown {
    @Override
    public void showDropDown() {
        System.out.println("IosDropDown");
    }
}
