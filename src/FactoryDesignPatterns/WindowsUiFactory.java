package FactoryDesignPatterns;

import FactoryDesignPatterns.components.button.Button;
import FactoryDesignPatterns.components.button.WindowsButton;
import FactoryDesignPatterns.components.dropdown.DropDown;
import FactoryDesignPatterns.components.dropdown.WindowsDropDown;
import FactoryDesignPatterns.components.menu.Menu;

public class WindowsUiFactory implements  UIFactory{
    @Override
    public Button creatButton() {
        return new WindowsButton();
    }

    @Override
    public Menu creatMenu() {
        return null;
    }

    @Override
    public DropDown creatDropDown() {
        return new WindowsDropDown();
    }
}
