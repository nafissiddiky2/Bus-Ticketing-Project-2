import java.util.ArrayList;
import java.util.Scanner;

public class App {
    static ArrayList<Bus> buses = new ArrayList<>();
    static ArrayList<AcBus> Acbuses = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static int bookingCount = 20100001;
    static Scanner in = new Scanner(System.in);
    static Data D = new Data();

    static String Entered_Password;

    public static void main(String[] args) {
        initializeBuses();
        initializeAcBuses();
        int tem = 0;
        while (tem == 0) {
            showMainMenu();
            int choice = in.nextInt();
            in.nextLine();

            switch (choice) {
                case 1:
                    viewBuses();
                    viewAcBuses();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    cancelBooking();
                    break;
                case 5:
                    adminFunctions();
                    break;
                case 6:
                    System.out.println(ColorCode.BackgroundCyan
                            + "\n                                                  Thank you, Exiting The Program..."
                            + ColorCode.Reset);
                    tem = 1;
                    break;
                default:
                    System.out.println(ColorCode.BackgroundBrightRed + ColorCode.Yellow
                            + "\n                                       Invaild Option, Try Again!" + ColorCode.Reset);
            }
        }
    }

    static void showMainMenu() {
        System.out.println(ColorCode.BackgroundBlue
                + "\n==================================================== Bus Tecketing System ===============================================\n");
        System.out.println(ColorCode.Green + "\n    1. Check bus list.");
        System.out.println("\n        2. Book tickets.");
        System.out.println("\n            3. View bookings.");
        System.out.println("\n                4. Cancell Booking.");
        System.out.println("\n                    5. Admin Function.");
        System.out.println("\n                        6. Exit from the function.");
        System.out.print("\n\n                  Choose any option: " + ColorCode.Reset);
    }

    static void initializeBuses() {
        buses.add(new Bus(1001, "AFM Express", "Dhaka - Rangpur", 40, 800));
        buses.add(new Bus(1002, "Lemon Line", "Dhaka - Cox-Bazzer", 35, 1000));
        buses.add(new Bus(1003, "S.N.Experess", "Dhaka - Satkhira", 45, 650));
    }

    static void initializeAcBuses() {
        Acbuses.add(new AcBus(2001, "Beach Voyger ", "Dhaka-Cox Bazzer", 42, 2600));
        Acbuses.add(new AcBus(2002, "Mountain Experess", "Dhaka-Rangamati", 42, 1800));
        Acbuses.add(new AcBus(2003, "S.N.Experess", "Dhaka-Satkhira", 42, 1200));
    }

    static void viewBuses() {
        System.out.println(ColorCode.BackgroundCyan
                + "\n===================================== List of Available Busness Class Buses =========================================="
                + ColorCode.Reset);
        System.out.println(ColorCode.BrightGreen
                + "---------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-25s %-20s %-20s %-20s\n", "Bus no", "Bus name", "Route", "Total seat",
                "Available Seat", "Rent(Taka)");
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------"
                        + ColorCode.Reset);

