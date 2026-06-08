# Advance Multi-Utility Converter System

A Java Swing desktop application that provides a suite of utility converters with user registration, login, password reset, and category-based converter screens.

## Features

- User registration with username, email, mobile number, and password
- Login using username, email, or mobile number
- Password reset using registered email
- Multiple converter categories, including:
  - Angle
  - Area
  - Currency
  - Distance
  - Energy
  - Mass
  - Temperature
  - Time
- Modern Swing-based GUI with navigation between screens
- Logout support and session-aware converter selection

## Project Structure

- `MainApp.java` - Main application entry point and GUI management
- `UserAuth.java` - Handles authentication, registration, and password recovery
- `User.java` - User model for storing account details
- `AngleConverter.java` - Angle conversion utility
- `AreaConverter.java` - Area conversion utility
- `CurrencyConverter.java` - Currency conversion utility
- `DistanceCalculator.java` - Distance conversion utility
- `EnergyConverter.java` - Energy conversion utility
- `MassConverter.java` - Mass conversion utility
- `TemperatureConverter.java` - Temperature conversion utility
- `TimeConverter.java` - Time conversion utility
- `GUI.java` - Shared UI constants and styling
- `users.txt` - Data file for persisted user accounts

## Requirements

- Java Development Kit (JDK) 8 or higher

## Running the Application

1. Open a terminal in the project directory.
2. Compile all Java files:

```sh
javac *.java
```

3. Run the application:

```sh
java MainApp
```

## Application Flow

1. `MainApp.main()` starts.
2. `SwingUtilities.invokeLater()` safely initializes the GUI.
3. `MainApp.init()` builds all screens and registers them in a `CardLayout`.
4. Registration screen is displayed as the default screen.
5. The user fills in Username, Email, Mobile, and Password fields.
6. `UserAuth.register()` validates inputs and saves data to `users.txt`.
7. On successful registration, the application navigates to the login screen.
8. The user enters Identity (Username / Email / Mobile) and Password.
9. `UserAuth.login()` scans `users.txt` and verifies credentials.
10. On successful login, `activeUser` is set, and the Converter Selector Hub is displayed.
11. Selector Hub shows 8 converter category cards: Angle, Area, Currency, Distance, Energy, Mass, Temperature, Time.
12. The user clicks a category card, which triggers `openConverter()`.
13. `MainApp` shows the selected converter panel built by the converter class via `GUI.buildPanel()`.
14. The user enters a value and selects source and target units.
15. The converter's `ConvertFn.apply()` performs the conversion calculation.
16. The converted result is displayed in the converter panel.
17. The user can click `← Back` to return to the Selector Hub, or `Logout` to return to the Login screen.

## Notes

- The application uses a local `users.txt` file to store user account data.
- If the file does not exist yet, the application should create it automatically when the first user registers.
- The GUI is built with standard Java Swing components and a card layout for screen navigation.

## License

This project does not include a specific license. Add a `LICENSE` file if you want to define usage terms.
