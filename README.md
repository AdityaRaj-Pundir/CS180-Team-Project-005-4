# CS 18000 Team Project - Cinema Seat Reservation System
### Team:
- Aditya Raj Pundir
- Advait Bharathulwar
- Sreevar Rao Patiyara
- Ryan Hutchek
- Majed Alkhouri

# Phase 1
- **Topic Chosen**: Concert/Event Ticket Sales

### Option 1: Reservation Manager (Static seating arrangement)

**Topic options:** Restaurant reservation, concert/event ticket sales, or similar topics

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
For Phase 2, we changed most of our methods to receive and display input/output using simple GUIs instead of the terminal. This will be modified in later phases to accomodate complex GUIs.

## Instructions
Run Server.java, and then run Client.java. Running in any other order will cause an exception (Connection Refused).

## Simple GUI Panels (Demo)
- Welcome screen:
<p align="center">
 <img width="508" height="285" alt="image" src="https://github.com/user-attachments/assets/e99f8c4e-231c-4775-8871-792fcd5469cb" />
</p>

- Signing Up:
<p align="center">
 <img width="501" height="285" alt="image" src="https://github.com/user-attachments/assets/0ed79085-7c1b-4406-86ec-89e5c656ad0f" /><br />
 <img width="501" height="285" alt="image" src="https://github.com/user-attachments/assets/848d94be-95f1-42e0-9e72-49ad7794c4f1" /><br />
 <img width="388" height="285" alt="image" src="https://github.com/user-attachments/assets/5085a52d-8ac5-4dde-b0ec-db570d2d2e2b" /><br />
 <img width="400" height="285" alt="image" src="https://github.com/user-attachments/assets/82558b5b-19c0-4b6c-b5c3-781b43923aef" />
</p>

- Logging In:
<p align="center">
 <img width="501" height="285" alt="image" src="https://github.com/user-attachments/assets/0ed79085-7c1b-4406-86ec-89e5c656ad0f" /><br />
 <img width="501" height="285" alt="image" src="https://github.com/user-attachments/assets/ca2da045-2243-4a72-abe2-b4c3cde89795" /><br /> 
 <img width="396" height="285" alt="image" src="https://github.com/user-attachments/assets/95e48dd3-75e4-403c-a7b7-2c968186b0e0" />
</p>

- Admin/User Panel (Additional Functionality will be Added in Phase 3):
<p align="center">
 <img width="441" height="285" alt="image" src="https://github.com/user-attachments/assets/9cdfcc2b-1f18-42fe-bcd3-44a360fb95b2" />
</p>

- Reserving Seats
<p align="center">
 <img width="441" height="285" alt="image" src="https://github.com/user-attachments/assets/9cdfcc2b-1f18-42fe-bcd3-44a360fb95b2" /><br />
 <img width="470" height="407" alt="image" src="https://github.com/user-attachments/assets/69fc13c0-2f1d-449b-b86f-d48622282da7" /><br />
 <img width="420" height="285" alt="image" src="https://github.com/user-attachments/assets/3628c0d1-3fce-48ff-b105-40409e1048cc" />
</p>

- Unbooking Seats (Only Booked Seats will be in the Drop-down)
<p align="center">
 <img width="441" height="285" alt="image" src="https://github.com/user-attachments/assets/cc098d79-8df9-4b34-9de2-f2bbd8161ddc" /><br />
 <img width="473" height="285" alt="image" src="https://github.com/user-attachments/assets/222c6868-7e88-45da-b602-78503c3069da" /><br />
 <img width="430" height="285" alt="image" src="https://github.com/user-attachments/assets/9ba02a8d-0233-4759-b0c1-0a1d62a604ea" />
</p>

- Deleting an Account (User Must Enter Correct Password):
<p align="center">
 <img width="441" height="285" alt="image" src="https://github.com/user-attachments/assets/d307c686-c40e-4bc7-a064-0bb10af4f7d5" /><br />
 <img width="501" height="285" alt="image" src="https://github.com/user-attachments/assets/d5702d30-aeeb-4a05-a7eb-3a5780397b19" /><br />
 <img width="439" height="285" alt="image" src="https://github.com/user-attachments/assets/9153a32b-2503-4f0a-99b9-e5e88d3402af" />
