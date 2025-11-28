package com.htc.flight.serviceimpl;

import java.time.LocalDate;

import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.daoimpl.FlightDetailsDaoimpl;
import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.service.FlightDetailsService;

public class FlightDetailServiceImpl implements FlightDetailsService {
    
    private FlightDetailsDao flightDetailsDao;

    public FlightDetailServiceImpl()
    {
    	flightDetailsDao = new FlightDetailsDaoimpl();
    }
    
    @Override
    public boolean addFlight(FlightDetails flightDetails) {
        if (!validateFlightDetails(flightDetails)) {
            throw new IllegalArgumentException("Invalid flight details provided.");
        }
        return flightDetailsDao.addFlightDetails(flightDetails);
    }

    @Override
    public FlightDetails findFlightDetailsId(Flight f, LocalDate date) throws FlightDetailsNotFoundException {
        
        FlightDetails flightDetails = flightDetailsDao.getFlightDetailsId(f, date);
        if (flightDetails == null) {
            throw new FlightDetailsNotFoundException("Flight details not found for flight: " + f.getFlightId() + " on " + date);
        }
        return flightDetails;
    }

    @Override
    public boolean modifyFlightDetails(FlightDetails flightDetails) throws FlightDetailsNotFoundException {
        if (!validateFlightDetails(flightDetails)) {
            throw new IllegalArgumentException("Invalid flight details provided for update.");
        }

        FlightDetails existingDetails = flightDetailsDao.getFlightDetailsId(flightDetails.getFlight(), flightDetails.getFlightDepartureDate());
        if (existingDetails == null) {
            throw new FlightDetailsNotFoundException("Cannot update: Flight details not found.");
        }

        return flightDetailsDao.updateFlightDetails(flightDetails);
    }
    @Override
    public boolean validateFlightDetails(FlightDetails flightDetails) {
        return flightDetails.getPrice()>0.0 && flightDetails.getAvailableSeats() >0;
    }

	@Override
	public boolean removeFlightDetails(String flightid, LocalDate date) {
		
		return flightDetailsDao.deleteFlightDetails(flightid, date);
	}
    
    
}
