package ParkingLot.models;

import java.util.List;

public class ParkingLot {

    private List<ParkingFloor> parkingfloor;
    private ParkingLotStatus parkingLotStatus;
    private List<Gate> gate;
    private List<VehicleType> vehicletype;
    private SpotAssignmentStrategyType spotAssignmentStrategyType;
    private FeeCalculationStrategyType feeCalculationStrategyType;

    public List<ParkingFloor> getParkingfloor() {
        return parkingfloor;
    }

    public void setParkingfloor(List<ParkingFloor> parkingfloor) {
        this.parkingfloor = parkingfloor;
    }

    public ParkingLotStatus getParkingLotStatus() {
        return parkingLotStatus;
    }

    public void setParkingLotStatus(ParkingLotStatus parkingLotStatus) {
        this.parkingLotStatus = parkingLotStatus;
    }

    public List<Gate> getGate() {
        return gate;
    }

    public void setGate(List<Gate> gate) {
        this.gate = gate;
    }

    public List<VehicleType> getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(List<VehicleType> vehicletype) {
        this.vehicletype = vehicletype;
    }

    public SpotAssignmentStrategyType getSpotAssignmentStrategyType() {
        return spotAssignmentStrategyType;
    }

    public void setSpotAssignmentStrategyType(SpotAssignmentStrategyType spotAssignmentStrategyType) {
        this.spotAssignmentStrategyType = spotAssignmentStrategyType;
    }

    public FeeCalculationStrategyType getFeeCalculationStrategyType() {
        return feeCalculationStrategyType;
    }

    public void setFeeCalculationStrategyType(FeeCalculationStrategyType feeCalculationStrategyType) {
        this.feeCalculationStrategyType = feeCalculationStrategyType;
    }
}
