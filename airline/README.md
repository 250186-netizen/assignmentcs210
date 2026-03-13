# Airline Management System (Java)

Based on the CS210 Week 7 lab topic on polymorphism in Java.

## Features implemented
- Flight search by source, destination, and date
- Flight scheduling with polymorphic schedules:
  - `WeeklySchedule`
  - `CustomSchedule`
- Reservation creation for multiple passengers
- Multi-flight itinerary creation
- Seat assignment per passenger
- Payment handling with polymorphism:
  - `CreditCardTransaction`
  - `CashTransaction`
  - `CheckTransaction`
- Notification sending with polymorphism:
  - `EmailNotification`
  - `SmsNotification`
  - `PostalNotification`
- Staff assignment to flight instances
- Reservation cancellation and refund flow
- Demo in `Launcher.main()`

## Compile
```bash
cd airline
javac -d out $(find src -name '*.java')
```

## Run
```bash
cd airline
java -cp out airline.Launcher
```
