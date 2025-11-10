# CS 18000 Team Project - Restaurant Seat Reservation System
### Team:
 - Aditya Raj Pundir
 - Advait Bharathulwar
 - Sreevar Rao Patiyara
 - Ryan Hutchek
 - Majed Alkhouri

# Phase 1
## Interfaces
We used interfaces to help implement our helper methods in the Seat Reservation class.

### ReservationSystem
This interface consists of thread-safe helper methods with default implementations to log in and sign up, methods to access and mutate data in our database text files, and ways to print out our data to the terminal (which will be modified in the future to accommodate GUIs). 

## Classes
### SeatReservation
This class implements the ReservationSystem interface and the Runnable interface, and has a method to run the functionality of our project on the terminal, which will be modified in later phases to accommodate GUIs).

## Exceptions
### RegistrationException
This exception is thrown when a user is unable to complete registering a new account for whatever reason (they pass in an existing username, etc.).

## Database
### Text Files
We used text files (Users.txt, Seats.txt) to store and access data.

Files:
 * **Users.txt**: Holds the username, password, admin status, and balance of each user
 * **Seats.txt**: Holds the seat number, price, reservation status, open time slot, and the username of the user that booked the seat