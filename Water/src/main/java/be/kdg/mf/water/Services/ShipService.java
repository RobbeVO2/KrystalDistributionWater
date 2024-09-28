package be.kdg.mf.water.Services;

import be.kdg.mf.water.Domain.Ship;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

@Service
public class ShipService {

    private static final Map<String, Ship> ships = Map.of(
            "SS Tipton", new Ship("2020", null, null),
            "The Americas", new Ship("2021", null, null),
            "WorldWide", new Ship("2022", null, null)
    );

    public Optional<Ship> getShip(String shipNumber) {
        return Optional.ofNullable(ships.get(shipNumber));
    }

    public Collection<Ship> getAllShips() {
        return ships.values();
    }
}
