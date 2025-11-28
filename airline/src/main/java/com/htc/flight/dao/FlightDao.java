package com.htc.flight.dao;

import java.util.List;

import com.htc.flight.model.Flight;

public interface FlightDao {
	boolean addFlight(Flight flight);
	boolean deleteFlight(String id);
	boolean updateFlight(Flight flight);
	Flight getFlightById(String id);
	List<Flight> getAllFlight();
}
