package FactoryDesignPatterns;

import FactoryDesignPatterns.components.button.Button;
import FactoryDesignPatterns.components.button.IosButton;
import FactoryDesignPatterns.components.dropdown.DropDown;
import FactoryDesignPatterns.components.dropdown.IosDropDown;
import FactoryDesignPatterns.components.menu.Menu;

public class IosUIFactory implements UIFactory{
    @Override
    public Button creatButton() {
        return new IosButton();
    }

    @Override
    public Menu creatMenu() {
        return null;
    }

    @Override
    public DropDown creatDropDown() {
        return new IosDropDown();
    }
}
