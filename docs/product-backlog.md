# Product Backlog: CareFlow

**Hospital Management and Appointment Booking System**  
Software Engineering – Week 3, Activity 3: User Stories & Backlog

## Backlog Summary

| Priority | Stories | Story Points | Sprints |
|---|---|---|---|
| Must-Have | 8 | 37 | 1–2 |
| Should-Have | 6 | 21 | 3–4 |
| Nice-to-Have | 4 | 21 | 5–6 |
| **Total** | **18** | **79** | **1–6** |

Story points use the Fibonacci scale (1, 2, 3, 5, 8, 13). No story is 21 points or more, so every story fits in one sprint.

## User Types

| User Type | Description | Main Needs |
|---|---|---|
| Patient (Primary) | People who need to see a doctor. | Create an account, book, view and cancel appointments. |
| Doctor (Primary) | Physicians who examine and follow up patients. | See the daily schedule, the case history and add visit notes. |
| Receptionist (Secondary) | Front-desk staff who receive patients. | Register patients, find records and update appointment status. |
| Admin (Secondary) | Staff who manage the system. | Manage doctors and their working hours, and follow reports. |

## Story Authors

| Scrum Role | Name | Area | Stories | Points |
|---|---|---|---|---|
| Product Owner | Muayad Sarsour | Patient experience and reports | 6, 14, 15, 16, 18 | 21 |
| Scrum Master | Ehab Maher Ali Mohra | Staff tools and dashboard | 3, 7, 13, 17 | 16 |
| Developer 1 | Iyad | Booking and scheduling | 4, 5, 9, 10 | 21 |
| Developer 2 | Malek | Accounts and medical records | 1, 2, 8, 11, 12 | 21 |

## Definition of Done (for every story)

- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

---

## Must-Have Stories (Priority 1) – Sprints 1–2

### User Story #1: Patient Registration

**Title:** Patient Registration  
**Milestone:** Sprint 1  
**Assignee:** Malek (Developer 2)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 5  

**User Story:**  
As a new patient  
I want to create an account with my name, phone number, email and password  
So that I can book and track my appointments online

**Acceptance Criteria:**
1. Given I am on the registration page  
   When I enter valid details and press "Create Account"  
   Then my account is created  
   And I see a success message
2. Given I am on the registration page  
   When I enter an email that is already registered  
   Then I see "An account with this email already exists"  
   And I see a link to the login page
3. Given I am on the registration page  
   When I enter a password shorter than 8 characters  
   Then I see "Password must be at least 8 characters"  
   And the account is not created
4. Given I leave a required field empty  
   When I submit the form  
   Then the empty field is highlighted  
   And the form is not submitted

**Tasks:**
- [ ] Create the User and Patient entities and repositories (Spring Data JPA)
- [ ] Build the registration page (Thymeleaf + Bootstrap)
- [ ] Add form validation (required fields, valid email, password of at least 8 characters)
- [ ] Check that the email is not already registered
- [ ] Hash the password with BCrypt before saving
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #2: User Login

**Title:** User Login  
**Milestone:** Sprint 1  
**Assignee:** Malek (Developer 2)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 3  

**User Story:**  
As a registered user (patient, doctor or staff)  
I want to log in with my email and password  
So that I can reach the pages and data that belong to my role

**Acceptance Criteria:**
1. Given I have an account  
   When I enter the correct email and password  
   Then I am logged in  
   And I am taken to the home page for my role
2. Given I am on the login page  
   When I enter a wrong email or password  
   Then I see "Incorrect email or password"  
   And I stay on the login page
3. Given I am logged in as a patient  
   When I try to open a doctor or admin page  
   Then I see "Access denied"
4. Given I am logged in  
   When I click "Logout"  
   Then I am logged out  
   And I return to the login page

**Tasks:**
- [ ] Configure Spring Security with form login and logout
- [ ] Build the login page
- [ ] Add the roles (Patient, Doctor, Receptionist, Admin) and send each role to its home page
- [ ] Block pages that do not belong to the user's role ("Access denied" page)
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #3: Manage Doctor Profiles

**Title:** Manage Doctor Profiles  
**Milestone:** Sprint 1  
**Assignee:** Ehab Maher Ali Mohra (GitHub: Ehab-Mohra)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 5  
**Depends on:** Story 2 (User Login)  

**User Story:**  
As an admin  
I want to add, edit and deactivate doctor profiles with their department and specialty  
So that patients always see correct and up-to-date doctor information

