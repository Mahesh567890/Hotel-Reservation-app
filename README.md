# Hotel Reservation Application

Simple console-based hotel reservation application implemented in Java.  
Provides a minimal CLI for creating customers, adding rooms (including free rooms), searching for available rooms, and creating reservations.

## Features
- Create and manage customers (email validation included).
- Add rooms (normal and free rooms).
- Search available rooms for a date range.
- Book rooms and list reservations.
- Admin and Main menus implemented as interactive console menus.

## Project structure (key files)
- Main entry: `HotelApplication` — starts the interactive CLI.  
- Menus and input:
  - `MainMenu` — main user menu.
  - `AdminMenu` — admin operations.
  - `InputHandler` — validated console input helpers.
- API layer:
  - `HotelResource` — customer-facing API.
  - `AdminResource` — admin-facing API.
- Services (singletons):
  - `CustomerService` — manages customers.
  - `ReservationService` — manages rooms & reservations.
- Models:
  - `Customer`, `IRoom`, `Room`, `FreeRoom`, `Reservation`, `RoomType`.
- Utilities:
  - `Driver` — quick model tests.
  - `App` — placeholder simple app entry.

## How to run (command line)
1. Compile sources into `bin`:
   - Unix/macOS:
     ```sh
     mkdir -p bin
     find src -name '*.java' -print | xargs javac -d bin
     ```
   - Windows (PowerShell):
     ```powershell
     mkdir bin
     Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { javac -d bin $_.FullName }
     ```
2. Run the application:
   ```sh
   java -cp bin HotelApplication