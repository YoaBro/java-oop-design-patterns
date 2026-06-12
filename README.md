# Java OOP Design Patterns

## Overview

This repository contains two small console-based Java projects created for a university assignment in Object-Oriented Programming and design patterns:

- a flight management demonstration
- a course registration demonstration

The projects focus on practicing class design, interfaces, inheritance, polymorphism, and selected design patterns. They are educational examples rather than production systems.

## Project Context

Both mini-projects were developed as parts of the same coursework assignment. Each uses a limited problem domain to demonstrate how OOP concepts and design patterns can organize responsibilities and make behavior easier to extend.

## Included Projects

### Flight Management System

The flight project models airlines, sub-airlines, and flights. Its main program builds a sample airline hierarchy, sorts flights using different criteria, and demonstrates notifications when flight details change.

Main entities include `Airline`, `Flight`, `Passenger`, and `AirlineEmployee`.

Patterns demonstrated:

- **Strategy:** `FlightSearchContext` works with interchangeable search implementations for price, departure time, and flight duration.
- **Composite:** `Airline` and `Flight` share the `AirlineComponent` interface, allowing airlines to contain flights or other airlines in a hierarchy.
- **Observer:** `ObservableFlight` notifies registered passengers and airline employees when a flight is updated.

Entry point: `aviation.unit.FlightManagementSystem`

### Course Registration System

The course registration project provides a basic interactive console flow for registering users, logging in, creating courses, enrolling students, cancelling enrollment, and joining course waiting lists.

Main entities include `User`, `Student`, `Lecturer`, `Tutor`, and `Course`. Role-specific menu classes expose different actions to each user type.

Patterns demonstrated:

- **Singleton:** `CourseRegistrationSystem` provides one shared system instance for managing users and courses.
- **Observer:** students implement `CourseObserver` and can receive a notification when a seat becomes available in a course.
- **Factory-style creation and dispatch:** `UserRegisterFactory` creates role-specific user objects, while `MenuFactory` selects the appropriate menu for a logged-in user. These are small educational implementations rather than a complete factory framework.

Entry point: `CourseRegSys.Main`

## Program Flow

The following diagram summarizes the main execution flow of both mini-projects:

```mermaid
flowchart TB
    START([Choose a project entry point])

    subgraph FMS["Flight Management System"]
        FLIGHT[Run FlightManagementSystem]
        FLIGHT --> BUILD[Create airlines, sub-airlines, and flights]
        BUILD --> TREE[Build and display airline hierarchy<br/>Composite Pattern]
        TREE --> SELECT[Select a flight-search strategy]
        SELECT --> SORT[Sort flights by price,<br/>departure time, or duration<br/>Strategy Pattern]
        SORT --> SUBSCRIBE[Register passengers and employees<br/>as flight observers]
        SUBSCRIBE --> CHANGE[Update flight time or price]
        CHANGE --> NOTIFY[Notify registered observers<br/>Observer Pattern]
        NOTIFY --> FEND([Demo complete])
    end

    subgraph CRS["Course Registration System"]
        COURSE[Run CourseRegSys.Main]
        COURSE --> MENU[Open main console menu]
        MENU --> ACTION{Choose an action}
        ACTION -->|Register| REGISTER[Create a Student, Lecturer, or Tutor<br/>UserRegisterFactory]
        REGISTER --> ROLEMENU[Open role-specific menu<br/>MenuFactory]
        ACTION -->|Login| LOGIN[Validate user ID and password]
        LOGIN -->|Valid| ROLEMENU
        LOGIN -->|Invalid| MENU

        ROLEMENU --> ROLE{User role}
        ROLE -->|Lecturer or Tutor| STAFF[Create or delete courses]
        ROLE -->|Student| STUDENT[View, register for, or leave courses]
        STUDENT --> SPACE{Seat available?}
        SPACE -->|Yes| ENROLL[Enroll student]
        SPACE -->|No| WAIT[Offer waiting-list registration]
        ENROLL --> CANCEL{Enrollment cancelled later?}
        CANCEL -->|Yes| ALERT[Notify waiting-list students<br/>Observer Pattern]
        CANCEL -->|No| ROLEMENU
        WAIT --> ROLEMENU
        ALERT --> ROLEMENU
        STAFF --> ROLEMENU
        ROLEMENU -->|Logout| MENU
        ACTION -->|Exit| CEND([Program ends])
    end

    START --> FLIGHT
    START --> COURSE
```

## OOP Principles Demonstrated

- **Encapsulation:** classes keep their state in private fields and expose operations through methods.
- **Inheritance and abstract classes:** `Student`, `Lecturer`, and `Tutor` extend the abstract `User` class and reuse its shared user behavior.
- **Polymorphism:** search strategies, observers, airline components, menus, and user types are handled through shared interfaces or base types.
- **Interfaces:** contracts such as `FlightSearchStrategy`, `AirlineComponent`, `Observer`, `CourseObserver`, and `Menu` separate expected behavior from its implementations.
- **Composition:** airlines contain other airline components, courses contain enrollment and waiting-list state, and the system manager coordinates collections of users and courses.
- **Separation of responsibilities:** search algorithms, notifications, user creation, menus, and system coordination are placed in separate classes.

## Technologies Used

- Java 11 or later
- Java standard library
- Eclipse project metadata

No external libraries or build tools are required.

## Project Structure

```text
src/
|-- aviation/
|   `-- unit/          # Flight hierarchy, search strategies, and notifications
`-- CourseRegSys/      # Users, courses, menus, enrollment, and waiting lists
```

## How to Run

### PowerShell

From the repository root, compile all source files into an `out` directory:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Recurse -Filter *.java src
javac --release 11 -d out $sources.FullName
```

Run the flight demonstration:

```powershell
java -cp out aviation.unit.FlightManagementSystem
```

Run the interactive course registration demonstration:

```powershell
java -cp out CourseRegSys.Main
```

### Eclipse

Import the repository using **File > Import > General > Existing Projects into Workspace**. Then run either `FlightManagementSystem.java` or `Main.java` as a Java application.

## Limitations

- The projects are coursework demonstrations, not complete real-world applications.
- All data is stored in memory and is lost when a program exits.
- Interaction is limited to console input and output.
- There is no database, networking layer, graphical interface, or external service integration.
- Input validation and error handling are basic.
- No automated tests are included in the repository.
- Some implementation choices prioritize demonstrating course concepts over robustness or polish.

## Future Improvements

- Add unit tests for sorting, enrollment, waiting lists, and object creation.
- Improve input validation and recovery from invalid console input.
- Make the command-line menus clearer and more consistent.
- Add optional persistence for users, courses, and flights.
- Refine naming, remove unused code, and simplify duplicated logic.

## Notes

Assignment and submission documents are intentionally not part of the public repository. The source code is presented as an educational record of practicing Java OOP and design-pattern concepts.
