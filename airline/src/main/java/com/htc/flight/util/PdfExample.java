package com.htc.flight.util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import com.htc.flight.model.TicketInfo;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class PdfExample {
	  
	public static void getBookedTicketsByPassengerId(List<TicketInfo> ticketInfoList, String passengerId) {
        if (ticketInfoList == null || ticketInfoList.isEmpty()) {
            System.out.println("No tickets found for this passenger.");
            return;
        }

        try {
            // Define file path
            String filePath = "E:\\excelFiles\\pdftest\\Passenger_" + passengerId + "_Tickets.pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(new File(filePath)));

            document.open();

            // Add title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            document.add(new Paragraph("Flight Tickets for Passenger ID: " + passengerId, titleFont));
            document.add(new Paragraph("--------------------------------------------------\n"));

            // Create table with headers
            PdfPTable table = new PdfPTable(5); // 5 Columns for Ticket Details
            table.addCell("Ticket ID");
            table.addCell("Flight ID");
            table.addCell("Departure Date");
            table.addCell("Status");
            table.addCell("Passenger ID");

            // Iterate through the ticket list and add data to the table
            for (TicketInfo ticket : ticketInfoList) {
                table.addCell(String.valueOf(ticket.getTicketId()));
                table.addCell(ticket.getFlight().getFlightId());
                table.addCell(ticket.getFlightDetails().getFlightDepartureDate().toString());
                table.addCell(ticket.getStatus().toString());
                table.addCell(ticket.getPassengers().getProfileId());
            }

            document.add(table);

            // Add a final message
            document.add(new Paragraph("\nThank you for choosing our airline!"));

            document.close();

            System.out.println("Ticket PDF generated successfully: " + filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	  
		  public static void generateTicketPdf(TicketInfo ticketInfo) {
			    try {
			    	
			        // Define file path
			        String filePath ="E:\\excelFiles\\pdftest\\pdfsample.pdf" ;
			        Document document = new Document();
			        PdfWriter.getInstance(document, new FileOutputStream(new File(filePath)));

			        document.open();
			        
			        // Add title
			        Font titleFont = FontFactory.getFont(FontFactory.SYMBOL, 18);
			        document.add(new Paragraph("Flight Ticket", titleFont));
			        document.add(new Paragraph("--------------------------------------------------"));

			        // Create table with ticket details
			        PdfPTable table = new PdfPTable(2);
			        table.addCell("Ticket ID");
			        table.addCell(String.valueOf(ticketInfo.getTicketId()));
			        table.addCell("Passenger ID");
			        table.addCell(ticketInfo.getPassengers().getProfileId());
			        table.addCell("Flight ID");
			        table.addCell(ticketInfo.getFlight().getFlightId());
			        table.addCell("Departure Date");
			        table.addCell(ticketInfo.getFlightDetails().getFlightDepartureDate().toString());
			        table.addCell("Status");
			        table.addCell(ticketInfo.getStatus().toString());

			        document.add(table);
			        
			        // Add final message
			        document.add(new Paragraph("\nThank you for choosing our airline!"));
			        
			        document.close();
			        
			        System.out.println("Ticket PDF generated successfully: " + filePath);
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			}
	  
	}
