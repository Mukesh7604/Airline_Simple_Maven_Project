package com.htc.flight.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.flight.dao.FlightDao; // Use the interface
import com.htc.flight.exception.FlightAlreadyPresentException;
import com.htc.flight.exception.FlightNotFoundException;
import com.htc.flight.exception.IllegalArgException;
import com.htc.flight.model.Flight;

@ExtendWith(MockitoExtension.class)
class FlightServiceImplTest {

	 @InjectMocks
	    private FlightServiceImpl flightServiceImpl;

	    @Mock
	    private FlightDao flightDaoMock;

	    private Flight flight;

	    @BeforeEach
	    void setUp() {
	        flight = new Flight("F07", "A01", "AirIndia", "Chennai", "Delhi",
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 60, 100);
	    }

	    @Test
	    void should_create_flight_successfully_When_Correct_Input() throws IllegalArgException, FlightAlreadyPresentException, FlightNotFoundException {
	        when(flightDaoMock.getFlightById(flight.getFlightId())).thenReturn(null);
	        when(flightDaoMock.addFlight(flight)).thenReturn(true);

	        assertTrue(flightServiceImpl.createFlight(flight));
	    }

	    @Test
	    void should_create_flight_successfully_When_Incorrect_Input() throws IllegalArgException, FlightAlreadyPresentException, FlightNotFoundException {
	        when(flightDaoMock.getFlightById(flight.getFlightId())).thenReturn(null);
	        when(flightDaoMock.addFlight(flight)).thenReturn(false);

	        assertFalse(flightServiceImpl.createFlight(flight));
	    }

	    @Test
	    void should_throw_exception_when_flightId_already_exists() {
	        when(flightDaoMock.getFlightById(flight.getFlightId())).thenReturn(flight);

	        assertThrows(FlightAlreadyPresentException.class, () -> flightServiceImpl.createFlight(flight));
	    }

	    @Test
	    void should_throw_exception_when_invalid_flight() {
	        Flight invalidFlight = new Flight("F08", "", "AirIndia", "Chennai", "Delhi",
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 40, 100);

	        assertThrows(IllegalArgException.class, () -> flightServiceImpl.validateFlight(invalidFlight));
	    }

	    @Test
	    void should_return_flight_when_flightId_exists() throws FlightNotFoundException {
	        when(flightDaoMock.getFlightById("F07")).thenReturn(flight);

	        Flight foundFlight = flightServiceImpl.findFlightById("F07");

	        assertEquals(flight, foundFlight);
	    }

	    @Test
	    void should_throw_exception_when_flightId_not_found() {
	        when(flightDaoMock.getFlightById("F09")).thenReturn(null);

	        assertThrows(FlightNotFoundException.class, () -> flightServiceImpl.findFlightById("F09"));
	    }

	    @Test
	    void should_modify_flight_when_flight_exists() throws FlightNotFoundException {
	        when(flightDaoMock.getFlightById("F07")).thenReturn(flight);
	        when(flightDaoMock.updateFlight(flight)).thenReturn(true);

	        assertTrue(flightServiceImpl.modifyFlight(flight));
	    }

	    
	    @Test
	    void should_return_all_flights() {
	        List<Flight> flights = Arrays.asList(flight, new Flight("F08", "A02", "IndiGo", "Mumbai", "Bangalore",
	                LocalTime.of(10, 0), LocalTime.of(14, 0), 80, 150));

	        when(flightDaoMock.getAllFlight()).thenReturn(flights);

	        List<Flight> retrievedFlights = flightServiceImpl.findAllFlight();
	        assertEquals(2, retrievedFlights.size());
	    }

	    @Test
	    void should_remove_flight_when_flight_exists() throws FlightNotFoundException {
	        when(flightDaoMock.getFlightById("F07")).thenReturn(flight);
	        when(flightDaoMock.deleteFlight("F07")).thenReturn(true);

	        assertTrue(flightServiceImpl.removeFlight("F07"));
	    }
	    
	    @DisplayName(value = "airlin id is blank")
	    @Test
	    void should_throw_exception_when_airline_id_isblank()
	    {
	    	Flight flights= new Flight("F07", "  ", "AirIndia", "chennai", "delhi",
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 60, 100);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    
	    @DisplayName(value = "from location is null")
	    @Test
	    void should_throw_exception_when_from_locations_is_null()
	    {
	    	Flight flights= new Flight("F07", "A01", "AirIndia", null,"delhi",
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 60, 55);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    @DisplayName(value = "tolocation is null")
	    @Test
	    void should_throw_exception_when_to_locations_is_null()
	    {
	    	Flight flights= new Flight("F07", "A01", "AirIndia", "chennai", null,
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 60, 55);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    
	    @DisplayName(value = "flight count is less")
	    @Test
	    void should_throw_exception_when_seatcount_is_less()
	    {
	    	Flight flights= new Flight("F07", "A01", "AirIndia", "chennai", "delhi",
	                LocalTime.of(8, 30), LocalTime.of(12, 30), 60, 49);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    
	    @DisplayName(value = "time error")
	    @Test
	    void should_throw_exception_when_departure_and_arrivaltime_complexity()
	    {
	    	Flight flights= new Flight("F07", "A01", "AirIndia", "chennai", "delhi",
	                LocalTime.of(9, 30), LocalTime.of(8, 30), 60, 55);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    @DisplayName(value = "destination error")
	    @Test
	    void should_throw_exception_when_source_and_destinations_same()
	    {
	    	Flight flights= new Flight("F07", "A01", "AirIndia", "chennai", "cHennai",
	                LocalTime.of(8, 30), LocalTime.of(10, 30), 60, 55);
	    	
	    	assertThrows(IllegalArgException.class, ()->flightServiceImpl.validateFlight(flights));	
	    }
	    
	    
	    @Test
	    void should_return_false_when_modify_flight() throws FlightNotFoundException {
	    	when(flightDaoMock.getFlightById(flight.getFlightId())).thenReturn(flight);
	       when(flightDaoMock.updateFlight(flight)).thenReturn(false);
	       assertFalse(flightServiceImpl.modifyFlight(flight));
	    }
	    
	    
	 
	}
