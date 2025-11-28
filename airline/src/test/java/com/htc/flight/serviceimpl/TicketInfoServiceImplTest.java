package com.htc.flight.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.flight.dao.PassengersDao;
import com.htc.flight.dao.TicketInfoDao;
import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.exception.TicketAlreadyCancelledException;
import com.htc.flight.exception.TicketNotFoundExcepiton;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.model.Passengers;
import com.htc.flight.model.TicketInfo;
import com.htc.flight.service.FlightDetailsService;
import com.htc.flight.service.PassengersService;
import com.htc.flight.util.Status;

@ExtendWith(MockitoExtension.class)
class TicketInfoServiceImplTest {

    @InjectMocks
    private TicketInfoServiceImpl ticketInfoService;

    @Mock
    private TicketInfoDao ticketInfoDao;

    @Mock
    private FlightDetailsService flightDetailsService;

    @Mock
    private PassengersService passengersService;
    
    @Mock
    private PassengersDao passengersDaoMock;

    private TicketInfo ticketInfo;
    private FlightDetails flightDetails;
    private Passengers passenger;

    @BeforeEach
    void setUp() {
        Flight flight = new Flight("F123", "A320", "Air India", "Delhi", "Mumbai", null, null, 100, 5000);
        LocalDate departureDate = LocalDate.of(2025, 3, 5);
        
        flightDetails = new FlightDetails(flight, departureDate, 500.0, 100);
        
        ticketInfo = new TicketInfo();
        ticketInfo.setTicketId(1);
        ticketInfo.setFlight(flight);
        ticketInfo.setPassengers(passenger);
        ticketInfo.setStatus(Status.CONFIRMED);
        ticketInfo.setFlightDetails(flightDetails);

        passenger = new Passengers("P123", "John", "Doe", "john.doe@example.com", "123 Main St", 9876543210L, "password123");
    }

    @Test
    void should_book_ticket_successfully() throws FlightDetailsNotFoundException {
    	
        when(ticketInfoDao.addTicketInfo(ticketInfo)).thenReturn(true);
        when(flightDetailsService.modifyFlightDetails(any(FlightDetails.class))).thenReturn(true);

        boolean result = ticketInfoService.bookTicket(ticketInfo);

        assertTrue(result);
        assertEquals(99, flightDetails.getAvailableSeats());
        verify(ticketInfoDao,times(1)).addTicketInfo(ticketInfo);
        verify(flightDetailsService).modifyFlightDetails(flightDetails);
    }

    @Test
    void should_cancel_ticket_successfully() throws TicketNotFoundExcepiton, PassengerNotFoundException, FlightDetailsNotFoundException, TicketAlreadyCancelledException {
        
    	String passengerId = "P123";
        
        when(passengersService.findPassengerById(passengerId)).thenReturn(passenger);
        when(ticketInfoDao.getTicket(1)).thenReturn(ticketInfo);
        when(ticketInfoDao.updateTicket(ticketInfo)).thenReturn(true);
        when(flightDetailsService.modifyFlightDetails(flightDetails)).thenReturn(true);

        boolean result = ticketInfoService.cancelTicket(1, passengerId);

        assertTrue(result);
        assertEquals(Status.CANCELLED, ticketInfo.getStatus());
        assertEquals(101, flightDetails.getAvailableSeats());
        verify(ticketInfoDao).updateTicket(ticketInfo);
        verify(flightDetailsService).modifyFlightDetails(flightDetails);
    }

    
    @Test
    void should_find_ticket_by_id() throws TicketNotFoundExcepiton {
        when(ticketInfoDao.getTicket(1)).thenReturn(ticketInfo);

        TicketInfo result = ticketInfoService.findTicketById(1);

        assertNotNull(result);
        assertEquals(1, result.getTicketId());
        verify(ticketInfoDao).getTicket(1);
    }

    @Test
    void should_throw_exception_when_ticket_not_found() {
        when(ticketInfoDao.getTicket(1)).thenReturn(null);

        assertThrows(TicketNotFoundExcepiton.class, () -> ticketInfoService.findTicketById(1));
    }

    @Test
    void should_return_all_tickets() {
        List<TicketInfo> mockTickets = Arrays.asList(ticketInfo, new TicketInfo());
        when(ticketInfoDao.getAllTicketInfo()).thenReturn(mockTickets);

        List<TicketInfo> result = ticketInfoService.findAllTicketInfo();

        assertEquals(2, result.size());
        verify(ticketInfoDao).getAllTicketInfo();
    }

    @Test
    void should_return_all_tickets_by_passenger_id() {
        String passengerId = "P123";
        List<TicketInfo> mockTickets = Arrays.asList(ticketInfo);
        when(ticketInfoDao.getAllTicketInfo(passengerId)).thenReturn(mockTickets);

        List<TicketInfo> result = ticketInfoService.findAllTicketByPassId(passengerId);

        assertEquals(1, result.size());
        verify(ticketInfoDao).getAllTicketInfo(passengerId);
    }

    @Test
    void should_update_ticket_successfully() {
        when(ticketInfoDao.updateTicket(ticketInfo)).thenReturn(true);

        boolean result = ticketInfoService.updateTicketInfo(ticketInfo);

        assertTrue(result);
        verify(ticketInfoDao).updateTicket(ticketInfo);
    }
   
    @Test
    void should_return_false_when_bookticket_calls_addticket() throws FlightDetailsNotFoundException {
    	
    	when(ticketInfoDao.addTicketInfo(ticketInfo)).thenReturn(false);
    	assertFalse(ticketInfoService.bookTicket(ticketInfo));
    	verify(ticketInfoDao).addTicketInfo(ticketInfo);
    }
    @DisplayName(value = "cancel_return_false")
    @Test
    void should_return_false_when_cancelticket_calls_getpassenger() throws TicketNotFoundExcepiton, PassengerNotFoundException, FlightDetailsNotFoundException, TicketAlreadyCancelledException {
    	
    	when(passengersService.findPassengerById("P01")).thenReturn(null);
    	assertFalse(ticketInfoService.cancelTicket(ticketInfo.getTicketId(), "P01"));
    	
    }
    
    @Test
    void should_throw_exception_when_ticket_Already_cancelled() throws PassengerNotFoundException, TicketNotFoundExcepiton
    {
    	ticketInfo.setStatus(Status.CANCELLED); 
    	when(passengersService.findPassengerById(passenger.getProfileId())).thenReturn(passenger);
    	when(ticketInfoDao.getTicket(ticketInfo.getTicketId())).thenReturn(ticketInfo);
    	assertThrows(TicketAlreadyCancelledException.class, ()->ticketInfoService.cancelTicket(ticketInfo.getTicketId(),passenger.getProfileId()));
    	
    }
    
    
    

}
