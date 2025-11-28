package com.htc.flight.service;

import java.util.List;

import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.exception.TicketAlreadyCancelledException;
import com.htc.flight.exception.TicketNotFoundExcepiton;
import com.htc.flight.model.TicketInfo;

public interface TicketInfoService {
	boolean bookTicket(TicketInfo ticketInfo) throws FlightDetailsNotFoundException;
	boolean cancelTicket(int id,String passengerId) throws TicketNotFoundExcepiton, PassengerNotFoundException, FlightDetailsNotFoundException, TicketAlreadyCancelledException;
	TicketInfo findTicketById(int id) throws TicketNotFoundExcepiton;
	List<TicketInfo> findAllTicketInfo();
	List<TicketInfo> findAllTicketByPassId(String id);
	boolean updateTicketInfo(TicketInfo ticketInfo);
}
