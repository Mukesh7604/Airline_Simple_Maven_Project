package com.htc.flight.service;

import com.htc.flight.exception.InvalidPassengerDataException;
import com.htc.flight.exception.PassengerAlreadyFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.model.Passengers;

public interface PassengersService {

	boolean registerPassenger(Passengers passengers) throws InvalidPassengerDataException, PassengerAlreadyFoundException;
	Passengers findPassengerById(String passengerId) throws PassengerNotFoundException;
	boolean validatePassenger(Passengers passengers) throws InvalidPassengerDataException;
}
