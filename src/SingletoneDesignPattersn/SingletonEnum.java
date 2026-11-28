package SingletoneDesignPattersn;

//It is strong protection against Enum serialization aur reflection-related problems
public enum SingletonEnum {

    // Single instance
    INSTANCE;

    // Method
    public void show() {
        System.out.println("Hello");
    }

    // SingletoneDesignPattersn.Main method
    public static void main(String[] args) {

        SingletonEnum obj1 = SingletonEnum.INSTANCE;

        SingletonEnum obj2 = SingletonEnum.INSTANCE;

        obj1.show();

        System.out.println(obj1 == obj2);
    }
}
