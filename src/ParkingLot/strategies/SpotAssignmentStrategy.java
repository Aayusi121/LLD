package ParkingLot.strategies;

import ParkingLot.models.ParkingSpot;
import ParkingLot.models.VehicleType;
import ParkingLot.models.Gate;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(VehicleType vehicleType, Gate gate);
}