**Acceptance Criteria:**
1. Given I am on the doctors page  
   When I add a doctor with name, department and specialty  
   Then the doctor appears in the doctors list
2. Given a doctor exists  
   When I edit their specialty and save  
   Then the new specialty is shown on all pages
3. Given a doctor has left the hospital  
   When I deactivate their profile  
   Then patients can no longer book with this doctor  
   And their old appointment records are kept
4. Given I am adding a doctor  
   When the name or department is missing  
   Then I see an error message  
   And the doctor is not saved

**Tasks:**
- [ ] Create Doctor entity (name, department, specialty, active)
- [ ] Create DoctorRepository with Spring Data JPA
- [ ] Build the doctors list page (Thymeleaf + Bootstrap)
- [ ] Build the add/edit doctor form with validation
- [ ] Add a deactivate button that keeps old appointments
- [ ] Make the page available to Admin only
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #4: Set Doctor Availability

**Title:** Set Doctor Availability  
**Milestone:** Sprint 2  
**Assignee:** Iyad (Developer 1)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 5  
**Depends on:** Story 3 (Manage Doctor Profiles)  

**User Story:**  
As an admin  
I want to set each doctor's working days and appointment time slots  
So that patients can only book times when the doctor is actually available

**Acceptance Criteria:**
1. Given a doctor exists  
   When I set working days (Sunday to Thursday) and hours (9:00 to 13:00) with 20-minute slots  
   Then the matching time slots are created
2. Given a doctor's working hours are set  
   When I change them  
   Then only future free slots are updated  
   And already booked appointments stay unchanged
3. Given I am setting working hours  
   When I enter an end time earlier than the start time  
   Then I see "End time must be after start time"  
   And nothing is saved

**Tasks:**
- [ ] Create the Availability and TimeSlot entities
- [ ] Build the working hours form for each doctor (days, start time, end time, slot length)
- [ ] Generate the time slots from the working hours
- [ ] Update only future free slots when the hours change
- [ ] Validate that the end time is after the start time
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #5: Book an Appointment

**Title:** Book an Appointment  
**Milestone:** Sprint 2  
**Assignee:** Iyad (Developer 1)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 8  
**Depends on:** Story 2 (User Login), Story 4 (Set Doctor Availability)  

**User Story:**  
As a patient  
I want to choose a department, a doctor and a free time slot, then book it  
So that I can get an appointment without calling or waiting in line at the hospital

**Acceptance Criteria:**
1. Given I am logged in as a patient  
   When I choose a department and a doctor  
   Then I see only the doctor's free time slots for the next 14 days
2. Given I see a free time slot  
   When I click "Book"  
   Then the appointment is confirmed  
   And I see the date, the time and the doctor's name
3. Given a time slot is already booked  
   When I view the doctor's schedule  
   Then that slot is shown as unavailable  
   And I cannot select it
4. Given two patients open the same free slot  
   When both press "Book" at the same moment  
   Then only one booking succeeds  
   And the other patient sees "This time was just taken, please choose another"
5. Given I already have an appointment with a doctor on a certain day  
   When I try to book another one with the same doctor on the same day  
   Then I see "You already have an appointment with this doctor on this day"

**Tasks:**
- [ ] Create the Appointment entity and repository
- [ ] Build the booking page: choose a department, then a doctor, then a free slot
- [ ] Load the free slots for the next 14 days (REST endpoint returning JSON)
- [ ] Prevent double booking with a unique constraint on the time slot and a transaction
- [ ] Block a second appointment with the same doctor on the same day
- [ ] Show the confirmation with the date, time and doctor
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #6: View My Appointments

**Title:** View My Appointments  
**Milestone:** Sprint 2  
**Assignee:** Muayad Sarsour (GitHub: MuayadSarsour)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 3  
**Depends on:** Story 5 (Book an Appointment)  

**User Story:**  
As a patient  
I want to see a list of my upcoming and past appointments  
So that I always know when and with which doctor my next visit is

**Acceptance Criteria:**
1. Given I have booked appointments  
   When I open "My Appointments"  
   Then I see my upcoming appointments sorted by date with the doctor, department, date and time
2. Given I have past appointments  
   When I open the "Past" tab  
   Then I see my previous visits and their status
3. Given I have no appointments  
   When I open "My Appointments"  
   Then I see "You have no appointments yet"  
   And I see a "Book an appointment" button

