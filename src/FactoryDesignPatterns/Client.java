package FactoryDesignPatterns;

import FactoryDesignPatterns.components.button.Button;
import FactoryDesignPatterns.components.dropdown.DropDown;

public class Client {

    public static void main(String[] args) {

        Flutter flutter = new Flutter();

        UIFactory uiFactory = flutter.getUiFactory(SupportedPlatforms.IOS);

        Button button = uiFactory.creatButton();
        button.clink();
        button.show();

        DropDown dropdown = uiFactory.creatDropDown();
        dropdown.showDropDown();


    }
}
