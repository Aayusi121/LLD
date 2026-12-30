package ParkingLot.models;

import java.util.List;

public class ParkingSpot extends BaseModel {

    private ParkingSpotStatus parkingSpotStatus;
    private List<VehicleType> vehicletype;
    private int spotNumber;
    private ParkingFloor parkingFloor;

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    public List<VehicleType> getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(List<VehicleType> vehicletype) {
        this.vehicletype = vehicletype;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public ParkingFloor getParkingFloor() {
        return parkingFloor;
    }

    public void setParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloor = parkingFloor;
    }
}
