package controllers;

import dtos.GenerateTicketRequestDto;
import dtos.GenerateTicketResponseDto;
import dtos.ResponseStatus;
import exceptions.InvalidGateException;
import exceptions.NoAvailableSpotException;
import models.Gate;
import models.Ticket;
import models.Vehicle;
import models.VehicleType;
import services.TicketService;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }

//    public Ticket generateTicket(Vehicle vehicle, Gate gate){
//          input parameters are direct objects which might be difficult for frontend to pass
//          Return type is complete Ticket Object, there are details in object which we might not need to show,
//          that's why never return internal models outside
//    }

//    DTO : Data transfer Object: Object/classes that are used just for comm for client-> controller or
//    controller-> client, #rest check in notebook about controllers and dto

//    public GenerateTicketResponseDto generateTicket(String vehicleNumber, VehicleType vehicleType, Long gateId){
//    what if I want to add one more parameter(for eg. token) to response, then api requests will start failing ,
//    that's why we need a requestDto class as well
//    }

    public GenerateTicketResponseDto generateTicket(GenerateTicketRequestDto request)  {
        String vehicleNumber = request.getVehicleNumber();
        VehicleType vehicleType = request.getVehicleType();
        Long gateId = request.getGateId();

        Ticket ticket = null;
        GenerateTicketResponseDto response = new GenerateTicketResponseDto();

        try {
            ticket = ticketService.generateTicket(gateId, vehicleType, vehicleNumber);
        } catch (InvalidGateException e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
            response.setMessage("Gate is Invalid");
            return response;
        } catch (NoAvailableSpotException e) {
            response.setResponseStatus(ResponseStatus.SUCCESS);
            response.setMessage("No Available Spots");
            return response;
        }

        response.setResponseStatus(ResponseStatus.SUCCESS);
        response.setTicketId(ticket.getId());
        response.setOperatorName(ticket.getOperator().getName());
        response.setSpotNumber(ticket.getParkingSpot().getNumber());

        return null;
    }
}
