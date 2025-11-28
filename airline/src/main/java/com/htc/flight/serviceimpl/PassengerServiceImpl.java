package com.htc.flight.serviceimpl;

import com.htc.flight.dao.PassengersDao;
import com.htc.flight.daoimpl.PassengersDaoImpl;
import com.htc.flight.exception.InvalidPassengerDataException;
import com.htc.flight.exception.PassengerAlreadyFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.model.Passengers;
import com.htc.flight.service.PassengersService;

public class PassengerServiceImpl implements PassengersService {
	private PassengersDao passengersDao;
	
	public PassengerServiceImpl()
	{
		passengersDao=new PassengersDaoImpl();
	}
	@Override
	public boolean registerPassenger(Passengers passengers) throws InvalidPassengerDataException, PassengerAlreadyFoundException {
	    validatePassenger(passengers);
	    if (passengersDao.getPassengerById(passengers.getProfileId()) != null) {
	        throw new PassengerAlreadyFoundException(
	            "Passenger with Profile ID " + passengers.getProfileId() + " already exists."
	        );
	    }
	    if(passengersDao.addPassenger(passengers))
	    {
	    	return true;
	    }
	    return false;
	}
	@Override
	public Passengers findPassengerById(String passengerId) throws PassengerNotFoundException {
		Passengers passenger = passengersDao.getPassengerById(passengerId);

	    if (passenger!=null) {
	        return passenger;
	    }
        throw new PassengerNotFoundException("Passenger with ID " + passengerId + " not found.");

	    
}
	@Override
	public boolean validatePassenger(Passengers passenger) throws InvalidPassengerDataException {
	    if (passenger.getProfileId() == null || passenger.getProfileId().trim().isEmpty() ||
	        passenger.getPassword() == null || passenger.getPassword().length() < 6 ||
	        passenger.getFirstName() == null || passenger.getFirstName().trim().isEmpty() ||
	        passenger.getLastName() == null || passenger.getLastName().trim().isEmpty() ||
	        passenger.getAddress() == null || passenger.getAddress().trim().isEmpty() ||
	        String.valueOf(passenger.getPhNo()).length() != 10 ||
	        passenger.getEmailId() == null || !passenger.getEmailId().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") ) {
	        throw new InvalidPassengerDataException("Invalid passenger data! Please check all required fields.");
	    }
	    return true;
	}

}

