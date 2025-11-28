package com.htc.flight.serviceimpl;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;

@ExtendWith(MockitoExtension.class)
class FlightDetailServiceImplTest {

    @InjectMocks
    private FlightDetailServiceImpl flightDetailServiceImpl;

    @Mock
    private FlightDetailsDao flightDetailsDaoMock;

    private Flight flight;
    private FlightDetails flightDetails;
    private LocalDate departureDate;

    @BeforeEach
    void setUp() {
        flight = new Flight("F123", "A320", "Air India", "Delhi", "Mumbai", null, null, 100, 5000);
        departureDate = LocalDate.of(2025, 3, 5);
        flightDetails = new FlightDetails(flight, departureDate, 500.0,100);
    }

    @Test
    void should_return_true_when_flight_added() {
        when(flightDetailsDaoMock.addFlightDetails(flightDetails)).thenReturn(true);
        
        assertTrue(flightDetailServiceImpl.addFlight(flightDetails));
    }

    @Test
    void should_return_false_when_flight_added() {
        when(flightDetailsDaoMock.addFlightDetails(flightDetails)).thenReturn(false);
        
        assertFalse(flightDetailServiceImpl.addFlight(flightDetails));
    }
    
    @Test
    void should_throw_exception_when_add_flightdetails_price()
    {
        FlightDetails f2=new FlightDetails(flight,departureDate,-1.0,89);
    	assertThrows(IllegalArgumentException.class, ()->flightDetailServiceImpl.addFlight(f2));
    }
    @Test
    void should_throw_exception_when_add_flightdetails_AvailSeats()
    {
        FlightDetails f2=new FlightDetails(flight,departureDate,5000.0,-1);
    	assertThrows(IllegalArgumentException.class, ()->flightDetailServiceImpl.addFlight(f2));
    }

   
    @Test
    void should_return_flightDetails_when_valid_flight_and_date_given() throws FlightDetailsNotFoundException {
        when(flightDetailsDaoMock.getFlightDetailsId(flight, departureDate)).thenReturn(flightDetails);

        FlightDetails result = flightDetailServiceImpl.findFlightDetailsId(flight, departureDate);

        assertEquals(flightDetails, result);
    }
    @Test
    void should_throw_exception_when_flightDetails_not_found() {
        when(flightDetailsDaoMock.getFlightDetailsId(flight, departureDate)).thenReturn(null);

        assertThrows(FlightDetailsNotFoundException.class, 
                     () -> flightDetailServiceImpl.findFlightDetailsId(flight, departureDate));
    }

    @Test
    void should_return_true_when_flightDetails_updated() throws FlightDetailsNotFoundException {
        when(flightDetailsDaoMock.getFlightDetailsId(flight, departureDate)).thenReturn(flightDetails);
        when(flightDetailsDaoMock.updateFlightDetails(flightDetails)).thenReturn(true);

        assertTrue(flightDetailServiceImpl.modifyFlightDetails(flightDetails));
    }

    @Test
    void should_throw_exception_when_updating_non_existing_flightDetails() {
        when(flightDetailsDaoMock.getFlightDetailsId(flight, departureDate)).thenReturn(null);

        assertThrows(FlightDetailsNotFoundException.class, 
                     () -> flightDetailServiceImpl.modifyFlightDetails(flightDetails));
    }
    
    @Test
    void should_throw_exception_when_modifyFlightdetails()
    {
    	FlightDetails f=new FlightDetails(flight,departureDate,5000.0,-1);
    	
    	
    	assertThrows(IllegalArgumentException.class,()-> flightDetailServiceImpl.modifyFlightDetails(f));
    }
    
    @Test
    void should_return_true_when_remove_flightdetails_called()
    {
    	when(flightDetailsDaoMock.deleteFlightDetails("F01", departureDate)).thenReturn(true);
    	
    	assertTrue(flightDetailServiceImpl.removeFlightDetails("F01", departureDate));
    }
    @Test
    void should_return_false_when_remove_flightdetails_called()
    {
    	when(flightDetailsDaoMock.deleteFlightDetails("F01", departureDate)).thenReturn(false);
    	
    	assertFalse(flightDetailServiceImpl.removeFlightDetails("F01", departureDate));
    }
    
}
