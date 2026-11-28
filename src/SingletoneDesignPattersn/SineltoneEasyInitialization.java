package SingletoneDesignPattersn;//Eager Initialization

//object be created at the  time of class loading

public class SineltoneEasyInitialization{

    private static final  SineltoneEasyInitialization instance = new SineltoneEasyInitialization();
    private SineltoneEasyInitialization(){}

    public static SineltoneEasyInitialization getInstance(){
        return instance;
    }

    public static void main(String[] args){


        SineltoneEasyInitialization s1 = SineltoneEasyInitialization.getInstance();
        SineltoneEasyInitialization s2 = SineltoneEasyInitialization.getInstance();
        SineltoneEasyInitialization s3 = SineltoneEasyInitialization.getInstance();


        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
    }
}





    

