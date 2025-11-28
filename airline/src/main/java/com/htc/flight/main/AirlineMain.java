package com.htc.flight.main;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

import com.htc.flight.dao.FlightDao;
import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.dao.PassengersDao;
import com.htc.flight.dao.TicketInfoDao;
import com.htc.flight.daoimpl.FlightDaoImpl;
import com.htc.flight.daoimpl.FlightDetailsDaoimpl;
import com.htc.flight.daoimpl.PassengersDaoImpl;
import com.htc.flight.daoimpl.TicketInfoDaoImpl;
import com.htc.flight.exception.FlightAlreadyPresentException;
import com.htc.flight.exception.FlightDetailsNotFoundException;
import com.htc.flight.exception.FlightNotFoundException;
import com.htc.flight.exception.IllegalArgException;
import com.htc.flight.exception.InvalidPassengerDataException;
import com.htc.flight.exception.PassengerAlreadyFoundException;
import com.htc.flight.exception.PassengerNotFoundException;
import com.htc.flight.exception.TicketAlreadyCancelledException;
import com.htc.flight.exception.TicketNotFoundExcepiton;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.model.Passengers;
import com.htc.flight.model.TicketInfo;
import com.htc.flight.service.FlightDetailsService;
import com.htc.flight.service.FlightService;
import com.htc.flight.service.PassengersService;
import com.htc.flight.service.TicketInfoService;
import com.htc.flight.serviceimpl.FlightDetailServiceImpl;
import com.htc.flight.serviceimpl.FlightServiceImpl;
import com.htc.flight.serviceimpl.PassengerServiceImpl;
import com.htc.flight.serviceimpl.TicketInfoServiceImpl;
import com.htc.flight.util.PdfExample;
import com.htc.flight.util.Status;
//uk
public class AirlineMain {
	public static void main(String[] args) {

		FlightService flightService = new FlightServiceImpl();
		FlightDetailsService flightDetailsService = new FlightDetailServiceImpl();
		TicketInfoService ticketInfoService = new TicketInfoServiceImpl();
		PassengersService passengersService = new PassengerServiceImpl();

		System.out.println("Enter your choice :");
		Scanner scanner = new Scanner(System.in);
		String choice;
		do {
			System.out.println("Enter " + "1-create flight \n" 
					+ "2-List of Filight \n" 
					+ "3-find flight by id \n"
					+ "4-addflight details \n" 
					+ "5-add passenger \n" 
					+ "6-find passenger by id \n"
					+ "7-get flightdetails \n" 
					+ "8-book ticket \n"
					+ "9-find ticket by passenger id");
			System.out.println("Enter Your Choice");
			choice = scanner.nextLine();
			switch (choice) {
			case "1":
				try {
					System.out.println("Enter flightId");
					String flightId = scanner.nextLine();
					System.out.println("Enter AirlineId");
					String Airline = scanner.nextLine();
					System.out.println("Enter AirlineName");
					String AirlineName = scanner.nextLine();
					System.out.println("Enter fromLocation");
					String fromLocation = scanner.nextLine();
					System.out.println("Enter toLocation");
					String toLocation = scanner.nextLine();
					System.out.println("Enter departureTime");
					LocalTime departureTime = LocalTime.parse(scanner.nextLine());
					System.out.println("Enter arraivalTime");
					LocalTime arraivalTime = LocalTime.parse(scanner.nextLine());
					double duration = departureTime.until(arraivalTime, ChronoUnit.MINUTES) / 60;
					System.out.println(duration);
					System.out.println("Enter totalSeats");
					int totalSeats = Integer.parseInt(scanner.nextLine());
					if (flightService.createFlight(new Flight(flightId, Airline, AirlineName, fromLocation, toLocation,
							departureTime, arraivalTime, duration, totalSeats))) {
						System.out.println("Flight Added Succesfully");
					}
				} catch (IllegalArgException | FlightAlreadyPresentException | FlightNotFoundException e) {
					e.printStackTrace();
					System.out.println(e.getMessage());
				}
				break;
			case "2":
				System.out.println("List of Flight");
				List<Flight> flightList = flightService.findAllFlight();
				flightList.stream().forEach(System.out::println);
				break;
			case "3":
				System.out.println("Enter flight id");
				String id = scanner.nextLine();
				Flight f;
				try {
					f = flightService.findFlightById(id);
					System.out.println(f);
				} catch (FlightNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				break;
			case "4":
				System.out.println("Adding Flight Details");
				System.out.println("Enter Flight Id");
				String flightid1 = scanner.nextLine();
				Flight fli;
				try {
					fli = flightService.findFlightById(flightid1);
					System.out.println("Enter Departure Date ");
					LocalDate departureDate = LocalDate.parse(scanner.nextLine());
					System.out.println("Enter Price");
					double price = Double.parseDouble(scanner.nextLine());
					System.out.println("Enter the Available Seats");
					int seats = Integer.parseInt(scanner.nextLine());
					if (flightDetailsService.addFlight(new FlightDetails(fli, departureDate, price, seats))) {
						System.out.println("flight details added succesfully");
					}
				} catch (  FlightNotFoundException e) {
					
					e.printStackTrace();
				}
				
				break;
			case "5":
				System.out.println("Adding Passenger");
				System.out.println("Enter profileId");
				String profileId = scanner.nextLine();
				System.out.println("Enter password");
				String password = scanner.nextLine();
				System.out.println("Enter firstName");
				String firstName = scanner.nextLine();
				System.out.println("Enter lastName");
				String lastName = scanner.nextLine();
				System.out.println("Enter address");
				String address = scanner.nextLine();
				System.out.println("Enter telNo");
				long telNo = Long.valueOf(scanner.nextLine());
				System.out.println("Enter emailId");
				String emailId = scanner.nextLine();
				try {
					if (passengersService.registerPassenger(
							new Passengers(profileId, password, firstName, lastName, address, telNo, emailId))) {
						System.out.println("Passenger Registered succesfully");
					}
				} catch (InvalidPassengerDataException | PassengerAlreadyFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case "6":
				System.out.println("Enter Passenger Id");
				String passengerId = scanner.nextLine();
				try {
					System.out.println(passengersService.findPassengerById(passengerId));
				} catch (PassengerNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case "7":
				String flightid = scanner.nextLine();
				try {
				Flight flight = flightService.findFlightById(flightid);
				System.out.println("Ente the Date ");
				LocalDate date = LocalDate.parse(scanner.nextLine());
				
					System.out.println(flightDetailsService.findFlightDetailsId(flight, date));
				} catch (FlightDetailsNotFoundException | FlightNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case "8":
				System.out.println("Book Ticket");
				System.out.println("Enter passenger Id");
				String passengerid = scanner.nextLine();
				try {
					Passengers passengers;
					passengers = passengersService.findPassengerById(passengerid);
					System.out.println("Enter Flight id ");
					String flightids = scanner.nextLine();
					Flight flight2 = flightService.findFlightById(flightids);
					System.out.println("Enter Date");
					String dates = scanner.nextLine();
					LocalDate date2 = LocalDate.parse(dates);
					FlightDetails flightDetails;
					flightDetails = flightDetailsService.findFlightDetailsId(flight2, date2);
					if (ticketInfoService.bookTicket(new TicketInfo(passengers, flight2, flightDetails, Status.CONFIRMED))) {
						System.out.println("Booked");
					} else {
						System.out.println("Not Booked");
					}
				} catch (FlightDetailsNotFoundException | PassengerNotFoundException | FlightNotFoundException e) {
					e.printStackTrace();
				}
				break;
			case "9":
				System.out.println("Find passengers ticket");
				String passengersid = scanner.nextLine();
				List<TicketInfo> ticketInfos = ticketInfoService.findAllTicketByPassId(passengersid);
				ticketInfos.stream().forEach(System.out::println);
				break;
			case "10":
				System.out.println("cancel Ticket");
				System.out.println("enter ticket id");
				String ticket = scanner.nextLine();
				int ticketid = Integer.parseInt(ticket);
				System.out.println("Enter Passenger id");
				String passid = scanner.nextLine();
				try {
					if (ticketInfoService.cancelTicket(ticketid, passid)) {
						System.out.println("Flight Cancelled");
					} else {
						System.out.println("not canceled");
					}
				} catch (TicketNotFoundExcepiton |PassengerNotFoundException | FlightDetailsNotFoundException | TicketAlreadyCancelledException e) {
					e.printStackTrace();
				}
				break;
			case "11":
				try {
					int ticketId=Integer.parseInt(scanner.nextLine());
					System.out.println(ticketInfoService.findTicketById(ticketId));

				} catch (TicketNotFoundExcepiton e) {
					e.printStackTrace();
				}
				break;
			case "12":
				if (flightDetailsService.removeFlightDetails("F03", LocalDate.of(2025, 02, 02)))
				{
					System.out.println("success");
				}
				else {
					System.out.println("error");
				}
				break;
			case "13":
			 List<TicketInfo> ticketInfos2=	ticketInfoService.findAllTicketByPassId("P02");
			 PdfExample.getBookedTicketsByPassengerId(ticketInfos2, "P02");
			
				break;
			case "q":
				System.out.println("End--");
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		} while (!choice.equalsIgnoreCase("q"));
	}
}
