# Project Proposal: CareFlow

**Hospital Management and Appointment Booking System**

**Course:** Software Engineering – Week 3, Activity 2  
**Team:** Muayad Sarsour (Product Owner), Ehab Maher Ali Mohra (Scrum Master), Iyad (Developer), Malek (Developer)  
**Repository:** https://github.com/MuayadSarsour/CareFlow  
**Date:** 28 November 2026  

## 1. Project Overview

CareFlow is a web-based hospital management and appointment booking system. Patients can create an account and book an appointment with the right doctor online, doctors can see their daily schedule and record visit notes, and reception and admin staff manage patients, doctors and working hours in one place. The goal is to replace phone calls, paper records and long queues with one simple, organized system.

## 2. Problem Statement

In many local hospitals and clinics, appointments are still booked by phone or in person and written on paper or in separate spreadsheets. This leads to:

- **Long queues and waiting times:** patients must come early or call many times just to get an appointment.
- **Double bookings and lost appointments:** there is no shared, up-to-date schedule.
- **Missing patient history:** doctors often start a visit without the patient's previous notes.
- **No clear picture for management:** daily workload, no-shows and doctor availability are not measured.

CareFlow is needed to give everyone the same accurate information: patients see real free time slots, doctors know who is coming and their history, and staff manage the day without paperwork.

## 3. Target Users

### Primary User Type 1: Patient

- **Description:** People of any age who need to see a doctor, using a phone or a computer.
- **Goals:** Create an account, find the right department and doctor, book, view, cancel or reschedule appointments, and keep personal details up to date.
- **Pain Points:** Calling many times or waiting in line just to get an appointment, not knowing which doctor is available, and forgetting appointment dates.

### Primary User Type 2: Doctor

- **Description:** Physicians in the hospital departments who examine and follow up patients.
- **Goals:** See today's appointments in order, read the patient's previous visits before the examination, and record the diagnosis and notes after each visit.
- **Pain Points:** Unorganized daily lists, patient history spread across paper files, and no time to search for old records.

### Secondary User Type 3: Receptionist

- **Description:** Front-desk staff who receive patients at the hospital.
- **Goals:** Register walk-in patients quickly, find a patient record by name, phone number or national ID, and mark appointments as Arrived, Completed or No-show.
- **Pain Points:** Duplicate patient records, searching through paper files, and no live view of the day's appointments.

### Secondary User Type 4: Admin

- **Description:** Staff responsible for managing the system and the hospital's doctors.
- **Goals:** Add and update doctor profiles, set doctors' working days and time slots, follow the daily numbers and export reports.
- **Pain Points:** Outdated doctor information, schedules that are hard to change, and reports prepared by hand.

## 4. Core Features (Must-Have for MVP)

1. **User Accounts and Role-Based Login** (Stories 1, 2)
   - **Description:** Patients register with their name, phone number, email and password. All users log in and see only the pages of their role (Patient, Doctor, Receptionist, Admin).
   - **User Benefit:** Every user gets a personal, secure space, and private medical data stays protected.

2. **Doctor Management** (Story 3)
   - **Description:** The admin adds, edits and deactivates doctor profiles with their department and specialty.
   - **User Benefit:** Patients always see correct and up-to-date doctor information.

3. **Doctor Availability** (Story 4)
   - **Description:** The admin sets each doctor's working days, hours and appointment length (for example 20 minutes), and the system creates the time slots.
   - **User Benefit:** Patients can only book times when the doctor is really available.

4. **Online Appointment Booking** (Stories 5, 6)
   - **Description:** The patient chooses a department, a doctor and a free time slot and books it. The system prevents double booking, and the patient sees upcoming and past appointments.
   - **User Benefit:** Patients get an appointment in minutes without calling or waiting in line.

5. **Doctor's Daily Schedule** (Story 7)
   - **Description:** The doctor sees today's appointments ordered by time with each patient's name.
   - **User Benefit:** Doctors can prepare for each patient before they arrive.