**Tasks:**
- [ ] Add a query for the logged-in patient's appointments
- [ ] Build the "My Appointments" page with "Upcoming" and "Past" tabs
- [ ] Sort upcoming appointments by date and show the doctor, department, date and time
- [ ] Show "You have no appointments yet" with a "Book an appointment" button
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #7: Doctor's Daily Schedule

**Title:** Doctor's Daily Schedule  
**Milestone:** Sprint 2  
**Assignee:** Ehab Maher Ali Mohra (GitHub: Ehab-Mohra)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 3  
**Depends on:** Story 2 (User Login), Story 5 (Book an Appointment)  

**User Story:**  
As a doctor  
I want to see the list of my appointments for today  
So that I can prepare for each patient before they arrive

**Acceptance Criteria:**
1. Given I am logged in as a doctor  
   When I open my schedule  
   Then I see today's appointments ordered by time with each patient's name
2. Given I have no appointments today  
   When I open my schedule  
   Then I see "No appointments today"
3. Given I am logged in as a doctor  
   When I view the schedule  
   Then I see only my own appointments, not other doctors' appointments

**Tasks:**
- [ ] Add a query for today's appointments of the logged-in doctor, ordered by time
- [ ] Build the daily schedule page (Thymeleaf + Bootstrap)
- [ ] Show "No appointments today" when the list is empty
- [ ] Make sure each doctor sees only his own appointments
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #8: Register a Patient at Reception

**Title:** Register a Patient at Reception  
**Milestone:** Sprint 2  
**Assignee:** Malek (Developer 2)  
**Labels:** enhancement, must-have  
**Priority:** Must-Have  
**Story Points:** 5  

**User Story:**  
As a receptionist  
I want to register a new walk-in patient or find an existing one by name, phone number or national ID  
So that every patient has one record and no one is registered twice

**Acceptance Criteria:**
1. Given a new patient arrives at reception  
   When I enter their details and save  
   Then a new patient record is created with a unique file number
2. Given a patient was registered before  
   When I search by phone number or national ID  
   Then I see their existing record
3. Given I am registering a patient  
   When the national ID already exists in the system  
   Then I see "A patient with this ID is already registered"  
   And I see a link to the existing record

**Tasks:**
- [ ] Build the reception page for registering walk-in patients
- [ ] Generate a unique file number for each new patient
- [ ] Add search by name, phone number or national ID
- [ ] Check that the national ID is not already registered and link to the existing record
- [ ] Make the page available to Receptionist only
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

---

## Should-Have Stories (Priority 2) – Sprints 3–4

### User Story #9: Cancel an Appointment

**Title:** Cancel an Appointment  
**Milestone:** Sprint 3  
**Assignee:** Iyad (Developer 1)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 3  

**User Story:**  
As a patient  
I want to cancel an upcoming appointment  
So that the time slot becomes free for another patient

**Acceptance Criteria:**
1. Given I have an upcoming appointment  
   When I click "Cancel" and confirm  
   Then the appointment is cancelled  
   And the time slot becomes available again
2. Given my appointment starts in less than 2 hours  
   When I try to cancel it  
   Then I see "Appointments cannot be cancelled less than 2 hours before"
3. Given I clicked "Cancel" on an appointment  
   When I choose "No" in the confirmation message  
   Then the appointment stays booked

**Tasks:**
- [ ] Add a "Cancel" button with a confirmation message on "My Appointments"
- [ ] Set the appointment status to "Cancelled" and free the time slot
- [ ] Block cancelling less than 2 hours before the appointment
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #10: Reschedule an Appointment

**Title:** Reschedule an Appointment  
**Milestone:** Sprint 3  
**Assignee:** Iyad (Developer 1)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 5  

**User Story:**  
As a patient  
I want to move my appointment to another free time with the same doctor  
So that I can still see the doctor when my plans change

**Acceptance Criteria:**
1. Given I have an upcoming appointment  
   When I choose a new free time with the same doctor  
   Then my appointment moves to the new time  
   And the old time becomes free
2. Given my appointment starts in less than 2 hours  
   When I try to reschedule it  
   Then I see "Appointments cannot be changed less than 2 hours before"
3. Given I am choosing a new time  
   When I leave the page without confirming  
   Then my original appointment stays unchanged

**Tasks:**
- [ ] Add a "Reschedule" button on "My Appointments"
- [ ] Show the free slots of the same doctor
- [ ] Move the appointment and free the old slot in one transaction
- [ ] Block changes less than 2 hours before the appointment
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #11: Add Visit Notes

