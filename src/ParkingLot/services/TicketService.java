package ParkingLot.services;

import ParkingLot.exceptions.GAteNotFoundException;
import ParkingLot.factory.SpotAssigmentStrategyFactory;
import ParkingLot.models.*;
import ParkingLot.repositories.GateRepository;
import ParkingLot.repositories.ParkingLotRepositories;
import ParkingLot.repositories.TicketRepositories;
import ParkingLot.repositories.VehicleRepository;
import ParkingLot.strategies.SpotAssignmentStrategy;

import java.util.Date;
import java.util.Optional;

public class TicketService {


    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingLotRepositories parkingLotRepositories;
    private TicketRepositories ticketRepositories;



    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository, ParkingLotRepositories parkingLotRepositories, TicketRepositories ticketRepositories) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepositories = parkingLotRepositories;
        this.ticketRepositories = ticketRepositories;
    }

    //Method for issuing the tickets
    public  Ticket issueTicket(Long gateId,
                              String vehicleNumber,
                              String vehicleOwnerName,
                              VehicleType vehicleType) throws GAteNotFoundException {

        Ticket ticket = new Ticket();
        ticket.setEntryTime(new Date());



        //get the gateObject from the gateId: optional provides you a way to  avoid  null pointer exception
        Optional<Gate> optionalGate = gateRepository.findGateById(gateId);


        if (optionalGate.isEmpty()) {
            throw new GAteNotFoundException("Invalid gateId" + gateId);

        }

        Gate gate = optionalGate.get();
        ticket.setGeneratedAT(gate);
        ticket.setGeneratedBY(gate.getOperator());

        //get the vehicle object with the vehicle number if it is not present  then save it in the DB
        Optional<Vehicle> optionalVehicle = vehicleRepository.findByvehicleNumber(vehicleNumber);

        Vehicle savedvehicle = null;


        if (optionalVehicle.isEmpty()) {
            Vehicle vehicle = new Vehicle();
            vehicle.setVehicleType(vehicleType);
            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setOwnerName(vehicleOwnerName);
            savedvehicle = vehicleRepository.save(vehicle);

        } else {
            savedvehicle = optionalVehicle.get();
        }

        ticket.setVehicle(savedvehicle);


        //Assign the spot

        ParkingLot parkingLot = parkingLotRepositories.getParkingLotByGateID(gateId);
        SpotAssignmentStrategyType spotAssignmentStrategyType = parkingLot.getSpotAssignmentStrategyType();

        SpotAssignmentStrategy spotAssignmentStrategy = SpotAssigmentStrategyFactory.getSpotAssignmentStrategy(spotAssignmentStrategyType);


        ParkingSpot parkingSpot = spotAssignmentStrategy.assignSpot(vehicleType, gate);
        ticket.setParkingSpot(parkingSpot);

        ticket.setNumber("TICKET" + gateId + " " + vehicleNumber + ticket.getEntryTime());


     return ticketRepositories.save(ticket);



    }

}

/*

Parking Lot --- gate
1               M

one to many (id of one side of M side )

it means parking lot id in the gate table


 */
