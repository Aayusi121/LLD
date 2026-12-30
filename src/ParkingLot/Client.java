package ParkingLot;

import ParkingLot.controllers.TicketController;
import ParkingLot.dtos.IssueTicketRequestDto;
import ParkingLot.dtos.IssueTicketResponseDto;
import ParkingLot.models.Ticket;
import ParkingLot.models.VehicleType;
import ParkingLot.repositories.GateRepository;
import ParkingLot.repositories.VehicleRepository;
import ParkingLot.services.TicketService;
import ParkingLot.repositories.TicketRepositories;
import ParkingLot.repositories.ParkingLotRepositories;

public class Client {
    public static void main(String[] args) {
        //Create a Ticket.
        IssueTicketRequestDto requestDto = new IssueTicketRequestDto();
        requestDto.setGateId(123L);
        requestDto.setVehicleType(VehicleType.SUV);
        requestDto.setVehiclNumber("KA12X6789");
        requestDto.setVehicleOwnerName("Krithi");

        GateRepository gateRepository = new GateRepository();
        TicketRepositories ticketRepository = new TicketRepositories();
        VehicleRepository vehicleRepository = new VehicleRepository();
        ParkingLotRepositories parkingLotRepository = new ParkingLotRepositories();

        TicketService ticketService = new TicketService(
                gateRepository,
                vehicleRepository,
                parkingLotRepository,
                ticketRepository
        );

        TicketController ticketController = new TicketController(ticketService);

        IssueTicketResponseDto responseDto = ticketController.issueTicket(requestDto);
        Ticket ticket = responseDto.getTicket();
    }
}
