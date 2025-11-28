package com.htc.flight.serviceimpl;

import java.util.List;

import com.htc.flight.dao.FlightDao;
import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.dao.TicketInfoDao;
import com.htc.flight.daoimpl.FlightDaoImpl;
import com.htc.flight.daoimpl.FlightDetailsDaoimpl;
import com.htc.flight.daoimpl.TicketInfoDaoImpl;
import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.exception.TicketAlreadyCancelledException;
import com.htc.flight.exception.TicketNotFoundExcepiton;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.model.TicketInfo;
import com.htc.flight.service.FlightDetailsService;
import com.htc.flight.service.PassengersService;
import com.htc.flight.service.TicketInfoService;
import com.htc.flight.util.PdfExample;
import com.htc.flight.util.Status;

public class TicketInfoServiceImpl implements TicketInfoService{
	
	private TicketInfoDao ticketInfoDao;
	private FlightDetailsService flightDetailsService;
	
	private PassengersService passengersService;
	
	public TicketInfoServiceImpl()
	{
		ticketInfoDao=new TicketInfoDaoImpl();
		flightDetailsService=new FlightDetailServiceImpl();
		passengersService=new PassengerServiceImpl();
	}
	@Override
	public boolean bookTicket(TicketInfo ticketInfo) throws FlightDetailsNotFoundException {
		 if (ticketInfoDao.addTicketInfo(ticketInfo)) {
			 
			 TicketInfo savedTicket = findAllTicketInfo().getLast();
		        FlightDetails flightDetails = ticketInfo.getFlightDetails();
		        flightDetails.setAvailableSeats(flightDetails.getAvailableSeats() - 1);
		        boolean updated=flightDetailsService.modifyFlightDetails(flightDetails);
		        if(updated)
		        {
		        PdfExample.generateTicketPdf(savedTicket);
		        }
		        return updated;
		    }
		    return false;
		}
	@Override
	public boolean cancelTicket(int id,String pid) throws TicketNotFoundExcepiton, PassengerNotFoundException, FlightDetailsNotFoundException, TicketAlreadyCancelledException {		
	if(	passengersService.findPassengerById(pid)!=null)
	{
		TicketInfo ticketInfo=findTicketById(id);
		if(ticketInfo.getStatus()!=Status.CANCELLED) {
		ticketInfo.setStatus(Status.CANCELLED);
		   if( ticketInfoDao.updateTicket(ticketInfo))
		   {
			 FlightDetails flightDetails=  ticketInfo.getFlightDetails();
			 int seatsCount= flightDetails.getAvailableSeats()+1;
			 flightDetails.setAvailableSeats(seatsCount);			 
			 return flightDetailsService.modifyFlightDetails(flightDetails);
		   }
		}
		throw new TicketAlreadyCancelledException("Ticket Already Cancelled");
	}			
	return false;
	}
	
	@Override
	public TicketInfo findTicketById(int id) throws TicketNotFoundExcepiton {
		TicketInfo ticket = ticketInfoDao.getTicket(id);
	    
	    if (ticket != null) {
	        return ticket;
	    } 
	    throw new TicketNotFoundExcepiton("Ticket with ID " + id + " not found.");
	}

	@Override
	public List<TicketInfo> findAllTicketInfo() {
		return ticketInfoDao.getAllTicketInfo();
	}
	@Override
	public List<TicketInfo> findAllTicketByPassId(String id) {
		return ticketInfoDao.getAllTicketInfo(id);
	}
	@Override
	public boolean updateTicketInfo(TicketInfo ticketInfo) {
		
		return ticketInfoDao.updateTicket(ticketInfo);
	}

}
