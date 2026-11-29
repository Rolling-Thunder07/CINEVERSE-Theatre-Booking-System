package cineverse.ui;

public class ShowOption {

    private int showId;
    private String showTime;
    private double ticketPrice;

    public ShowOption(int showId, String showTime, double ticketPrice) {
        this.showId = showId;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
    }

    public int getShowId() {
        return showId;
    }

    public String getShowTime() {
        return showTime;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    @Override
    public String toString() {
        return showTime + "  -  ₹" + ticketPrice;
    }
}