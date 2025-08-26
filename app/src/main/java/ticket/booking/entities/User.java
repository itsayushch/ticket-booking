package ticket.booking.entities;

import java.util.List;

public class User {
	private String name;
	private String password;
	private String hashedPassword;
	private List<Ticket> ticketsBooked;
	private String userID;

	public User(String name, String password, String hashedPassword, List<Ticket> ticketsBooked, String userID){
		this.name = name;
		this.password = password;
		this.hashedPassword = hashedPassword;
		this.ticketsBooked = ticketsBooked;
		this.userID = userID;
	}

	public User(){}

	public String getName() {
		return name;
	}

	public String getPassword(){
		return password;
	}

	public String getHashedPassword() {
		return hashedPassword;
	}

	public List<Ticket> getTicketsBooked() {
		return ticketsBooked;
	}

	public void printTickets(){
		for (Ticket ticket : ticketsBooked) {
			System.out.println(ticket.getTicketInfo());
		}
	}

	public String getUserID() {
		return userID;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setHashedPassword(String hashedPassword) {
		this.hashedPassword = hashedPassword;
	}

	public void setTicketsBooked(List<Ticket> ticketsBooked) {
		this.ticketsBooked = ticketsBooked;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}
}
