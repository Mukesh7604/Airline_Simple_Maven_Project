package com.htc.flight.dao;

import java.time.LocalDate;
import java.util.List;

import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;

public interface FlightDetailsDao {
	boolean addFlightDetails(FlightDetails flightDetails);
	boolean deleteFlightDetails(String id,LocalDate date);
	boolean updateFlightDetails(FlightDetails flightDetails);
	FlightDetails getFlightDetailsId(Flight f,LocalDate date);
	List<FlightDetails> getAllFlightDetails();
}
