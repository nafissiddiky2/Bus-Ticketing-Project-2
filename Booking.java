public class Booking {
    private int bookingId;
    private int busNo;
    private String passengerName;
    private int seatsBooked;

    public Booking(int bookingId, int busNo, String passengerName, int seatsBooked) {
        this.bookingId = bookingId;
        this.busNo = busNo;
        this.passengerName = passengerName;
        this.seatsBooked = seatsBooked;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getBusNo() {
        return busNo;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }
}