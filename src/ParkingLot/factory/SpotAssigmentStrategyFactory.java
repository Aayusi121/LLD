package ParkingLot.factory;

import ParkingLot.models.Gate;
import ParkingLot.models.SpotAssignmentStrategyType;
import ParkingLot.strategies.RandomSpotAssignmentStrategy;
import ParkingLot.strategies.SpotAssignmentStrategy;

public class SpotAssigmentStrategyFactory {

    public static SpotAssignmentStrategy getSpotAssignmentStrategy(SpotAssignmentStrategyType spotAssignmentStrategyType) {


//        if (spotAssignmentStrategyType.equals(SpotAssignmentStrategyType.NEAREST)) {
//            return new NearestSpotAssignmentStrategy();
//
//        }
//        else if (spotAssignmentStrategyType.equals(SpotAssignmentStrategyType.CHEAPEST)) {
//
//            return new CheapestSpotAssignmentStrategy();
//
//        }


        return new RandomSpotAssignmentStrategy();
    }

}