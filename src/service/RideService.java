package service;

import dao.RideDAO;
import model.RideOption;

import java.time.LocalDate;
import java.util.List;

public class RideService {
    private final RideDAO rideDAO = new RideDAO();

    public List<String> getRideTypes() {
        return rideDAO.findRideTypes();
    }

    public List<RideOption> searchRides(String type, LocalDate date, Integer customerHeightCm) {
        String effectiveType = (type == null || type.isBlank()) ? "All" : type;
        return rideDAO.findAvailableRides(effectiveType, date, customerHeightCm);
    }
}