6. **Patient Registration at Reception** (Story 8)
   - **Description:** The receptionist registers walk-in patients or finds existing ones by name, phone number or national ID.
   - **User Benefit:** Patients without an account are still served, and no patient is registered twice.

## 5. Additional Features

### Should-Have (planned for Sprints 3–4)

1. **Cancel and Reschedule Appointments** – patients cancel or move an appointment, and the time slot becomes free for others (Stories 9, 10).
2. **Visit Notes** – doctors record the diagnosis and notes after each visit (Story 11).
3. **Patient Case History** – doctors see all previous visits and notes of a patient (Story 12).
4. **Appointment Status** – receptionists mark appointments as Arrived, Completed or No-show (Story 13).
5. **Update My Profile** – patients update their phone number and personal details (Story 14).

### Nice-to-Have (Sprints 5–6, if time permits)

6. **Appointment Reminders** – an in-app reminder one day before the appointment (Story 15).
7. **Search Doctors** – search doctors by name or specialty (Story 16).
8. **Summary Dashboard** – daily numbers of appointments, patients and doctors for the admin (Story 17).
9. **Export Reports** – export appointment lists as PDF or Excel files (Story 18).

**Future ideas (Icebox, not this semester):** SMS or WhatsApp reminders, online payment, a mobile app, uploading lab results, and an Arabic interface.

## 6. Technical Stack

### Frontend

- **Framework:** HTML5, CSS3 and JavaScript with Thymeleaf server-side templates
- **Styling:** Bootstrap 5 (responsive on phones and computers)
- **Additional Libraries:** Chart.js for the summary dashboard (Sprint 6)

### Backend

- **Framework:** Java 21 with Spring Boot (Spring MVC), built with Maven
- **API:** Spring MVC controllers that return pages, plus small REST (JSON) endpoints where a page needs live data, such as free time slots
- **Authentication:** Session-based login with Spring Security, role-based access and BCrypt password hashing

### Database

- **DBMS:** MySQL 8
- **ORM:** Spring Data JPA (Hibernate)

### Development Tools

- **Version Control:** Git/GitHub (a branch for each feature + pull requests)
- **Project Management:** GitHub Projects (board, issues, labels and sprint milestones)
- **Testing:** JUnit 5 and Mockito (Spring Boot Test)
- **CI/CD:** GitHub Actions to build the project and run the tests on every pull request (if applicable)
- **IDE:** VS Code or IntelliJ IDEA

**Why this stack?** One language (Java) for the whole backend, Spring Boot gives security and database access out of the box, and MySQL is free, reliable and well supported by Spring Boot. This lets the team learn quickly and focus on the features.

## 7. System Architecture

CareFlow uses a layered (MVC) architecture inside one Spring Boot application:

```
Users (Patient, Doctor, Receptionist, Admin)
        |  web browser
        v
Frontend: Thymeleaf + Bootstrap pages
        |  HTTP requests
        v
+------------- CareFlow (Spring Boot application) -------------+
|  Spring Security  ->  checks login and role                   |
|  Controllers      ->  Spring MVC, receive requests            |
|  Services         ->  business rules                          |
|  Repositories     ->  Spring Data JPA                         |
+--------------------------------------------------------------+
        |  SQL
        v
MySQL database
```

- **Frontend:** Thymeleaf pages styled with Bootstrap, shown in the browser.
- **Spring Security:** checks that the user is logged in and has the right role for every page.
- **Controllers:** receive each request and choose the page or data to return.
- **Services:** hold the business rules, for example preventing two bookings of the same time slot.
- **Repositories:** read and write data in MySQL using Spring Data JPA.

**Main data entities:** User (with role), Patient, Doctor, Department, Time Slot, Appointment and Visit Note.

## 8. Project Timeline

Six sprints of two weeks each, matching the sprint milestones on GitHub:

