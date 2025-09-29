package repositories;

import models.Gate;

import java.util.Optional;

public interface IGateRepository {
    Optional<Gate> findGateByid(Long gateId);
}
