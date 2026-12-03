package StrategyDesignPatterns;

public class Client {

    public static void main(String[] args) {
        GoogleMaps googleMaps = new GoogleMaps();
        googleMaps.findPath("Bangalore", "kolkata", "Bike");
    }
}
