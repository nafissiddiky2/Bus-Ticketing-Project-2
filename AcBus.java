public class AcBus {
    private int acBusNo;
    private String acBusName;
    private String acRoute;
    private int acTotalSeats;
    private int acAvailableSeats;
    private int acRent;
    private int AcavailableSeats;

    public AcBus(int acBusNo, String acBusName, String acRoute, int acTotalSeats, int acRent) {
        this.acBusNo = acBusNo;
        this.acBusName = acBusName;
        this.acRoute = acRoute;
        this.acTotalSeats = acTotalSeats;
        this.acAvailableSeats = acTotalSeats;
        this.acRent = acRent;
    }

    public int getAcavailableSeats() {
        return AcavailableSeats;

    }

    public void setAcavailableSeats(int acavailableSeats) {
        AcavailableSeats = acavailableSeats;

    }

    public int getAcBusNo() {
        return acBusNo;
    }

    public String getAcBusName() {
        return acBusName;
    }

    public String getAcRoute() {
        return acRoute;
    }

    public int getAcTotalSeats() {
        return acTotalSeats;
    }

    public int getAcAvailableSeats() {
        return acAvailableSeats;
    }

    public int getAcRent() {
        return acRent;
    }

    public void setAcAvailableSeats(int acAvailableSeats) {
        this.acAvailableSeats = acAvailableSeats;
    }

    public void setAcRent(int acRent) {
        this.acRent = acRent;
    }

}
