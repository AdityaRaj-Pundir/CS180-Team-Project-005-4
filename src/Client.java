import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.io.*;

/**
 * CS 18000 - Team Project
 * Client class handling the GUI shown to the user
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 3 December 2025
 */

public class Client implements Runnable {
    String currentUser = "None";
    int currentDay;
    boolean loggedIn;


    JPanel functionContainer;

    JButton logInButton;
    JButton signUpButton;
    JButton logOutButton;
    JButton reserveButton;
    JButton unbookButton;
    JButton deleteButton;
    JButton accountInfoButton;
    JButton setPricesButton;
    JButton changeLayoutButton;
    JButton changeDayButton;

    JLabel headline;
    JLabel message;

    JTextField usernameField;
    JTextField passwordField;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Client());
    }

    public Client() {
        logInButton = new JButton("Log In");
        signUpButton = new JButton("Sign Up");
        logOutButton = new JButton("Log Out");
        reserveButton = new JButton("Reserve a Seat");
        unbookButton = new JButton("Unbook a Seat");
        deleteButton = new JButton("Delete Account");
        setPricesButton = new JButton("Set Seat Prices");
        accountInfoButton = new JButton("Account Information");
        changeLayoutButton = new JButton("Change Seat Arrangement");
        message = new JLabel("No actions chosen", 0);
        changeDayButton = new JButton("Change Day");

        usernameField = new JTextField("", 10);
        passwordField = new JTextField("", 10);

        functionContainer = new JPanel();

        loggedIn = false;
    }

    public void run() {
        JFrame frame = new JFrame("Seat Reservation System");
        Container content = frame.getContentPane();

        content.setLayout(new BorderLayout());

        frame.setSize(480, 240);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);

        JPanel topPanel = new JPanel();
        JPanel topContainer = new JPanel();
        headline = new JLabel("Welcome to the Seat Reservation System!");
        topPanel.add(headline);

        JPanel leftPanel = new JPanel();
        JPanel rightPanel = new JPanel();
        JPanel bottomPanel = new JPanel();

        JPanel centerPanel = new JPanel();
        JPanel centerContainer = new JPanel();
        JPanel usernameFieldContainer = new JPanel();
        JPanel passwordFieldContainer = new JPanel();
        JPanel buttonsContainer = new JPanel();
        centerContainer.setLayout(new BorderLayout());
        usernameFieldContainer.add(new JLabel("Username: "));
        usernameFieldContainer.add(usernameField);
        centerContainer.add(usernameFieldContainer, BorderLayout.NORTH);
        passwordFieldContainer.add(new JLabel("Password: "));
        passwordFieldContainer.add(passwordField);
        centerContainer.add(passwordFieldContainer);
        buttonsContainer.add(signUpButton);
        buttonsContainer.add(logInButton);
        centerContainer.add(buttonsContainer, BorderLayout.SOUTH);

        JPanel userPanel = new JPanel();
        userPanel.add(reserveButton);

        currentDay = getDay();
        changeDay(currentDay, currentDay);

        reserveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Reserve Seats: Red - Booked; Green - Open; Yellow - Your Reserved Seats");
                topPanel.add(headline);
                centerContainer.remove(message);
                centerContainer.remove(functionContainer);
                message = new JLabel("(---------------------------------------" +
                        " Movie Screen " +
                        "---------------------------------------)", 0);
                centerContainer.add(message);

                functionContainer = new JPanel();
                functionContainer.setLayout(new GridLayout(2, 1, 0, 30));
                JPanel seatGridContainer = new JPanel();
                seatGridContainer.setLayout(new GridLayout(0, getColumns(), 10, 25));
                for (int i = 0; i < 10 * getColumns(); i++) {
                    int num = i + 1;
                    JButton currentButton = new JButton(num + "");

                    currentButton.setOpaque(true);
                    currentButton.setBorderPainted(false);

                    if (isReserved(num)) {
                        if (reservedBy(num).equals(currentUser)) {
                            currentButton.setBackground(Color.YELLOW);
                        } else {
                            currentButton.setBackground(Color.RED);
                        }
                    } else {
                        currentButton.setBackground(Color.GREEN);
                    }

                    currentButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            double price = getPrice(num);

                            if (isReserved(num)) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        String.format("Sorry! Seat %d has already been reserved!", num),
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                                return;
                            }

                            int ch = JOptionPane.showConfirmDialog(
                                    null,
                                    String.format("Are you sure you want to reserve Seat %d for $%.1f?", num, price),
                                    "Reserve Seat?",
                                    JOptionPane.YES_NO_OPTION
                            );

                            if (ch == JOptionPane.YES_OPTION) {
                                if (setReserved(num)) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Reserved Seat Successfully!",
                                            "Success!",
                                            JOptionPane.INFORMATION_MESSAGE
                                    );

                                    currentButton.setBackground(Color.YELLOW);
                                    content.revalidate();
                                    content.repaint();
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Sorry! Couldn't reserve this seat. Not enough balance!",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                }
                            } else {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Cancelled reserving this seat",
                                        "Cancelled Operation",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }
                        }
                    });

                    seatGridContainer.add(currentButton);
                }

                functionContainer.add(seatGridContainer);
                JPanel changeDayContainer = new JPanel();
                changeDayContainer.setLayout(new GridLayout(2, 1, 0, 10));

                String day = switch (currentDay) {
                    case 0 -> "Monday";
                    case 1 -> "Tuesday";
                    case 2 -> "Wednesday";
                    case 3 -> "Thursday";
                    case 4 -> "Friday";
                    case 5 -> "Saturday";
                    case 6 -> "Sunday";
                    default -> "";
                };

                changeDayContainer.add(new JLabel(String.format("Currently viewing bookings for %s.", day), 0));
                JPanel changeDayButtonContainer = new JPanel();
                changeDayButtonContainer.add(changeDayButton);
                changeDayContainer.add(changeDayButtonContainer);
                functionContainer.add(changeDayContainer);
                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                content.revalidate();
                content.repaint();
            }
        });

        userPanel.add(unbookButton);
        unbookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Unbook a Seat");
                topPanel.add(headline);

                centerContainer.remove(message);
                centerContainer.remove(functionContainer);

                functionContainer = new JPanel(new GridLayout(2, 1, 0, 30));
                JPanel seatGridContainer = new JPanel(new GridLayout(0, getColumns(), 10, 25));
                int[] seatNumberArray = getSeats(currentUser);

                int count = 0;
                for (int i = 1; i <= 10 * getColumns(); i++) {
                    JButton unbookSeatsButtons;
                    int index = count;

                    if (count < seatNumberArray.length && i == seatNumberArray[count]) {
                        unbookSeatsButtons = new JButton(seatNumberArray[count] + "");
                        unbookSeatsButtons.setBackground(Color.YELLOW);
                        count++;
                    } else {
                        unbookSeatsButtons = new JButton("");
                        unbookSeatsButtons.setBackground(Color.LIGHT_GRAY);
                    }

                    unbookSeatsButtons.setOpaque(true);
                    unbookSeatsButtons.setBorderPainted(false);

                    int seatNumber = i;
                    unbookSeatsButtons.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (unbookSeatsButtons.getText().isEmpty()) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Sorry! You haven't booked this seat!",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                                return;
                            }

                            int ch = JOptionPane.showConfirmDialog(
                                    null,
                                    "Are you sure you want to unbook your seat?",
                                    "Reserve Seat?",
                                    JOptionPane.YES_NO_OPTION
                            );

                            if (ch == JOptionPane.YES_OPTION) {
                                if (unbook(seatNumber)) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Unbooked Seat Successfully!",
                                            "Success!",
                                            JOptionPane.INFORMATION_MESSAGE
                                    );

                                    unbookSeatsButtons.setBackground(Color.LIGHT_GRAY);
                                    unbookSeatsButtons.setText("");
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Sorry! Couldn't unbook this seat!",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                }
                            } else {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Cancelled unbooking this seat",
                                        "Cancelled Operation",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }
                        }
                    });

                    seatGridContainer.add(unbookSeatsButtons);
                }

                functionContainer.add(seatGridContainer);
                JPanel changeDayContainer = new JPanel();
                changeDayContainer.setLayout(new GridLayout(2, 1, 0, 10));

                String day = switch (currentDay) {
                    case 0 -> "Monday";
                    case 1 -> "Tuesday";
                    case 2 -> "Wednesday";
                    case 3 -> "Thursday";
                    case 4 -> "Friday";
                    case 5 -> "Saturday";
                    case 6 -> "Sunday";
                    default -> "";
                };

                changeDayContainer.add(new JLabel(String.format("Currently viewing bookings for %s.", day), 0));
                JPanel changeDayButtonContainer = new JPanel();
                changeDayButtonContainer.add(changeDayButton);
                changeDayContainer.add(changeDayButtonContainer);
                functionContainer.add(changeDayContainer);
                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                message = new JLabel("(---------------------------------------" +
                        " Unbook Seats " +
                        "---------------------------------------)", 0);
                centerContainer.add(message);

                content.revalidate();
                content.repaint();
            }
        });

        userPanel.add(deleteButton);
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Delete your Account?");
                topPanel.add(headline);
                centerContainer.remove(functionContainer);

                functionContainer = new JPanel();

                functionContainer.add(new JLabel("Password: "));
                JTextField deletePassword = new JTextField("", 10);
                functionContainer.add(deletePassword);
                JButton confirmButton = new JButton("Delete?");
                functionContainer.add(confirmButton);

                confirmButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String confirmPassword = deletePassword.getText();
                        if (logIn(currentUser, confirmPassword)) {
                            int ch = JOptionPane.showConfirmDialog(
                                    null,
                                    "Are you sure you want to delete your account?",
                                    "Confirm Deletion",
                                    JOptionPane.YES_NO_OPTION
                            );

                            if (ch == JOptionPane.YES_OPTION) {
                                deleteUser(currentUser, confirmPassword);
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Deleted Account Successfully!",
                                        "Success!",
                                        JOptionPane.INFORMATION_MESSAGE
                                );

                                logout();
                                changeDay(currentDay, 0);
                                currentDay = 0;
                                loggedIn = false;

                                currentUser = "None";

                                frame.setTitle("Seat Reservation System");
                                frame.setSize(480, 240);
                                frame.setLocationRelativeTo(null);

                                topPanel.remove(headline);
                                headline = new JLabel("Welcome to the Seat Reservation System!");
                                topPanel.add(headline);

                                centerPanel.remove(centerContainer);
                                centerContainer.removeAll();

                                centerContainer.add(usernameFieldContainer, BorderLayout.NORTH);
                                centerContainer.add(passwordFieldContainer);
                                centerContainer.add(buttonsContainer, BorderLayout.SOUTH);

                                centerPanel.add(centerContainer);

                                bottomPanel.remove(logOutButton);

                                content.revalidate();
                                content.repaint();
                                return;
                            } else {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Cancelled Account Deletion",
                                        "Cancelled",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }
                        } else {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Incorrect Password!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                });

                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                centerContainer.remove(message);
                message = new JLabel("Delete", 0);
                centerContainer.add(message);

                content.revalidate();
                content.repaint();
            }
        });

        userPanel.add(accountInfoButton);
        accountInfoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Account Information");
                topPanel.add(headline);
                centerContainer.remove(functionContainer);

                functionContainer = new JPanel();
                functionContainer.setLayout(new GridLayout(3, 1));

                JLabel usernameInfo = new JLabel(String.format("Username: %s", currentUser), 0);
                JLabel balanceInfo = new JLabel(String.format("Balance: $%.1f", getBalance(currentUser)), 0);
                functionContainer.add(usernameInfo);
                functionContainer.add(balanceInfo);
                JButton topUpButton = new JButton("Recharge Balance");
                JPanel buttonContainer = new JPanel();
                buttonContainer.add(topUpButton);
                functionContainer.add(buttonContainer);

                topUpButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String input = JOptionPane.showInputDialog(
                                null,
                                "How much money do you want to add?",
                                "Recharge Balance",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        if (input == null || input.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Cancelled recharging balance",
                                    "Cancelled Operation",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            return;
                        }

                        double toAdd;

                        try {
                            toAdd = Double.parseDouble(input);
                        } catch (NumberFormatException nfe) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Please enter a valid integer!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            return;
                        }

                        if (toAdd <= 0) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Please enter a non-zero and non-negative number!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            return;
                        }

                        recharge(currentUser, toAdd);

                        balanceInfo.setText(String.format("Balance: $%.1f", getBalance(currentUser)));

                        content.revalidate();
                        content.repaint();
                    }
                });

                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                centerContainer.remove(message);
                message = new JLabel("Account Information", 0);
                centerContainer.add(message);

                content.revalidate();
                content.repaint();
            }
        });

        setPricesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Change Prices for Seats");
                topPanel.add(headline);
                centerContainer.remove(message);
                centerContainer.remove(functionContainer);
                message = new JLabel("(---------------------------------------" +
                        " Change Price " +
                        "---------------------------------------)", 0);
                centerContainer.add(message);

                functionContainer = new JPanel();
                functionContainer.setLayout(new GridLayout(0, getColumns(), 10, 25));
                for (int i = 0; i < 10 * getColumns(); i++) {
                    int num = i + 1;
                    JButton currentButton = new JButton(num + "");

                    currentButton.setOpaque(true);
                    currentButton.setBorderPainted(false);

                    if (isReserved(num)) {
                        if (reservedBy(num).equals(currentUser)) {
                            currentButton.setBackground(Color.YELLOW);
                        } else {
                            currentButton.setBackground(Color.RED);
                        }
                    } else {
                        currentButton.setBackground(Color.GREEN);
                    }

                    currentButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (isReserved(num)) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        String.format("Sorry! Seat %d has already been reserved! " +
                                                "Can not change prices of reserved seats!", num),
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );

                                return;
                            } else {
                                double currentPrice = getPrice(num);
                                String input = JOptionPane.showInputDialog(
                                        null,
                                        String.format("Current price: $%.1f. Enter New Price:", currentPrice),
                                        "Change Price",
                                        JOptionPane.QUESTION_MESSAGE
                                );

                                if (input == null || input.isEmpty()) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Cancelled changing price",
                                            "Cancelled Operation",
                                            JOptionPane.INFORMATION_MESSAGE
                                    );

                                    return;
                                }

                                double newPrice;

                                try {
                                    newPrice = Double.parseDouble(input);
                                } catch (NumberFormatException nfe) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Please enter a valid integer!",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );

                                    return;
                                }
                                if (newPrice <= 0) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Please enter a non-zero or non-negative number!",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );

                                    return;
                                }

                                setPrice(num, newPrice);

                                JOptionPane.showMessageDialog(
                                        null,
                                        String.format("Successfully set the price of Seat %d to $%.1f", num, newPrice),
                                        "Success!",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }
                        }
                    });

                    functionContainer.add(currentButton);
                }

                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                content.revalidate();
                content.repaint();
            }
        });

        changeLayoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                topPanel.remove(headline);
                headline = new JLabel("Change Seating Arrangement");
                topPanel.add(headline);
                centerContainer.remove(functionContainer);

                functionContainer = new JPanel();
                functionContainer.setLayout(new GridLayout(3, 1));

                functionContainer.add(new JLabel(String.format("Columns:", getColumns())));
                JTextField columnsField = new JTextField(getColumns() + "", 10);
                functionContainer.add(columnsField);

                JButton submitButton = new JButton("Change Layout");
                functionContainer.add(submitButton);

                submitButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        int newColumns;

                        try {
                            newColumns = Integer.parseInt(columnsField.getText());

                            if (newColumns > 15 || newColumns <= 0) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Columns must be between 1 and 15! " +
                                                "The Cinema does not have enough room for more than 15 columns!",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );

                                return;
                            }
                        } catch (NumberFormatException nfe) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Please enter a valid integer!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            return;
                        }

                        changeLayout(newColumns);
                    }
                });

                centerContainer.add(functionContainer, BorderLayout.SOUTH);

                centerContainer.remove(message);
                message = new JLabel("Change Layout", 0);
                centerContainer.add(message);

                content.revalidate();
                content.repaint();
            }
        });

        logInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = passwordField.getText();
                if (logIn(username, password)) {
                    if (currentDay != 0) {
                        changeDay(currentDay, 0);
                        currentDay = 0;
                    }
                    loggedIn = true;
                    usernameField.setText("");
                    passwordField.setText("");

                    currentUser = username;
                    frame.setExtendedState(Frame.MAXIMIZED_BOTH);
                    frame.setLocationRelativeTo(null);
                    frame.setTitle(String.format("Welcome back, %s!", currentUser));

                    if (isAdmin(username)) {
                        userPanel.add(setPricesButton);
                        userPanel.add(changeLayoutButton);
                    } else {
                        try {
                            userPanel.remove(setPricesButton);
                            userPanel.remove(changeLayoutButton);
                        } catch (Exception ex) {
                            System.out.println(ex.getMessage());
                        }
                    }

                    centerContainer.removeAll();

                    topPanel.remove(headline);
                    headline = new JLabel(String.format("Welcome, %s! What would you like to do?", username));
                    topPanel.add(headline);
                    centerContainer.add(userPanel, BorderLayout.NORTH);

                    message = new JLabel("No Action Selected", 0);
                    functionContainer = new JPanel();
                    centerContainer.add(message);
                    centerContainer.add(functionContainer, BorderLayout.SOUTH);

                    bottomPanel.add(logOutButton);
                    content.revalidate();
                    content.repaint();

                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Username/Password Combination!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = passwordField.getText();


                if (username == null || username.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Username can not be empty!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                if (password.length() < 8) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Password has to be 8 or more characters!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                for (int i = 0; i < username.length(); i++) {
                    if ("_&*()^%$#@!><?/|\\}{[]`~".contains(String.valueOf(username.charAt(i)))) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Username can not have any special characters!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );

                        return;
                    }
                }

                boolean isAdmin = false;

                int ch = JOptionPane.showConfirmDialog(
                        null,
                        "Is this account an admin account?",
                        "Admin Privileges",
                        JOptionPane.YES_NO_OPTION
                );

                if (ch == JOptionPane.YES_OPTION) {
                    isAdmin = true;
                }

                if (signUp(username, password, isAdmin)) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Successfully signed up!",
                            "Success!",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Sorry! That username is taken!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                if (logIn(username, password)) {
                    if (currentDay != 0) {
                        changeDay(currentDay, 0);
                        currentDay = 0;
                    }
                    loggedIn = true;
                    usernameField.setText("");
                    passwordField.setText("");

                    currentUser = username;
                    frame.setExtendedState(Frame.MAXIMIZED_BOTH);
                    frame.setLocationRelativeTo(null);
                    frame.setTitle(String.format("Welcome, %s!", currentUser));

                    if (isAdmin(username)) {
                        userPanel.add(setPricesButton);
                        userPanel.add(changeLayoutButton);
                    } else {
                        try {
                            userPanel.remove(setPricesButton);
                            userPanel.remove(changeLayoutButton);
                        } catch (Exception ex) {
                            System.out.println(ex.getMessage());
                        }
                    }

                    centerContainer.removeAll();

                    topPanel.remove(headline);
                    headline = new JLabel(String.format("Welcome, %s! What would you like to do?", username));
                    topPanel.add(headline);
                    centerContainer.add(userPanel, BorderLayout.NORTH);

                    message = new JLabel("No Action Selected", 0);
                    functionContainer = new JPanel();
                    centerContainer.add(message);
                    centerContainer.add(functionContainer, BorderLayout.SOUTH);

                    bottomPanel.add(logOutButton);
                    content.revalidate();
                    content.repaint();

                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Username/Password Combination!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentDay != 0) {
                    changeDay(currentDay, 0);
                    currentDay = 0;
                }
                logout();

                loggedIn = false;
                currentUser = "None";
                frame.setSize(480, 240);
                frame.setLocationRelativeTo(null);
                frame.setTitle("Seat Reservation System");

                topPanel.remove(headline);
                headline = new JLabel("Welcome to the Seat Reservation System!");
                topPanel.add(headline);

                centerPanel.remove(centerContainer);
                centerContainer.removeAll();

                centerContainer.add(usernameFieldContainer, BorderLayout.NORTH);
                centerContainer.add(passwordFieldContainer);
                centerContainer.add(buttonsContainer, BorderLayout.SOUTH);

                centerPanel.add(centerContainer);

                bottomPanel.remove(logOutButton);

                content.revalidate();
                content.repaint();
            }
        });

        changeDayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

                String dayChoice = (String) JOptionPane.showInputDialog(
                        null,
                        "Choose a Day:",
                        "Choose a Day of the Week",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        days,
                        days[currentDay]
                );

                if (dayChoice == null || dayChoice.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Cancelled changing day",
                            "Cancelled Operation",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    return;
                }

                int tempDay = currentDay;
                currentDay = switch (dayChoice) {
                    case "Monday" -> 0;
                    case "Tuesday" -> 1;
                    case "Wednesday" -> 2;
                    case "Thursday" -> 3;
                    case "Friday" -> 4;
                    case "Saturday" -> 5;
                    case "Sunday" -> 6;
                    default -> -1;
                };

                changeDay(tempDay, currentDay);
                reserveButton.doClick();
            }
        });

        centerPanel.add(centerContainer, BorderLayout.NORTH);


        content.add(centerPanel);
        content.add(topPanel, BorderLayout.NORTH);
        content.add(leftPanel, BorderLayout.WEST);
        content.add(rightPanel, BorderLayout.EAST);
        content.add(bottomPanel, BorderLayout.SOUTH);
    }

    public boolean logIn(String username, String password) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("LOG_IN");
            writer.flush();

            writer.println(String.format("%s|%s", username, password));
            writer.flush();

            String result = reader.readLine();

            return result.equals("True");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public void logout() {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("LOG_OUT");
            writer.flush();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean isAdmin(String username) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("IS_ADMIN");
            writer.flush();

            writer.println(username);
            writer.flush();

            String result = reader.readLine();

            return result.equals("True");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public String reservedBy(int seatNumber) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("RESERVED_BY");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            String result = reader.readLine();

            return result;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }

    public boolean isReserved(int seatNumber) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("IS_RESERVED");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            String result = reader.readLine();

            return result.equals("True");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean setReserved(int seatNumber) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("SET_RESERVED");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            String result = reader.readLine();

            return result.equals("True");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public void deleteUser(String username, String password) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("DELETE_USER");
            writer.flush();

            writer.println(String.format("%s|%s", username, password));
            writer.flush();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public int[] getSeats(String username) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("GET_SEATS");
            writer.flush();

            writer.println(username);
            writer.flush();

            int size = Integer.parseInt(reader.readLine());
            int[] seatNumberArray = new int[size];
            for (int i = 0; i < size; i++) {
                int currentSeatNumber = Integer.parseInt(reader.readLine());
                seatNumberArray[i] = currentSeatNumber;
            }

            return seatNumberArray;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return new int[]{};
    }

    public boolean unbook(int seatNumber) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("UNBOOK_SEAT");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            String result = reader.readLine();

            return result.equals("True");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean signUp(String username, String password, boolean isAdmin) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("SIGN_UP");
            writer.flush();

            writer.println(String.format("%s|%s", username, password));
            writer.flush();

            if (isAdmin) {
                writer.println(1);
            } else {
                writer.println(0);
            }

            writer.flush();

            int exitCode = Integer.parseInt(reader.readLine());

            return exitCode == 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public double getPrice(int seatNumber) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("GET_PRICE");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            double result = Double.parseDouble(reader.readLine());

            return result;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return -1;
    }

    public void setPrice(int seatNumber, double price) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("SET_PRICE");
            writer.flush();

            writer.println(seatNumber);
            writer.flush();

            writer.println(price);
            writer.flush();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public double getBalance(String username) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("GET_BALANCE");
            writer.flush();

            writer.println(username);
            writer.flush();

            double balance = Double.parseDouble(reader.readLine());
            return balance;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public void recharge(String username, double toAdd) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("RECHARGE_BALANCE");
            writer.flush();

            writer.println(username);
            writer.flush();

            writer.println(toAdd);
            writer.flush();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public int getColumns() {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("GET_COLUMNS");
            writer.flush();

            int columns = Integer.parseInt(reader.readLine());
            return columns;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return -1;
    }

    public void changeLayout(int columns) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("CHANGE_LAYOUT");
            writer.flush();

            writer.println(columns);
            writer.flush();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void changeDay(int currDay, int newDay) {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("CHANGE_DAY");
            writer.flush();

            writer.println(currDay);
            writer.flush();

            writer.println(newDay);
            writer.flush();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public int getDay() {
        try (
                var socket = new Socket("localhost", 4242);
                var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                var writer = new PrintWriter(socket.getOutputStream());
        ) {
            writer.println("GET_DAY");
            writer.flush();

            int currDay = Integer.parseInt(reader.readLine());
            return currDay;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }
}
