package com.htc.flight.util;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DButil {
	// FLight
	public static final String CREATEFLIGHT = "INSERT INTO flight (flightId,airlineId,airlineName,fromLocation,toLocation,departureTime,arrivalTime,duration,totalSeats) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	public static final String UPDATEFLIGHT = "UPDATE flight SET airline_id = ?, airline_name = ?, from_location = ?, departure_time=?, arrival_time=?,duration=?,total_seats=?  WHERE flight_id = ?";
	public static final String DELETEFLIGHT = "DELETE FROM flight WHERE flight_id = ?";
	public static final String SELECTBYFLIGHTID = "SELECT flightId,airlineId,airlineName,fromLocation,toLocation,departureTime,arrivalTime,duration,totalSeats FROM flight WHERE flightId = ?";
	public static final String SELECTFLIGHT = "SELECT flightId,airlineId,airlineName,fromLocation,toLocation,departureTime,arrivalTime,duration,totalSeats FROM flight ";
	// flight details
	public static final String ADDFLIGHTDETAIL = "INSERT INTO flightdetails(flightId,flightDepartureDate,price,availableSeats) VALUES(?, ?, ?, ?)";
	public static final String SELECTFLIGHTDETAILBYIDDATE = "SELECT flightId,flightDepartureDate,price,availableSeats FROM flightdetails WHERE flightId=? AND flightDepartureDate=? ";
	public static final String UPDATEFLIGHTDETAILS = "UPDATE flightdetails SET availableSeats =? WHERE flightId = ? AND flightDepartureDate = ?"; // system
	public static final String DELETEFLIGHTDETAILS="DELETE FROM flightdetails WHERE flightId= ? AND flightDepartureDate=?";
	// passengers
	public static final String REGISTERPASSENGERS = "INSERT INTO passengers(profileId, password, firstName, lastName, address, phNo, emailId) VALUES(?, ?, ?, ?, ?, ?, ?)";
	public static final String SELECTPASSENGERBYID = "SELECT profileId, password, firstName, lastName, address, phNo, emailId FROM passengers WHERE profileId=?";
	// book ticket
	public static final String BOOKTICKET = "INSERT INTO ticketinfo (profileId, flightId, flightDepartureDate, status) VALUES (?, ?, ?, ?)";
	public static final String FINDTICKETBYPASSENGERSID = "SELECT ticketId, profileId, flightId, flightDepartureDate, status FROM ticketinfo WHERE profileId=?";
	public static final String FINDTICKETBYTICKETID = "SELECT ticketId, profileId, flightId, flightDepartureDate, status FROM ticketinfo WHERE ticketId=?";
	public static final String UPDATETICKETSBYID = " UPDATE ticketinfo SET status=? WHERE ticketId=?";
	public static final String GETALLTICKET="SELECT ticketId, profileId, flightId, flightDepartureDate, status FROM ticketinfo";
	public static Properties prop = new Properties();

	public static Connection getConnection() {
		try {
			Class.forName(getProp().getProperty("drivername"));
			return DriverManager.getConnection(getProp().getProperty("url"), getProp().getProperty("username"),
					getProp().getProperty("password"));
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public static Properties getProp() {
		try (InputStream input = DButil.class.getClassLoader().getResourceAsStream("db.properties")) {
			prop.load(input);

		} catch (IOException ex) {
			ex.printStackTrace();
		}
		return prop;
	}

}
