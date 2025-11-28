package com.htc.flight.dao;

import java.util.List;

import com.htc.flight.model.Passengers;

public interface PassengersDao {
	boolean addPassenger(Passengers passengers);
	boolean deletePassenger(String id);
	boolean updatePassenger(Passengers passengers);
	Passengers getPassengerById(String id);
	List<PassengersDao> getAllPassengers();
}
