package services;

import exceptions.InvalidGateException;
import exceptions.NoAvailableSpotException;
import models.*;
import repositories.GateRepository;
import repositories.ParkingLotRepository;
import repositories.TicketRepository;
import repositories.VehicleRepository;
import strategies.spotAssignmentStrategy.SpotAssignmentStrategy;

import java.util.Date;
import java.util.Optional;

public class TicketService {

    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private SpotAssignmentStrategy spotAssignmentStrategy;
    private TicketRepository ticketRepository;
    private ParkingLotRepository parkingLotRepository;


    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository,
                         SpotAssignmentStrategy spotAssignmentStrategy, TicketRepository ticketRepository,
                         ParkingLotRepository parkingLotRepository){
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.spotAssignmentStrategy = spotAssignmentStrategy;
        this.ticketRepository = ticketRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    public Ticket generateTicket(
            Long gateId, VehicleType vehicleType, String vehicleNumber
    ) throws InvalidGateException, NoAvailableSpotException {
        /*
        gate = get gate for that id from db, else throw an exception
        Operator = from gate
        vehicle = check in db, if yes, get that else create
        parkingSpot = Strategy
        Ticket ticket =
         */

        Optional<Gate> gateOptional = gateRepository.findGateByid(gateId);
        if (gateOptional.isEmpty()){
            throw new InvalidGateException();
        }

        Gate gate = gateOptional.get();

        Operator operator = gate.getCurrentOperator();
        Optional<Vehicle> vehicleOptional = vehicleRepository.findVehicleByNumber(vehicleNumber);

        Vehicle vehicle;
        if(vehicleOptional.isEmpty()){
            vehicle = new Vehicle();
            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setVehicleType(vehicleType);
            vehicle = vehicleRepository.save(vehicle);
        }else {
            vehicle = vehicleOptional.get();
        }

        Optional<ParkingLot> parkingLot = parkingLotRepository.getParkingLotOfGate(gate);

        Optional<ParkingSpot> parkingSpotOptional = spotAssignmentStrategy.findSpot(vehicleType, parkingLot.orElse(null), gate);

        if(parkingSpotOptional.isEmpty()){
            throw new NoAvailableSpotException();
        }

        ParkingSpot parkingSpot = parkingSpotOptional.get();
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setGate(gate);
        ticket.setOperator(operator);
        ticket.setEntryTime(new Date());
        ticket.setParkingSpot(parkingSpot);
        return ticketRepository.saveTicket(ticket);
    }

}
