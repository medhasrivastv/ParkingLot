package strategies.spotAssignmentStrategy;

import models.*;

import java.util.Optional;

public interface SpotAssignmentStrategy {

    Optional<ParkingSpot >findSpot(VehicleType vehicleType, ParkingLot parkingLot, Gate gate);
}
