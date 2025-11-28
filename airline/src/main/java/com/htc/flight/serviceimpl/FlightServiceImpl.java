package com.htc.flight.serviceimpl;

import java.util.List;
import java.util.logging.Logger;

import com.htc.flight.dao.FlightDao;
import com.htc.flight.daoimpl.FlightDaoImpl;
import com.htc.flight.exception.FlightAlreadyPresentException;
import com.htc.flight.exception.FlightNotFoundException;
import com.htc.flight.exception.IllegalArgException;
import com.htc.flight.model.Flight;
import com.htc.flight.service.FlightService;

public class FlightServiceImpl implements FlightService {

	Logger logger = Logger.getLogger(FlightServiceImpl.class.toString());
   private  FlightDao flightDao;
   public FlightServiceImpl()
   {
	   flightDao = new FlightDaoImpl();
   }
    @Override
    public boolean createFlight(Flight flight) throws IllegalArgException, FlightAlreadyPresentException, FlightNotFoundException {
    	logger.info("createFlight service method has been called");
        validateFlight(flight);
        
        if (flightDao.getFlightById(flight.getFlightId()) != null) {
            throw new FlightAlreadyPresentException("Flight ID already exists!");
        }
        return flightDao.addFlight(flight);
    }

    @Override
    public boolean validateFlight(Flight flight) throws IllegalArgException {
    	logger.info("validating the flight");
        if (flight.getAirlineId().isBlank() || flight.getFromLocation() == null || flight.getToLocation() == null) {
            throw new IllegalArgException("Inputs cannot be null!");
        }
        if (flight.getTotalSeats() < 50) {
            throw new IllegalArgException("Total seats must be at least 50!");
        }
        if (flight.getDepartureTime().isAfter(flight.getArivalTime())) {
            throw new IllegalArgException("Departure time must be before arrival time!");
        }
        if (flight.getFromLocation().equalsIgnoreCase(flight.getToLocation())) {
            throw new IllegalArgException("Source and destination cannot be the same!");
        }
        return true;
    }

    @Override
    public boolean modifyFlight(Flight flight) throws  FlightNotFoundException {
    	logger.info("modifyflight service method has been called ");
    	
    boolean flag=false;
       if( findFlightById(flight.getFlightId())!=null)
       {
    	   flag=flightDao.updateFlight(flight);
    	  
       }
        return flag;
    }

    @Override
    public Flight findFlightById(String flightId) throws FlightNotFoundException {
    	logger.info("findFlightById has been called");
        Flight flight = flightDao.getFlightById(flightId);
        if (flight != null) {
            return flight;
        }
        throw new FlightNotFoundException("Flight ID not found!");
    }

    @Override
    public List<Flight> findAllFlight() {
        return flightDao.getAllFlight();
    }
	@Override
	public boolean removeFlight(String flightid) throws FlightNotFoundException {
		findFlightById(flightid);
		return flightDao.deleteFlight(flightid);
	}
}
