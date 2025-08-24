public class Bus {
    private int busNo;
    private String busName;
    private String route;
    private int totalSeats;
    private int availableSeats;
    private int rent;

    public Bus(int busNo, String busName, String route, int totalSeats, int rent) {
        this.busNo = busNo;
        this.busName = busName;
        this.route = route;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.rent = rent;
    }

    public int getBusNo() {
        return busNo;
    }

    public String getBusName() {
        return busName;
    }

    public String getRoute() {
        return route;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public int getRent() {
        return rent;
    }


    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setRent(int rent) {
        this.rent = rent;
    }


}