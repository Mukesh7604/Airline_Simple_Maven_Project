package com.htc.flight.service;

import java.util.List;

import com.htc.flight.exception.FlightAlreadyPresentException;
import com.htc.flight.exception.FlightNotFoundException;
import com.htc.flight.exception.IllegalArgException;
import com.htc.flight.model.Flight;

public interface FlightService {
	
	boolean createFlight(Flight flight) throws IllegalArgException, FlightAlreadyPresentException, FlightNotFoundException;
	boolean validateFlight(Flight flight) throws IllegalArgException;
	boolean modifyFlight(Flight flight) throws  FlightNotFoundException;
	boolean removeFlight(String flightid) throws FlightNotFoundException;
	Flight findFlightById(String flightid) throws  FlightNotFoundException;
	List<Flight> findAllFlight();
}
