package com.htc.flight.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.flight.dao.PassengersDao;
import com.htc.flight.exception.InvalidPassengerDataException;
import com.htc.flight.exception.PassengerAlreadyFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.model.Passengers;

@ExtendWith(MockitoExtension.class)
class PassengerServiceImplTest {

    @InjectMocks
    private PassengerServiceImpl passengerServiceImpl;

    @Mock
    private PassengersDao passengersDaoMock;

    private Passengers validPassenger;
    private Passengers invalidPassenger;
    
    @BeforeEach
    void setUp() {
        validPassenger = new Passengers("P123","password123", "John", "Doe", "123 Main St", 9876543210L, "john.doe@example.com");
        invalidPassenger = new Passengers("P123", "", "", "invalidemail", "", 123L, "123");
    }

    @Test
    void should_returntrue_passenger_when_valid() throws InvalidPassengerDataException, PassengerAlreadyFoundException {
        when(passengersDaoMock.getPassengerById(validPassenger.getProfileId())).thenReturn(null);
        when(passengersDaoMock.addPassenger(validPassenger)).thenReturn(true);

        assertTrue(passengerServiceImpl.registerPassenger(validPassenger));
    }
    
    @Test
    void should_returnfalse_when_passenger_is_valid() throws InvalidPassengerDataException, PassengerAlreadyFoundException {
        when(passengersDaoMock.getPassengerById(validPassenger.getProfileId())).thenReturn(null);
        when(passengersDaoMock.addPassenger(invalidPassenger)).thenReturn(false);

        assertFalse(passengerServiceImpl.registerPassenger(validPassenger));
    }
    
    @Test
    void should_throw_exception_when_passenger_already_exists() {
        when(passengersDaoMock.getPassengerById(validPassenger.getProfileId())).thenReturn(validPassenger);

        assertThrows(PassengerAlreadyFoundException.class, 
                     () -> passengerServiceImpl.registerPassenger(validPassenger));
    }

    @Test
    void should_throw_exception_when_registering_invalid_passenger() {
        assertThrows(InvalidPassengerDataException.class, 
                     () -> passengerServiceImpl.registerPassenger(invalidPassenger));
    }

    @Test
    void should_return_passenger_when_valid_id_given() throws PassengerNotFoundException {
        when(passengersDaoMock.getPassengerById("P123")).thenReturn(validPassenger);

        assertEquals(validPassenger, passengerServiceImpl.findPassengerById("P123"));
    }

    @Test
    void should_throw_exception_when_passenger_not_found() {
        when(passengersDaoMock.getPassengerById("P123")).thenReturn(null);

        assertThrows(PassengerNotFoundException.class, 
                     () -> passengerServiceImpl.findPassengerById("P123"));
    }

    @Test
    void should_throw_exception_when_invalid_data_provided() {
        assertThrows(InvalidPassengerDataException.class, 
                     () -> passengerServiceImpl.validatePassenger(invalidPassenger));
    }
    
    @Test
    void should_throw_invaliddata_exception_when_passengerid_null()
    {
    	Passengers passengers=new Passengers(null,"jhvwfeiub","mukesh","elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_psw_null()
    {
    	Passengers passengers=new Passengers("P01",null,"mukesh","elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passengerfn_null()
    {
    	Passengers passengers=new Passengers("P01","jhvwfeiub",null,"elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passengerln_null()
    {
    	Passengers passengers=new Passengers("P01","jhvwfeiub","mukesh",null,"jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_address_null()
    {
    	Passengers passengers=new Passengers("P01","jhvwfeiub","Mukesh","elangovan",null,9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_phno_length_is_less()
    {
    	Passengers passengers=new Passengers("P01","jhvwfeiub",null,"elangovan","jhvsgvfwe",97845l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_email_is_null()
    {
    	Passengers passengers=new Passengers("P01","jhvwfeiub",null,"elangovan","jhvsgvfwe",97845l,null);
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passengers));
    }
    
    @Test
    void should_throw_invaliddata_exception_when_passenger_id_isempty()
    {
    	Passengers passenge=new Passengers("","jhvwfeiub","mukesh","elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_psw_is_length_less()
    {
    	Passengers passenge=new Passengers("P01","jh","mukesh","elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_fn_isempty()
    {
    	Passengers passenge=new Passengers("P01","jh","","elangovan","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_ln_isempty()
    {
    	Passengers passenge=new Passengers("P01","jhjhveb33","Mukesh","","jhvsgvfwe",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_address_isempty()
    {
    	Passengers passenge=new Passengers("P01","jhjhveb33","Mukesh","Elangovan","",9784561234l,"mukesh@gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
    @Test
    void should_throw_invaliddata_exception_when_passenger_email_notmatch()
    {
    	Passengers passenge=new Passengers("P01","jhjhveb33","Mukesh","Elangovan","",9784561234l,"mukesh#gmail.com");
    	assertThrows(InvalidPassengerDataException.class,()->passengerServiceImpl.validatePassenger(passenge));
    }
}