**Title:** Add Visit Notes  
**Milestone:** Sprint 3  
**Assignee:** Malek (Developer 2)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 5  

**User Story:**  
As a doctor  
I want to add a diagnosis and notes after examining a patient  
So that the visit is saved in the patient's case history

**Acceptance Criteria:**
1. Given I am viewing one of today's appointments  
   When I write a diagnosis and notes and save  
   Then they are saved to that visit  
   And the appointment is marked "Completed"
2. Given I am a receptionist  
   When I open a patient's record  
   Then I cannot see or edit the doctor's notes
3. Given I am adding visit notes  
   When I leave the diagnosis empty and save  
   Then I see "Diagnosis is required"  
   And nothing is saved

**Tasks:**
- [ ] Create the VisitNote entity (diagnosis, notes, date, doctor, patient)
- [ ] Build the visit notes form on the doctor's appointment page
- [ ] Make the diagnosis a required field
- [ ] Mark the appointment "Completed" after saving
- [ ] Hide the notes from receptionists (Doctor role only)
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #12: View Patient Case History

**Title:** View Patient Case History  
**Milestone:** Sprint 4  
**Assignee:** Malek (Developer 2)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 3  
**Depends on:** Story 11 (Add Visit Notes)  

**User Story:**  
As a doctor  
I want to see a patient's previous visits, diagnoses and notes  
So that I can make better treatment decisions

**Acceptance Criteria:**
1. Given a patient has previous visits  
   When I open their record  
   Then I see all past visits sorted from newest to oldest
2. Given I am viewing a patient's case history  
   When I open one of the visits  
   Then I see its date, doctor, diagnosis and notes
3. Given a patient has no previous visits  
   When I open their record  
   Then I see "No previous visits"

**Tasks:**
- [ ] Add a query for a patient's previous visits, newest first
- [ ] Build the case history page for doctors
- [ ] Show each visit's date, doctor, diagnosis and notes
- [ ] Show "No previous visits" when the list is empty
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #13: Update Appointment Status

