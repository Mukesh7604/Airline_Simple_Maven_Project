package com.htc.flight.model;

import java.time.LocalDate;
import java.util.Objects;

import com.htc.flight.util.Status;

public class TicketInfo {
	 private int ticketId;
	 private Passengers passengers;
	 private Flight flight;
	 private FlightDetails flightDetails;
	 private Status status;
	 
	 public TicketInfo() {
			super();
		}
	public TicketInfo(Passengers passengers, Flight flight, FlightDetails flightDetails, Status status) {
		super();
		this.passengers = passengers;
		this.flight = flight;
		this.flightDetails = flightDetails;
		this.status = status;
	}
	public TicketInfo(int ticketId, Passengers passengers, Flight flight, FlightDetails flightDetails, Status status) {
		super();
		this.ticketId = ticketId;
		this.passengers = passengers;
		this.flight = flight;
		this.flightDetails = flightDetails;
		this.status = status;
	}
	
	public TicketInfo(int i, String string, String string2, LocalDate of, Status confirmed) {
		// TODO Auto-generated constructor stub
	}
	public int getTicketId() {
		return ticketId;
	}
	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}
	public Passengers getPassengers() {
		return passengers;
	}
	public void setPassengers(Passengers passengers) {
		this.passengers = passengers;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public FlightDetails getFlightDetails() {
		return flightDetails;
	}
	public void setFlightDetails(FlightDetails flightDetails) {
		this.flightDetails = flightDetails;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "TicketInfo [ticketId=" + ticketId + ", passengers=" + passengers.getProfileId() + ", flight=" + flight.getFlightId()
				+ ", flightDetails=" + flightDetails.getFlightDepartureDate() + ", status=" + status + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(passengers, ticketId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TicketInfo other = (TicketInfo) obj;
		return Objects.equals(passengers, other.passengers) && ticketId == other.ticketId;
	}
	 
	 
}
