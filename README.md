# CS 18000 Team Project - Restaurant Seat Reservation System
### Team:
 - Aditya Raj Pundir
 - Advait Bharathulwar
 - Sreevar Rao Patiyara
 - Ryan Hutchek
 - Majed Alkhouri

# Phase 1
 - **Topic Chosen**: Concert/Event Ticket Sales

### Option 1: Reservation Manager (Static seating arrangement)

Topic options: Restaurant reservation, concert/event ticket sales, or similar topics

### Functionality requirements:
For Phase 1, we have addressed the following requirements:

 - [x] User accounts (Logging in to make a reservation requires a user account)

 - [x] New user account creation

 - [x] Password protected login

 - [x] Account deletion

 - [ ] Ability to select a day for the reservation

 - [ ] Ability to select a time for the reservation

 - [ ] Ability to view all open seats at the given time

 - [ ] Ability to book varying party sizes

 - [ ] View pricing - if applicable

 - [x] Cancel reservations

 - [ ] Server side (management) features

 - [ ] Set hours of operation

 - [ ] Set seating arrangement

 - [ ] Lock out sections for special events

 - [ ] For applications such as ticket sales - the server side should be able to set prices.

 - [ ] Prices should be allowed to be variable - such as for preferred seating

 - [x] Payment processing

 - [ ] For applications such as ticket sales - the USER should be able to checkout

 - [ ] Client should display a seating chart

 - [ ] Interaction can be through the chart itself or a separate drop down style menu.

 - [ ] Users should be able to schedule out up to 7 days.

## Teams of 5 additional requirements:

### Real time tracking
 - [ ] Time should progress in real time as the server is running, limiting what can be booked by users
### Variable pricing
 - [ ] If applicable prices can change as time passes or as demand increases

 - [ ] Full interactable visual display of reservation area.

 - [ ] User can click on tables/seats to make reservation.

 - [ ] Users can make multiple bookings

 - [ ] Users can schedule out up to 3 months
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

# Phase 2
## Interfaces

## Classes

## Exceptions

## Database