**Title:** Update Appointment Status  
**Milestone:** Sprint 4  
**Assignee:** Ehab Maher Ali Mohra (GitHub: Ehab-Mohra)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 3  
**Depends on:** Story 5 (Book an Appointment), Story 7 (Doctor's Daily Schedule)  

**User Story:**  
As a receptionist  
I want to mark appointments as "Arrived", "Completed" or "No-show"  
So that the daily schedule shows what really happened

**Acceptance Criteria:**
1. Given a patient arrives for their appointment  
   When I mark the appointment as "Arrived"  
   Then the doctor sees the patient as waiting
2. Given the doctor has finished the examination  
   When I mark the appointment as "Completed"  
   Then it shows as "Completed" in the daily schedule
3. Given the appointment time has passed and the patient did not come  
   When I mark it as "No-show"  
   Then it shows as "No-show" in the patient's past appointments

**Tasks:**
- [ ] Add a status field to Appointment (Booked, Arrived, Completed, No-show)
- [ ] Add status buttons on the reception page
- [ ] Show the status on the doctor's daily schedule
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #14: Update My Profile

**Title:** Update My Profile  
**Milestone:** Sprint 4  
**Assignee:** Muayad Sarsour (GitHub: MuayadSarsour)  
**Labels:** enhancement, should-have  
**Priority:** Should-Have  
**Story Points:** 2  

**User Story:**  
As a patient  
I want to update my phone number and personal details  
So that the hospital can always contact me

**Acceptance Criteria:**
1. Given I am on my profile page  
   When I change my phone number and save  
   Then the new number is saved and shown on my profile
2. Given I am editing my profile  
   When I enter a phone number in the wrong format  
   Then I see "Please enter a valid phone number"  
   And nothing is saved
3. Given I am editing my profile  
   When I change my email to one that another account uses  
   Then I see "This email is already used"

**Tasks:**
- [ ] Build the "My Profile" page with an edit form
- [ ] Validate the phone number format
- [ ] Check that the new email is not used by another account
- [ ] Save the changes and show a success message
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

---

## Nice-to-Have Stories (Priority 3) – Sprints 5–6

### User Story #15: Appointment Reminders

**Title:** Appointment Reminders  
**Milestone:** Sprint 5  
**Assignee:** Muayad Sarsour (GitHub: MuayadSarsour)  
**Labels:** enhancement, nice-to-have  
**Priority:** Nice-to-Have  
**Story Points:** 5  

**User Story:**  
As a patient  
I want to see a reminder in the app one day before my appointment  
So that I don't forget my visit

**Acceptance Criteria:**
1. Given I have an appointment tomorrow  
   When I log in  
   Then I see a reminder with the doctor's name, the date and the time
2. Given my appointment for tomorrow was cancelled  
   When I log in  
   Then no reminder is shown for it
3. Given I see a reminder  
   When I click "Dismiss"  
   Then the reminder disappears

**Tasks:**
- [ ] Find the logged-in patient's appointments for tomorrow
- [ ] Show a reminder banner on the patient's home page
- [ ] Do not show reminders for cancelled appointments
- [ ] Add a "Dismiss" button that hides the reminder
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #16: Search Doctors

**Title:** Search Doctors  
**Milestone:** Sprint 5  
**Assignee:** Muayad Sarsour (GitHub: MuayadSarsour)  
**Labels:** enhancement, nice-to-have  
**Priority:** Nice-to-Have  
**Story Points:** 3  

**User Story:**  
As a patient  
I want to search for doctors by name or specialty  
So that I can quickly find the right doctor

**Acceptance Criteria:**
1. Given I am on the doctors page  
   When I type a doctor's name or a specialty in the search box  
   Then I see only the matching doctors
2. Given no doctor matches my search  
   When I search  
   Then I see "No doctors found"
3. Given a doctor's profile is deactivated  
   When I search for this doctor  
   Then the doctor does not appear in the results

**Tasks:**
- [ ] Add a search box on the doctors page
- [ ] Write a repository query that searches active doctors by name or specialty
- [ ] Show "No doctors found" when nothing matches
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #17: Summary Dashboard

**Title:** Summary Dashboard  
**Milestone:** Sprint 6  
**Assignee:** Ehab Maher Ali Mohra (GitHub: Ehab-Mohra)  
**Labels:** enhancement, nice-to-have  
**Priority:** Nice-to-Have  
**Story Points:** 5  

**User Story:**  
As an admin  
I want to see the daily numbers of appointments, patients and doctors  
So that I can follow the hospital's workload

**Acceptance Criteria:**
1. Given I am logged in as an admin  
   When I open the dashboard  
   Then I see today's number of appointments, new patients and active doctors
2. Given I am on the dashboard  
   When I look at today's appointments  
   Then I see how many are Booked, Completed, Cancelled and No-show
3. Given I am logged in as a patient, doctor or receptionist  
   When I try to open the dashboard  
   Then I see "Access denied"

**Tasks:**
- [ ] Write queries for today's numbers (appointments, new patients, active doctors)
- [ ] Count today's appointments by status
- [ ] Build the dashboard page with cards and a chart (Chart.js)
- [ ] Make the page available to Admin only
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

### User Story #18: Export Reports

**Title:** Export Reports  
**Milestone:** Sprint 6  
**Assignee:** Muayad Sarsour (GitHub: MuayadSarsour)  
**Labels:** enhancement, nice-to-have  
**Priority:** Nice-to-Have  
**Story Points:** 8  

**User Story:**  
As an admin  
I want to export appointment lists as PDF or Excel files  
So that I can share reports with the hospital management

**Acceptance Criteria:**
1. Given I am on the reports page  
   When I choose a date range and click "Export PDF"  
   Then a PDF file with the appointments in that range is downloaded
2. Given I am on the reports page  
   When I click "Export Excel"  
   Then an Excel file with the same data is downloaded
3. Given there are no appointments in the chosen range  
   When I click export  
   Then I see "No appointments in this period"  
   And no file is downloaded

**Tasks:**
- [ ] Build the reports page with a date range filter
- [ ] Export the appointments to PDF (OpenPDF library)
- [ ] Export the appointments to Excel (Apache POI library)
- [ ] Show "No appointments in this period" when the list is empty
- [ ] Test all acceptance criteria

**Definition of Done:**
- [ ] All acceptance criteria met
- [ ] Code reviewed and approved
- [ ] Tests written and passing
- [ ] Merged to main branch
- [ ] Product Owner verified

---

## Icebox (Future Ideas)

- SMS or WhatsApp reminders
- Online payment for appointments
- Mobile app version
- Patients upload lab results and reports
- Arabic language interface
