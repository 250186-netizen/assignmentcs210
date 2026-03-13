package airline;

import airline.Enums.AccountStatus;
import airline.Enums.FlightStatus;
import airline.Enums.SeatClass;
import airline.Enums.SeatType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Launcher {
    public static void main(String[] args) {
        System.out.println("=== Airline Management System Demo ===\n");

        Airline airline = new Airline("SkyBridge Airlines", "SB");
        Address commonAddress = new Address("1 Aviation Ave", "Tashkent", "Tashkent", "100000", "Uzbekistan");

        Airport tas = new Airport("Tashkent International Airport", commonAddress, "TAS");
        Airport ala = new Airport("Almaty International Airport", commonAddress, "ALA");
        Airport dxb = new Airport("Dubai International Airport", commonAddress, "DXB");

        List<FlightSeat> seatTemplate = new ArrayList<>();
        seatTemplate.add(new FlightSeat("1A", SeatType.REGULAR, SeatClass.BUSINESS, 500));
        seatTemplate.add(new FlightSeat("1B", SeatType.REGULAR, SeatClass.BUSINESS, 500));
        seatTemplate.add(new FlightSeat("10A", SeatType.REGULAR, SeatClass.ECONOMY, 180));
        seatTemplate.add(new FlightSeat("10B", SeatType.REGULAR, SeatClass.ECONOMY, 180));
        seatTemplate.add(new FlightSeat("10C", SeatType.EXTRA_LEG_ROOM, SeatClass.ECONOMY_PLUS, 220));
        seatTemplate.add(new FlightSeat("11A", SeatType.REGULAR, SeatClass.ECONOMY, 180));
        seatTemplate.add(new FlightSeat("11B", SeatType.REGULAR, SeatClass.ECONOMY, 180));
        Aircraft boeing737 = new Aircraft("SkyBridge-01", "Boeing 737", 2020, seatTemplate);
        airline.addAircraft(boeing737);

        Flight tasAla = new Flight("SB101", tas, ala, 95, boeing737);
        Flight alaDxb = new Flight("SB202", ala, dxb, 260, boeing737);
        airline.addFlight(tasAla);
        airline.addFlight(alaDxb);

        WeeklySchedule mondayMorning = new WeeklySchedule(DayOfWeek.MONDAY, LocalTime.of(9, 0));
        CustomSchedule specialFriday = new CustomSchedule(LocalDate.now().plusDays(2), LocalTime.of(14, 15));
        tasAla.addSchedule(mondayMorning);
        alaDxb.addSchedule(specialFriday);

        LocalDateTime reference = LocalDateTime.now().minusDays(1);
        FlightInstance instance1 = tasAla.createInstanceFromSchedule(mondayMorning, "A1", reference);
        FlightInstance instance2 = alaDxb.createInstanceFromSchedule(specialFriday, "C7", reference);

        Admin admin = new Admin("Aziza Admin", commonAddress, "admin@skybridge.com", "+998900000001",
                new Account("admin1", "pass", AccountStatus.ACTIVE));
        Pilot pilot = new Pilot("Bek Pilot", commonAddress, "pilot@skybridge.com", "+998900000002",
                new Account("pilot1", "pass", AccountStatus.ACTIVE));
        Crew crew = new Crew("Dana Crew", commonAddress, "crew@skybridge.com", "+998900000003",
                new Account("crew1", "pass", AccountStatus.ACTIVE));
        FrontDeskOfficer officer = new FrontDeskOfficer("Farida Desk", commonAddress, "desk@skybridge.com", "+998900000004",
                new Account("desk1", "pass", AccountStatus.ACTIVE));

        instance1.assignEmployee(pilot);
        instance1.assignEmployee(crew);

        System.out.println("1) Admin created flight instances and assigned staff:");
        System.out.println("   " + instance1);
        for (Employee employee : instance1.getAssignedCrew()) {
            System.out.println("   - " + employee.getRole() + ": " + employee.getName());
        }

        Customer customer = new Customer("Ali Customer", commonAddress, "ali@example.com", "+998901112233",
                new Account("cust1", "pass", AccountStatus.ACTIVE), "FF-7788");
        Passenger p1 = new Passenger("Ali Customer", "AA123456", LocalDate.of(1999, 5, 5));
        Passenger p2 = new Passenger("Sara Customer", "BB654321", LocalDate.of(2001, 9, 12));

        System.out.println("\n2) Customer searches flights from TAS to ALA on " + instance1.getDepartureTime().toLocalDate() + ":");
        List<FlightInstance> found = airline.searchFlights("TAS", "ALA", instance1.getDepartureTime().toLocalDate());
        found.forEach(f -> System.out.println("   -> " + f));

        System.out.println("\n3) Front desk officer creates reservation for multiple passengers:");
        FlightReservation reservation1 = airline.createReservation(instance1, List.of(p1, p2), SeatClass.ECONOMY);
        Payment cardPayment = new CreditCardTransaction("PAY-CC-1", reservation1.totalFare(), customer.getName());
        reservation1.confirm(cardPayment);
        printReservation(reservation1);
        airline.notifyCustomer(new EmailNotification("Reservation " + reservation1.getReservationNumber() + " confirmed.", customer));

        System.out.println("\n4) Customer builds multi-flight itinerary:");
        FlightReservation reservation2 = airline.createReservation(instance2, List.of(p1, p2), SeatClass.BUSINESS);
        Payment cashPayment = new CashTransaction("PAY-CASH-2", reservation2.totalFare(), reservation2.totalFare());
        reservation2.confirm(cashPayment);

        Itinerary itinerary = new Itinerary(customer.account.getId(), tas, dxb);
        itinerary.addReservation(reservation1);
        itinerary.addReservation(reservation2);
        customer.addItinerary(itinerary);
        System.out.println("   " + itinerary);
        for (FlightReservation r : itinerary.getReservations()) {
            System.out.println("   - " + r);
        }
        airline.notifyCustomer(new SmsNotification("Itinerary created with " + itinerary.getReservations().size() + " reservations.", customer));

        System.out.println("\n5) Polymorphism demo:");
        List<Payment> payments = List.of(cardPayment, cashPayment, new CheckTransaction("PAY-CHK-3", 300, "Asia Alliance Bank", "CHK7788"));
        for (Payment payment : payments) {
            payment.makeTransaction();
            System.out.println("   Payment -> " + payment.summary());
        }
        List<Notification> notifications = List.of(
                new EmailNotification("Flight status updated for " + instance1.getFlight().getFlightNumber(), customer),
                new SmsNotification("Gate changed for " + instance1.getFlight().getFlightNumber(), customer),
                new PostalNotification("Printed itinerary copy prepared.", customer)
        );
        for (Notification notification : notifications) {
            airline.notifyCustomer(notification);
        }

        System.out.println("\n6) Flight update and cancellation flow:");
        instance1.updateStatus(FlightStatus.DELAYED);
        System.out.println("   Updated flight status: " + instance1.getStatus());
        boolean refunded = reservation1.cancel(true);
        System.out.println("   Reservation cancelled: " + refunded + ", payment status=" + reservation1.getPayment().getStatus());
        airline.notifyCustomer(new EmailNotification("Reservation " + reservation1.getReservationNumber() + " has been cancelled and refunded.", customer));

        System.out.println("\n7) Final passenger-seat mapping for second reservation:");
        for (Map.Entry<Passenger, FlightSeat> entry : reservation2.getSeatMap().entrySet()) {
            System.out.println("   " + entry.getKey().getName() + " -> " + entry.getValue());
        }

        System.out.println("\nDemo complete. Implemented without UI; functionality is shown in Launcher.main().");
    }

    private static void printReservation(FlightReservation reservation) {
        System.out.println("   " + reservation);
        for (Map.Entry<Passenger, FlightSeat> entry : reservation.getSeatMap().entrySet()) {
            System.out.println("   - " + entry.getKey() + " assigned seat " + entry.getValue().getSeatNumber());
        }
        System.out.println("   - Payment status: " + reservation.getPayment().getStatus());
    }
}
