package ParkingLot.dtos;

import ParkingLot.models.VehicleType;

public class IssueTicketRequestDto {
    private Long gateId;
    private String vehiclNumber;
    private String vehicleOwnerName;
    private VehicleType vehicleType;


    public Long getGateId() {
        return gateId;
    }

    public void setGateId(Long gateId) {
        this.gateId = gateId;
    }

    public String getVehiclNumber() {
        return vehiclNumber;
    }

    public void setVehiclNumber(String vehiclNumber) {
        this.vehiclNumber = vehiclNumber;
    }

    public String getVehicleOwnerName() {
        return vehicleOwnerName;
    }

    public void setVehicleOwnerName(String vehicleOwnerName) {
        this.vehicleOwnerName = vehicleOwnerName;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
