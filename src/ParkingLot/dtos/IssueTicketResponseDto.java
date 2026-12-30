package ParkingLot.dtos;

import ParkingLot.models.Ticket;


public class IssueTicketResponseDto {

    private Ticket ticket;
    private RespnseStatus respnseStatus;

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public RespnseStatus getRespnseStatus() {
        return respnseStatus;
    }

    public void setRespnseStatus(RespnseStatus respnseStatus) {
        this.respnseStatus = respnseStatus;
    }
}
