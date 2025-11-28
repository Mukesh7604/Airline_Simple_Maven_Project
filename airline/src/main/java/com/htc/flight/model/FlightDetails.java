package com.htc.flight.model;

import java.time.LocalDate;
import java.util.Objects;

public class FlightDetails {
	private Flight flight;
	private LocalDate flightDepartureDate;
	private double price;
	private int availableSeats;
	public FlightDetails(Flight flight, LocalDate flightDepartureDate, double price, int availableSeats) {
		super();
		this.flight = flight;
		this.flightDepartureDate = flightDepartureDate;
		this.price = price;
		this.availableSeats = availableSeats;
	}
	public FlightDetails() {
		super();
	}
	public FlightDetails(Flight flight) {
		// TODO Auto-generated constructor stub
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public LocalDate getFlightDepartureDate() {
		return flightDepartureDate;
	}
	public void setFlightDepartureDate(LocalDate flightDepartureDate) {
		this.flightDepartureDate = flightDepartureDate;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	@Override
	public String toString() {
		return "FlightDetails [flight=" + flight.getFlightId() + ", flightDepartureDate=" + flightDepartureDate + ", price=" + price
				+ ", availableSeats=" + availableSeats + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(flight, flightDepartureDate);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FlightDetails other = (FlightDetails) obj;
		return Objects.equals(flight, other.flight) && Objects.equals(flightDepartureDate, other.flightDepartureDate);
	}
	
	
	
}
