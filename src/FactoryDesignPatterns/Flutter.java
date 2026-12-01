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

        if (platform == SupportedPlatforms.ANDROID) {
            return new AndroidUIFactory();
        } else if (platform == SupportedPlatforms.IOS) {
            return new IosUIFactory();
        } else if (platform == SupportedPlatforms.WINDOWS) {
            return new WindowsUiFactory();
        }

        throw new IllegalArgumentException("Unsupported platform");
    }
}