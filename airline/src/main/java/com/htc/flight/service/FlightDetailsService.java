package com.htc.flight.service;

import java.time.LocalDate;

import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;

public interface FlightDetailsService {
	boolean addFlight(FlightDetails flightDetails);
	FlightDetails findFlightDetailsId(Flight f,LocalDate date) throws FlightDetailsNotFoundException;
	boolean modifyFlightDetails(FlightDetails flightDetails) throws FlightDetailsNotFoundException;
	boolean validateFlightDetails(FlightDetails flightDetails);
	boolean removeFlightDetails(String flightid,LocalDate date);
}