</p>

- Log Out:
<p align="center">
 <img width="405" height="285" alt="Screenshot 2025-11-23 at 9 37 58 PM" src="https://github.com/user-attachments/assets/7082ffc2-20e8-445c-9882-c03bf1696929" /><br />
 <img width="542" height="285" alt="image" src="https://github.com/user-attachments/assets/ad1d34fa-ed95-48e8-b1fa-9753f04a32a3" />
</p>

## Newly Added Classes
### Client
**Implemented interface(s):** Runnable

Adds Client functionality (with Simple GUIs) to Phase 1. All user-input is done on the client-side.

### Server
**Implemented interface(s):** ReservationSystem

**Extended class(es):** SeatReservation

Handles communication with database text files, and sends it to the client. No communication with the database is done on the client-side.

### Test Cases
Updated test cases to validate the functionality of the program for Phase 2.

### Database
No changes were made to the structure of the database for Phase 2, but we anticipate that there will be substantial changes made for Phase 3.

### Functionality requirements:
For Phase 2, we have addressed the following requirements:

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

- [x] Server side (management) features

- [ ] Set hours of operation

- [ ] Set seating arrangement

- [ ] Lock out sections for special events

- [ ] For applications such as ticket sales - the server side should be able to set prices.

- [ ] Prices should be allowed to be variable - such as for preferred seating

- [x] Payment processing

- [x] For applications such as ticket sales - the USER should be able to checkout

- [ ] Client should display a seating chart

- [x] Interaction can be through the chart itself or a separate drop down style menu.

- [ ] Users should be able to schedule out up to 7 days.

## Teams of 5 additional requirements:

### Real time tracking
- [ ] Time should progress in real time as the server is running, limiting what can be booked by users
### Variable pricing
- [ ] If applicable prices can change as time passes or as demand increases

- [ ] Full interactable visual display of reservation area.

- [ ] User can click on tables/seats to make reservation.

- [x] Users can make multiple bookings

- [ ] Users can schedule out up to 3 months

# Phase 3
For phase 3, we updated all our methods to switch from using simple GUIs to complex GUIs.

## Updated Classes
### Client
**Implemented Interface(s):** Runnable

Shows a GUI to the user and takes in input from the user. Communicates with the server to perform operations on the database.

### Server
**Implemented Interface(s):** ReservationSystem

Handles communication between the Client-side GUI and the database. No communication happens directly between the Client-side GUI and the database.

### Functionality requirements:
For Phase 3, we have addressed the following requirements:

- [x] User accounts (Logging in to make a reservation requires a user account)

- [x] New user account creation

- [x] Password protected login

- [x] Account deletion

- [x] Ability to select a day for the reservation

- [ ] Ability to select a time for the reservation

- [x] Ability to view all open seats at the given time

- [x] Ability to book varying party sizes

- [x] View pricing - if applicable

- [x] Cancel reservations

- [x] Server side (management) features

- [ ] Set hours of operation

- [x] Set seating arrangement

- [ ] Lock out sections for special events

- [x] For applications such as ticket sales - the server side should be able to set prices.

- [x] Prices should be allowed to be variable - such as for preferred seating

- [x] Payment processing

- [x] For applications such as ticket sales - the USER should be able to checkout

- [x] Client should display a seating chart

- [x] Interaction can be through the chart itself or a separate drop down style menu.

- [x] Users should be able to schedule out up to 7 days.

## Teams of 5 additional requirements:

### Real time tracking
- [ ] Time should progress in real time as the server is running, limiting what can be booked by users
### Variable pricing
- [ ] If applicable prices can change as time passes or as demand increases

- [x] Full interactable visual display of reservation area.

- [x] User can click on tables/seats to make reservation.

- [x] Users can make multiple bookings

- [ ] Users can schedule out up to 3 months
