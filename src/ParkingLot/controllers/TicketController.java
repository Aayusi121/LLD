package ParkingLot.controllers;

import ParkingLot.dtos.IssueTicketRequestDto;
import ParkingLot.dtos.IssueTicketResponseDto;
import ParkingLot.dtos.RespnseStatus;
import ParkingLot.exceptions.GAteNotFoundException;
import ParkingLot.models.Ticket;
import ParkingLot.services.TicketService;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ticketService) {

        this.ticketService = ticketService;
    }

    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto issueTicketRequestDto) {
        IssueTicketResponseDto responseDto = new IssueTicketResponseDto();

try{
    Ticket ticket = ticketService.issueTicket(issueTicketRequestDto.getGateId(),
            issueTicketRequestDto.getVehiclNumber(),
            issueTicketRequestDto.getVehicleOwnerName(),
            issueTicketRequestDto.getVehicleType()
    );

    responseDto.setTicket(ticket);
    responseDto.setRespnseStatus(RespnseStatus.SUCCESS);

}catch (GAteNotFoundException gAteNotFoundException){
    gAteNotFoundException.getMessage();
    responseDto.setRespnseStatus(RespnseStatus.FAILED);
}

return responseDto;
    }



}
