# Event Planning Management System

A dynamic web application built using Java (Servlets & JSP), MySQL, Bootstrap, and JavaScript to manage and organize events efficiently.

## Project Structure

event-planning/
│
├── src/
│ └── main/
│ ├── java/
│ │ ├── model/
│ │ ├── service/
│ │ ├── servlet/
│ │ └── utils/
│ └── webapp/
│ ├── WEB-INF/
│ │ └── web.xml
│ ├── META-INF/
│ └── \*.jsp
│
├── sql/
│ └── event_planning_schema.sql
│
├── .classpath
├── .project
├── .gitignore
└── README.md

## How to Run

1. Import the project into **Eclipse** or **IntelliJ** as a **Dynamic Web Project**.
2. Ensure **Apache Tomcat** is configured in your IDE.
3. Create the database using the provided SQL script:  
   `sql/event_planning_schema.sql`
4. Start the Tomcat server and run the project.
5. Open your browser and navigate to:  
   `http://localhost:8080/event_planning/`

## Technologies Used

- Java (Servlets, JSP)
- MySQL
- Bootstrap CSS
- JavaScript
- Apache Tomcat

## Author

Koshigawarman Yoganathan
