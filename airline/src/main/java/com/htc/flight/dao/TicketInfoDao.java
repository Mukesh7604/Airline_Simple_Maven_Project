package com.htc.flight.dao;

import java.util.List;

import com.htc.flight.model.TicketInfo;

public interface TicketInfoDao {
	boolean addTicketInfo(TicketInfo ticketInfo);
	boolean deleteTicket(String id);
	boolean updateTicket(TicketInfo ticketInfo);
	TicketInfo getTicket(int id);
	List<TicketInfo> getAllTicketInfo();
	List<TicketInfo> getAllTicketInfo(String passengersid);
}
