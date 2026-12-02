package FactoryDesignPatterns;

public class Flutter
{

    private String platform;

//    public Flutter(String platform){
//        this.platform = platform;
//    }

    // Non- factory method



    void refreshUI(){
        System.out.println("Refresh UI");
    }

    void setTheme(){
        System.out.println("Set Theme");
    }

    //method

    public UIFactory getUiFactory(SupportedPlatforms platform) {

        return UIFactoryFactory.getUIFactoryForPlatform(platform);

    }
}