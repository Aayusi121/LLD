package ParkingLot.models;

import java.util.Date;

public class Ticket extends BaseModel{

    private String number;
    private Date entryTime;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private Gate GeneratedAT;
    private Operator generatedBY;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Gate getGeneratedAT() {
        return GeneratedAT;
    }

    public void setGeneratedAT(Gate generatedAT) {
        GeneratedAT = generatedAT;
    }

    public Operator getGeneratedBY() {
        return generatedBY;
    }

    public void setGeneratedBY(Operator generatedBY) {
        this.generatedBY = generatedBY;
    }
}
