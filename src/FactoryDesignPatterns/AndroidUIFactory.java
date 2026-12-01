package FactoryDesignPatterns;

import FactoryDesignPatterns.components.button.AndroidButton;
import FactoryDesignPatterns.components.button.Button;
import FactoryDesignPatterns.components.dropdown.AndroidDropDown;
import FactoryDesignPatterns.components.dropdown.DropDown;
import FactoryDesignPatterns.components.menu.Menu;

public class AndroidUIFactory implements UIFactory
{
    @Override
    public Button creatButton() {
        return new AndroidButton();
    }

    @Override
    public Menu creatMenu() {
        return null;
    }

    @Override
    public DropDown creatDropDown() {
        return new AndroidDropDown();
    }
}
