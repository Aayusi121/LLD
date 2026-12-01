package FactoryDesignPatterns;

import FactoryDesignPatterns.components.button.Button;
import FactoryDesignPatterns.components.dropdown.DropDown;
import FactoryDesignPatterns.components.menu.Menu;

public interface UIFactory {

    //factory methods

    Button creatButton();
    Menu creatMenu();
    DropDown creatDropDown();

}
