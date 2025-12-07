# CS 18000 Team Project - Cinema Seat Reservation System
### Team:
- Aditya Raj Pundir
- Advait Bharathulwar
- Sreevar Rao Patiyara
- Ryan Hutchek
- Majed Alkhouri
<details>
<summary><b>Phase 1</b></summary>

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

- [x] Cancel reservations

- [x] Payment processing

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
</details>

<details>
<summary><b>Phase 2</b></summary>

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

- [x] Cancel reservations

- [x] Server side (management) features

- [x] Payment processing

- [x] For applications such as ticket sales - the USER should be able to checkout

</details>

<details open>
<summary><b>Phase 3</b></summary>
 
# Phase 3
For phase 3, we updated all our methods to switch from using simple GUIs to complex GUIs.

## Updated Classes
### Client
**Implemented Interface(s):** Runnable

Shows a GUI to the user and takes in input from the user. Communicates with the server to perform operations on the database.

### Server
**Implemented Interface(s):** ReservationSystem

Handles communication between the Client-side GUI and the database. No communication happens directly between the Client-side GUI and the database. The file also holds a nested class (ClientHandler.java).

### Client Handler
**Imlpemented Interface(s):** Runnable

Nested class declared in Server.java, handles responses from clients when they connect to the server socket.

### Functionality requirements:
For Phase 3, we have addressed the following requirements:

- [x] User accounts (Logging in to make a reservation requires a user account)

- [x] New user account creation

- [x] Password protected login

- [x] Account deletion

- [x] Ability to select a day for the reservation

- [x] Ability to view all open seats at the given time

- [x] Ability to book varying party sizes

- [x] View pricing - if applicable

- [x] Cancel reservations

- [x] Server side (management) features

- [x] Set seating arrangement

- [x] For applications such as ticket sales - the server side should be able to set prices.

- [x] Prices should be allowed to be variable - such as for preferred seating

- [x] Payment processing

- [x] For applications such as ticket sales - the USER should be able to checkout

- [x] Client should display a seating chart

- [x] Interaction can be through the chart itself or a separate drop down style menu.

- [x] Users should be able to schedule out up to 7 days.

- [x] Full interactable visual display of reservation area.

- [x] User can click on tables/seats to make reservation.

- [x] Users can make multiple bookings

## Complex GUI (Project Demonstration)

### Instructions to Run:
Compile and run Client.java and Server.java (in any order).

![Log In/Sign Up](images/Welcome!.png)

To proceed, enter your credentials and sign up or log in. The window should automatically resize itself to fill your screen and should now greet you with a page that looks like this (if your account is an admin account):

![Welcome Screen](images/WelcomeLoggedIn.png)

If you log in with a non-admin account, the options shown will not include “Set Seat Prices” and “Change Seat Arrangement”. 

### Reserve a Seat
Clicking on the “Reserve a Seat” button shows a chart that displays where the Movie Screen is, and a grid that shows where each seat is. 

![Seat Grid](images/ReserveSeats1.png)

The seats colored green are open and can be reserved. Those colored yellow are seats that have been booked by the current user, whereas those colored red are seats that have been booked by other users.

To reserve a seat, click on the button that represents that seat number. Once you click the button, a modal should pop up that looks like this:

![Modal](images/ReserveSeats2.png)

Each seat has a different price, determined by how close the seat is to the center of the grid (simulating how prices of seats in real-life cinemas vary). The price of a seat can also explicitly be changed by an admin (as shown later in the demonstration).

Once you have reserved a seat, the chart should be updated, and the price of the seat will be deducted from your balance. If you try to book a seat that costs more than the balance you currently have, the server returns an error code, which the client displays as a modal.

![Error Modal](images/ReserveSeats3.png)

Once you have booked the seats you want, the screen should look something like this:

![Seat Grid](images/ReserveSeats4.png)

Here is how it would look with a different account:

![Seat Grid](images/ReserveSeats5.png)

### Unbook a Seat

Once you click on this button, the seats grid grays out for seats you have not reserved (Only the seats colored yellow will remain). The grid should look like this:

![Unbook Seat Grid](images/ReserveSeats6.png)

To unbook a seat, click on the button representing the seat you would like to unbook. 

### Change Day

The user can view bookings for every day of the current week. To do this, click on the “Change Day” button. A modal should appear, asking you to choose the day you want to switch to.
 
![Modal](images/ChangeDay1.png)

Once you choose a day, the seat grid should update to show you the booking status for that day.

### Delete Account

![Delete Screen](images/Delete.png)

To delete an account, the user must enter their password and confirm their action. If the password is incorrect, the server returns an error code and the client displays an error modal.

### Account Information

The account information page shows the user their username and current account balance. It also gives the user the option to recharge their balance.

![Account Info Screen](images/AccInfo.png)

To add money to a user's account, they must enter the required amount in an input modal.

![Balance Input Modal](images/AccInfo2.png)

There is no limit to how much money a user can add in a single transaction, but they can only input non-zero and non-negative numbers.

## Set Seat Prices (Admin Only)

Admin accounts have the additional option to set seat prices to a price they desire (non-zero and non-negative). Clicking on the button that represents the seat they wish to change the price of should show a modal like this:

![Seat Prices Screen](images/SetPrices1.png)

Inputting nothing cancels the operation, and inputting a zero or a negative number would show an error modal.

![Input Modal](images/SetPrices2.png)

## Change Seat Arrangement (Admin Only)

When clicking this button, a screen should appear that prompts the user for the number of columns they want the seat grid to have.

![Change Layout Screen](images/ChangeLayout1.png)

For an input of 12 columns, the seating grid would look like this:

![New Layout](images/ChangeLayout2.png)

## Log Out

Logging out redirects the user to the Log In/Sign Up page, where they can then log in with a different account or sign up again.

</details>
