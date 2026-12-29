package ticket.booking.entities;

import java.util.List;

public class User {

    private String name;
    private String password;
    private String hashedpassword;
    private List<Ticket> ticketsbooked;
    private String userId;

    public User(String name, String password, String hashedpassword, List<Ticket> ticketsbooked, String userId) {
        this.name = name;
        this.password = password;
        this.hashedpassword = hashedpassword;
        this.ticketsbooked = ticketsbooked;
        this.userId = userId;
    }

    public User(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashedpassword() {
        return hashedpassword;
    }

    public void setHashedpassword(String hashedpassword) {
        this.hashedpassword = hashedpassword;
    }

    public List<Ticket> getTicketsbooked() {
        return ticketsbooked;
    }

    public void setTicketsbooked(List<Ticket> ticketsbooked) {
        this.ticketsbooked = ticketsbooked;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void printTickets() {
        if (ticketsbooked.isEmpty()) {
            System.out.println("No tickets booked.");
        } else {
            System.out.println("Tickets booked by " + name + ":");
            for (Ticket ticket : ticketsbooked) {
                System.out.println(ticket);
            }
        }
    }
}








