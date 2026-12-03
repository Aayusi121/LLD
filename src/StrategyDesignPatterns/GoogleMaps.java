package StrategyDesignPatterns;

public class GoogleMaps {

    public void findPath(String from, String to, String mode){
        PathCalculatorStrategy pathCalculatorStrategy = PathCalculatorFactory.createPathCalculatorStrategy(mode);

        pathCalculatorStrategy.findPath(from, to);
    }
}