        for (Bus bus : buses) {
            System.out.printf("%-10d %-20s %-25s %-20d %-20d %-20d\n",
                    bus.getBusNo(), bus.getBusName(), bus.getRoute(),
                    bus.getTotalSeats(), bus.getAvailableSeats(), bus.getRent());
        }
    }

    static void viewAcBuses() {
        System.out.println(ColorCode.BackgroundCyan
                + "\n======================================== List of Available AC Buses ============================================"
                + ColorCode.Reset);
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-25s %-20s %-20s %-20s\n", "Bus no", "Bus name", "Route", "Total seat",
                "Available Seat", "Rent(Taka)");
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------");
        for (AcBus acBus : Acbuses) {
            System.out.printf("%-10d %-20s %-25s %-20d %-20d %-20d\n",
                    acBus.getAcBusNo(), acBus.getAcBusName(), acBus.getAcRoute(),
                    acBus.getAcTotalSeats(), acBus.getAcAvailableSeats(), acBus.getAcRent());
        }
    }

    static void bookTicket() {
        System.out.println(
                "\n============================================== Ticket booking ===============================================");
        System.out.println("What type of Bus you Want to Travel?  ");
        System.out.println("1) Busness Class.");
        System.out.println("2) Ac Bus.");
        System.out.print("Enter your choise:");
        int x = in.nextInt();

        if (x == 1) {
            // Business class booking logic (same as before)
            viewBuses();
            System.out.print("\nInput your bus no: ");
            int busNo = in.nextInt();
            in.nextLine();

            Bus selectedBus = null;
            for (Bus bus : buses) {
                if (bus.getBusNo() == busNo) {
                    selectedBus = bus;
                    break;
                }
            }

            if (selectedBus == null) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                                  Invaild Bus no! Going to main menu ..." + ColorCode.Reset);
                return;
            }

            System.out.print("\nPassenger Name: ");
            String passengerName = in.nextLine();

            System.out.print("\nNumber of Seats: ");
            int seats = in.nextInt();

            if (seats <= 0) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                                                Invaild seats!" + ColorCode.Reset);
                return;
            } else if (seats > 4) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                     Sorry,You Can Buy Only 4 Tickets In A Time ! Going to main menu ..."
                        + ColorCode.Reset);
                return;
            } else if (selectedBus.getAvailableSeats() < seats) {
                System.out.println("Sorry, No more Available Seat! Only " + selectedBus.getAvailableSeats()
                        + " Seats are Available");
                return;
            }

            System.out.println(ColorCode.BackgroundCyan
                    + "\n================================================ Booking Details =============================================="
                    + ColorCode.Reset);
            System.out.println("Bus no: " + selectedBus.getBusNo());
            System.out.println("Name of bus: " + selectedBus.getBusName());
            System.out.println("Route: " + selectedBus.getRoute());
            System.out.println("Passsenger Name: " + passengerName);
            System.out.println("Seats: " + seats);
            System.out.println("Total Cost: " + (seats * selectedBus.getRent()) + "Taka");

            System.out.print("\nTo Conform your booking Press Y: ");
            String confirm = in.next();

            if (confirm.equalsIgnoreCase("Y")) {
                Booking newBooking = new Booking(bookingCount++, busNo, passengerName, seats);
                bookings.add(newBooking);
                selectedBus.setAvailableSeats(selectedBus.getAvailableSeats() - seats);
                System.out.println("\nBooking Successfull! Your Booking ID: " + newBooking.getBookingId());
            } else {
                System.out.println(
                        ColorCode.Red + "                                                 Booking Cancelled !");
            }
        } else if (x == 2) {
            viewAcBuses();
            System.out.print("\nInput your bus no: ");
            int AcbusNo = in.nextInt();
            in.nextLine();

            AcBus selectedBus = null;
            for (AcBus Acbus : Acbuses) {
                if (Acbus.getAcBusNo() == AcbusNo) {
                    selectedBus = Acbus;
                    break;
                }
            }

            if (selectedBus == null) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                                  Invaild Bus no! Going to main menu ..." + ColorCode.Reset);
                return;
            }

            System.out.print("\nPassenger Name: ");
            String passengerName = in.nextLine();

            System.out.print("\nNumber of Seats: ");
            int seats = in.nextInt();

            if (seats <= 0) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                                                Invaild seats!" + ColorCode.Reset);
                return;
            } else if (seats > 4) {
                System.out.println(ColorCode.BackgroundCyan
                        + "                     Sorry,You Can Buy Only 4 Tickets In A Time ! Going to main menu ..."
                        + ColorCode.Reset);
                return;
            } else if (selectedBus.getAcAvailableSeats() < seats) {
                System.out.println("Sorry, No more Available Seat! Only " + selectedBus.getAcAvailableSeats()
                        + " Seats are Available");
                return;
            }

            System.out.println(ColorCode.BackgroundCyan
                    + "\n================================================ Booking Details =============================================="
                    + ColorCode.Reset);
            System.out.println("Bus no: " + selectedBus.getAcBusNo());
            System.out.println("Name of bus: " + selectedBus.getAcBusName());
            System.out.println("Route: " + selectedBus.getAcRoute());
            System.out.println("Passsenger Name: " + passengerName);
            System.out.println("Seats: " + seats);
            System.out.println("Total Cost: " + (seats * selectedBus.getAcRent()) + "Taka");

            System.out.print("\nTo Conform your booking Press Y: ");
            String confirm = in.next();

            if (confirm.equalsIgnoreCase("Y")) {
                Booking newBooking = new Booking(bookingCount++, AcbusNo, passengerName, seats);
                bookings.add(newBooking);
                selectedBus.setAcAvailableSeats(selectedBus.getAcAvailableSeats() - seats);
                System.out.println("\nBooking Successfull! Your Booking ID: " + newBooking.getBookingId());
            } else {
                System.out.println(
                        ColorCode.Red + "                                                 Booking Cancelled !");
            }
        }
    }

    static void viewBookings() {
        System.out.println(
                "\n============================================= Booking list ====================================================");

        if (bookings.isEmpty()) {
            System.out.println("No booking!");
            return;
        }

        System.out.println(ColorCode.Blue
                + "-----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-12s %-10s %-20s %-15s %-10s\n", "Booking ID", "Bus no", "Passenger name", "Seat",
                "Status");
        System.out.println(
                "-----------------------------------------------------------------------------------------------------------------"
                        + ColorCode.Reset);

        for (Booking booking : bookings) {
            System.out.printf("%-12d %-10d %-20s %-15d %-10s\n",
                    booking.getBookingId(), booking.getBusNo(),
                    booking.getPassengerName(), booking.getSeatsBooked(),
                    ColorCode.BackgroundBlue + "Conformed!" + ColorCode.Reset);
        }
    }

    static void cancelBooking() {
        System.out.println(
                "\n================================================== Booking Cancel =============================================");

        if (bookings.isEmpty()) {
            System.out.println(
                    "============================================No bookings to cancel!===============================================");
            return;
        }

        viewBookings();
        System.out.print("\nIf you want to cancel your booking ,Please Enter your Booking ID: ");
        int bookingId = in.nextInt();

        Booking bookingToCancel = null;
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                bookingToCancel = booking;
                break;
            }
        }

        if (bookingToCancel == null) {
            System.out.println("                                     Wrong Booking ID !");
            return;
        }

        // Search bus - need to check both regular and AC buses
        Bus relatedBus = null;
        for (Bus bus : buses) {
            if (bus.getBusNo() == bookingToCancel.getBusNo()) {
                relatedBus = bus;
                break;
            }
        }

        AcBus relatedAcBus = null;
        if (relatedBus == null) {
            for (AcBus acBus : Acbuses) {
                if (acBus.getAcBusNo() == bookingToCancel.getBusNo()) {
                    relatedAcBus = acBus;
                    break;
                }
            }
        }

        System.out.println(
                "\n============================================= Booking Details =================================================");
        System.out.println("Booking ID: " + bookingToCancel.getBookingId());
        System.out.println("Bus no: " + bookingToCancel.getBusNo());
        System.out.println("Passenger Name: " + bookingToCancel.getPassengerName());
        System.out.println("How many Seat you want to book : " + bookingToCancel.getSeatsBooked());

        System.out.print("\nAre you sure to Cancell your Boooking(Y/N): ");
        String confirm = in.next();

        if (confirm.equalsIgnoreCase("Y")) {
            bookings.remove(bookingToCancel);
            if (relatedBus != null) {
                relatedBus.setAvailableSeats(relatedBus.getAvailableSeats() + bookingToCancel.getSeatsBooked());
            } else if (relatedAcBus != null) {
                relatedAcBus.setAcavailableSeats(relatedAcBus.getAcavailableSeats() + bookingToCancel.getSeatsBooked());
            }
            System.out.println("Booking cancelled Successfully!");
        } else {
            System.out.println("Booking cancellation, Cancelled Successfully.");
        }
    }

    static void adminFunctions() {
        System.out.println(
                "\n================================================= Admin panel =================================================");

        System.out.println("Enter Admin Password:");
        Entered_Password = in.nextLine();
        if (Entered_Password.equals(D.getAdminPass())) {
            System.out.println("1. Add a new bus");
            System.out.println("2. Remove bus");
            System.out.println("3. Return to main menu.");
            System.out.print("Choose your Option: ");
            int choice = in.nextInt();
            in.nextLine();

            switch (choice) {
                case 1:
                    addNewBus();
                    break;
                case 2:
                    removeBus();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("                                      Invalid Option !");
            }
        } else {
            System.out.println("                                Invalid Password! Entering to the Main Menu");
            return;
        }

    }

    static void addNewBus() {
        System.out.println(
                "\n============================================ Addition of a new bus ============================================");
        System.out.println("1. Add Business Class Bus");
        System.out.println("2. Add AC Bus");
        System.out.print("Choose bus type: ");
        int type = in.nextInt();
        in.nextLine();

        System.out.print("Bus NO: ");
        int busNo = in.nextInt();
        in.nextLine();

        System.out.print("Name of bus: ");
        String busName = in.nextLine();

        System.out.print("Route: ");
        String route = in.nextLine();

        System.out.print("Total Seat: ");
        int totalSeats = in.nextInt();
        System.out.print("Rent: ");
        int rent = in.nextInt();

        if (type == 1) {
            buses.add(new Bus(busNo, busName, route, totalSeats, rent));
        } else if (type == 2) {
            Acbuses.add(new AcBus(busNo, busName, route, totalSeats, rent));
        }
        System.out.println("                                  Addition of a new bus is Successfull!");
    }

    static void removeBus() {
        System.out.println(
                "\n================================================= Remove Bus ===================================================");
        viewBuses();
        viewAcBuses();

        System.out.print("\n                       If you want to remove any bus then Enter the Bus Number: ");
        int busNo = in.nextInt();

        // Check both bus lists
        Bus busToRemove = null;
        for (Bus bus : buses) {
            if (bus.getBusNo() == busNo) {
                busToRemove = bus;
                break;
            }
        }

        AcBus acBusToRemove = null;
        if (busToRemove == null) {
            for (AcBus acBus : Acbuses) {
                if (acBus.getAcBusNo() == busNo) {
                    acBusToRemove = acBus;
                    break;
                }
            }
        }

        if (busToRemove == null && acBusToRemove == null) {
            System.out.println("                                  You Choosen wrong bus!");
            return;
        }

        boolean hasBookings = false;
        for (Booking booking : bookings) {
            if (booking.getBusNo() == busNo) {
                hasBookings = true;
                break;
            }
        }

        if (hasBookings) {
            System.out.println("                                 This bus is Booked, Can't remove !");
            return;
        }

        if (busToRemove != null) {
            buses.remove(busToRemove);
        } else {
            Acbuses.remove(acBusToRemove);
        }
        System.out.println("                                       Bus is successfully Removed!");
    }
}