| Sprint | Dates | Focus | Stories | Points |
|---|---|---|---|---|
| 1 | 28 Nov – 12 Dec 2026 | Project setup, patient registration, login, doctor profiles | 1–3 | 13 |
| 2 | 13 – 26 Dec 2026 | Doctor availability, booking, my appointments, daily schedule, reception registration | 4–8 | 24 |
| 3 | 27 Dec 2026 – 9 Jan 2027 | Cancel and reschedule, visit notes | 9–11 | 13 |
| 4 | 10 – 23 Jan 2027 | Case history, appointment status, profile update | 12–14 | 8 |
| 5 | 24 Jan – 6 Feb 2027 | Reminders, doctor search, testing and bug fixes | 15–16 | 8 |
| 6 | 7 – 20 Feb 2027 | Dashboard, reports, final testing and presentation prep | 17–18 | 13 |
| **Total** | **12 weeks** | **18 user stories** | **1–18** | **79** |

Testing is part of every sprint (Definition of Done), and every sprint ends with a Sprint Review and a Retrospective.

## 9. Success Criteria

The project will be considered successful if:

- [ ] All 8 Must-Have stories are implemented and pass their acceptance criteria
- [ ] A patient can register, book an appointment and see it in "My Appointments" without errors
- [ ] A doctor can open the daily schedule and sees only his own appointments
- [ ] The same time slot can never be booked twice
- [ ] Code is reviewed through pull requests, well-documented and maintainable
- [ ] Test coverage is at least 70%
- [ ] The application is responsive and user-friendly on phones and computers
- [ ] Security best practices are followed: hashed passwords and role-based access on every page

## 10. Risks and Mitigation

**Risk 1:** A team member is unavailable (exams, illness, power or internet cuts).  
**Mitigation:** Push work to GitHub every day, keep tasks small and clear in the issues, and share knowledge so any member can continue another member's story.

**Risk 2:** Technical complexity: the team is still learning Spring Boot and Spring Security.  
**Mitigation:** Set up the base project and the login early in Sprint 1, follow the official guides, and finish the MVP before any extra features.

**Risk 3:** Integration issues and merge conflicts between members' work.  
**Mitigation:** A branch for each feature, small pull requests, code review before merging, and pulling from main often.

**Risk 4:** Sprint 2 is heavier than the other sprints (24 points).  
**Mitigation:** Start the time slot and booking logic early; any unfinished story moves to the lighter Sprints 3–4.

**Risk 5:** Scope creep: new ideas during the semester.  
**Mitigation:** The Product Owner controls the backlog; new ideas go to the Icebox unless the whole team agrees.

## 11. Team Roles and Responsibilities

**Muayad Sarsour – Product Owner:**
- Manages the product backlog and defines priorities
- Accepts completed work against the acceptance criteria
- Owns the patient experience and reports stories

**Ehab Maher Ali Mohra – Scrum Master:**
- Facilitates the Scrum ceremonies (planning, standups, review, retrospective)
- Removes blockers and tracks progress on the GitHub Projects board
- Develops the staff tools and the summary dashboard

**Iyad – Developer 1 (Lead Developer: Backend and Booking):**
- Project setup and backend architecture
- Database design
- Booking and scheduling logic

**Malek – Developer 2 (Accounts and Medical Records):**
- Registration, login and role-based access
- Patient registration at reception
- Visit notes and patient case history

**Note:** All members contribute to all areas; these are their primary focuses.

## 12. Deliverables

- Working web application (CareFlow)
- Source code on GitHub: https://github.com/MuayadSarsour/CareFlow
- Documentation (README, user guide and API notes)
- Test suite (JUnit)
- Presentation slides
- Demo video

---

**Approved by Team:**
- Muayad Sarsour - 28/11/2026
- Ehab Maher Ali Mohra - 28/11/2026
- Iyad - 28/11/2026
- Malek - 28/11/2026

**Instructor Approval:** ________________ Date: _______
