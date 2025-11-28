package com.htc.flight.model;

import java.time.LocalTime;
import java.util.Objects;

public class Flight {
	private String flightId;
	private String airlineId;
	private String airlineName;
	private String fromLocation;
	private String toLocation;
	private LocalTime departureTime;
	private LocalTime arivalTime;
	private double duration;
	private int totalSeats;
	
	public Flight(String flightId, String airlineId, String airlineName, String fromLocation, String toLocation,
			LocalTime departureTime, LocalTime arivalTime, double duration, int totalSeats) {
		super();
		this.flightId = flightId;
		this.airlineId = airlineId;
		this.airlineName = airlineName;
		this.fromLocation = fromLocation;
		this.toLocation = toLocation;
		this.departureTime = departureTime;
		this.arivalTime = arivalTime;
		this.duration = duration;
		this.totalSeats = totalSeats;
	}
	
	public Flight() {
		super();
	}



	public String getFlightId() {
		return flightId;
	}
	public void setFlightId(String flightId) {
		this.flightId = flightId;
	}
	public String getAirlineId() {
		return airlineId;
	}
	public void setAirlineId(String airlineId) {
		this.airlineId = airlineId;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getFromLocation() {
		return fromLocation;
	}
	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}
	public String getToLocation() {
		return toLocation;
	}
	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}
	public LocalTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalTime departureTime) {
		this.departureTime = departureTime;
	}
	public LocalTime getArivalTime() {
		return arivalTime;
	}
	public void setArivalTime(LocalTime arivalTime) {
		this.arivalTime = arivalTime;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}



	@Override
	public String toString() {
		return "Flight [flightId=" + flightId + ", airlineId=" + airlineId + ", airlineName=" + airlineName
				+ ", fromLocation=" + fromLocation + ", toLocation=" + toLocation + ", departureTime=" + departureTime
				+ ", arivalTime=" + arivalTime + ", duration=" + duration +"hrs"+ ", totalSeats=" + totalSeats + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(flightId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Flight other = (Flight) obj;
		return Objects.equals(flightId, other.flightId);
	}

	
	
	
	
}