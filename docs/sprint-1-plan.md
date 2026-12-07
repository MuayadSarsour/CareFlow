# Sprint 1 Plan

**Project:** CareFlow – Hospital Management and Appointment Booking System  
**Team:** Vertex Team  
**Repository:** https://github.com/MuayadSarsour/CareFlow

## Sprint Information

**Sprint Number:** 1  
**Duration:** 2 weeks  
**Start Date:** Saturday, 28 November 2026  
**End Date:** Saturday, 12 December 2026  
**Team Capacity:** 20 hours (13-15 story points)

| Team member | Role |
|---|---|
| Muayad Sarsour | Product Owner / Backend & Database Developer |
| Ehab Mohra | Scrum Master |
| Iyad | Frontend Developer / Integration |
| Malek | Backend / Database Developer |

**Capacity calculation:** 4 members × 2 weeks × 3 hours per week × 0.8 focus factor = 19.2 ≈ **20 hours**.  
With 1 story point ≈ 1.5 hours of work, the team can deliver **13-15 story points** in this sprint.

---

## Sprint Goal

**"Patients can create an account and log in, and the admin can add, edit and deactivate doctor profiles, on a project foundation that is tested automatically on every change."**

---

## Selected User Stories

| Story | Points | Lead | Priority | GitHub issue |
|---|---|---|---|---|
| T1: Project Setup & CI/CD | 2 | Whole Team (Muayad) | Must-Have | – |
| #1: Patient Registration | 5 | Malek | Must-Have | [#9](https://github.com/MuayadSarsour/CareFlow/issues/9) |
| #2: User Login | 3 | Malek | Must-Have | [#10](https://github.com/MuayadSarsour/CareFlow/issues/10) |
| #3: Manage Doctor Profiles | 5 | Ehab | Must-Have | [#1](https://github.com/MuayadSarsour/CareFlow/issues/1) |

**Total Selected:** 15 points (within the 13-15 capacity). Story T1 was finished in week 1, so 13 points remain for week 2.

All other stories stay in the Product Backlog. Stories #4-#8 (doctor availability, booking, my appointments, daily schedule, reception registration) are planned for Sprint 2.

### Story T1: Project Setup & CI/CD

**Points:** 2  
**Assigned to:** Whole Team (Muayad lead)  
**Priority:** Must-Have  
**Status:** Done in week 1

**Description:**  
Set up the Spring Boot project, the main data model and the automatic CI pipeline, so every member works on the same tested base.

**Tasks:**
- [x] Create the Spring Boot 4 project (Java 21, Maven) and push it to GitHub - Muayad (done 30 Nov)
- [x] Create the Doctor, Patient and Appointment entities, repositories and services - Muayad (done 3 Dec)
- [x] Set up labels, sprint milestones, issues and the product backlog on GitHub - Ehab (done 28-30 Nov)
- [x] Create the GitHub Projects board - Muayad
- [x] CI pipeline with GitHub Actions: Checkstyle, tests + JaCoCo coverage, build JAR - Ehab (done 4 Dec)
- [x] Unit tests for the entities and services (33 tests, 100% line coverage) - Ehab (done 4 Dec)
- [ ] Configure the MySQL connection (password from an environment variable, not in the code) - Muayad
- [ ] Every member runs the project locally - Whole Team

**Acceptance Criteria:**
- [x] The project builds and the CI pipeline is green on `main`
- [x] README has the CI/CD and setup instructions
- [ ] All team members can run the project locally
- [ ] Database connection to MySQL works

---

### Story #1: Patient Registration

**Points:** 5  
**Assigned to:** Malek (lead), Muayad, Iyad  
**Priority:** Must-Have

**Description:**  
As a new patient, I want to create an account with my name, phone number, email and password, so that I can book and track my appointments online.

**Tasks:**
- [ ] Create the User entity with a role (PATIENT, DOCTOR, RECEPTIONIST, ADMIN) and the UserRepository - Muayad
- [ ] Registration service: unique email check and BCrypt password hashing - Malek
- [ ] Registration controller (GET and POST /register) - Malek
- [ ] Registration page with validation messages (Thymeleaf + Bootstrap) - Iyad
- [ ] Unit tests for the registration service - Malek

**Acceptance Criteria:**
1. Given I am on the registration page, When I enter valid details and press "Create Account", Then my account is created, And I see a success message
2. Given I am on the registration page, When I enter an email that is already registered, Then I see "An account with this email already exists", And I see a link to the login page
3. Given I am on the registration page, When I enter a password shorter than 8 characters, Then I see "Password must be at least 8 characters", And the account is not created
4. Given I leave a required field empty, When I submit the form, Then the empty field is highlighted, And the form is not submitted

---

### Story #2: User Login

**Points:** 3  
**Assigned to:** Malek (lead), Iyad  
**Priority:** Must-Have

**Description:**  
As a registered user (patient, doctor or staff), I want to log in with my email and password, so that I can reach the pages and data that belong to my role.

**Tasks:**
- [ ] Configure Spring Security: form login, logout and BCrypt - Malek
- [ ] Send each role to its home page and show an "Access denied" page - Malek
- [ ] Login page with the error message (Thymeleaf + Bootstrap) - Iyad
- [ ] Tests for login success, wrong password and blocked pages - Malek

**Acceptance Criteria:**
1. Given I have an account, When I enter the correct email and password, Then I am logged in, And I am taken to the home page for my role
2. Given I am on the login page, When I enter a wrong email or password, Then I see "Incorrect email or password", And I stay on the login page
3. Given I am logged in as a patient, When I try to open a doctor or admin page, Then I see "Access denied"
4. Given I am logged in, When I click "Logout", Then I am logged out, And I return to the login page

---

### Story #3: Manage Doctor Profiles

**Points:** 5  
**Assigned to:** Ehab (lead), Muayad, Iyad  
**Priority:** Must-Have

**Description:**  
As an admin, I want to add, edit and deactivate doctor profiles with their department and specialty, so that patients always see correct and up-to-date doctor information.

**Tasks:**
- [x] Doctor entity, repository and service (add, update, deactivate, search) - Muayad (done 3 Dec)
- [ ] Add a department field to the Doctor entity - Muayad
- [ ] DoctorController: list, add, edit and deactivate - Ehab
- [ ] Doctors list page and add/edit form with validation messages - Iyad
- [ ] Allow the doctor management pages for the ADMIN role only - Ehab
- [ ] Controller tests for the doctor pages - Ehab

**Acceptance Criteria:**
1. Given I am on the doctors page, When I add a doctor with name, department and specialty, Then the doctor appears in the doctors list
2. Given a doctor exists, When I edit their specialty and save, Then the new specialty is shown on all pages
3. Given a doctor has left the hospital, When I deactivate their profile, Then patients can no longer book with this doctor, And their old appointment records are kept
4. Given I am adding a doctor, When the name or department is missing, Then I see an error message, And the doctor is not saved

---

## Task Assignments

**Muayad (Product Owner / Backend & Database):**
- MySQL connection configuration (T1) - 0.5 hour
- User entity with roles and UserRepository (#1) - 1.5 hours
- Department field for the Doctor entity (#3) - 0.5 hour
- Accept finished stories against their acceptance criteria - 1 hour

**Estimated:** 3.5 hours (plus the project setup already done in week 1)

**Malek (Backend / Database):**
- Registration service and controller (#1) - 2.5 hours
- Spring Security login, logout and role pages (#2) - 2 hours
- Tests for registration and login (#1, #2) - 1.5 hours

**Estimated:** 6 hours

**Iyad (Frontend / Integration):**
- Base page layout with Bootstrap navigation bar - 1 hour
- Registration page (#1) - 1.5 hours
- Login page (#2) - 1 hour
- Doctors list page and add/edit form (#3) - 2 hours

**Estimated:** 5.5 hours

**Ehab (Scrum Master):**
- DoctorController and ADMIN-only access (#3) - 2 hours
- Controller tests for the doctor pages (#3) - 1 hour
- Run the standups, keep the board updated, review pull requests and keep the CI pipeline green - 1.5 hours

**Estimated:** 4.5 hours (plus the CI pipeline already done in week 1)

**Total:** 19.5 hours (within the 20-hour capacity)

---

## Definition of Done

A story is considered done when:
- [ ] All tasks completed
- [ ] Code follows team standards (Checkstyle passes in the CI pipeline)
- [ ] All acceptance criteria met
- [ ] Unit tests written and passing (minimum 70% coverage, checked by JaCoCo)
- [ ] Integration tests pass
- [ ] CI pipeline is green on the pull request
- [ ] Code reviewed by at least one team member
- [ ] Pull request approved
- [ ] Merged to main branch
- [ ] Manually tested by Product Owner
- [ ] No critical bugs
- [ ] Documentation updated (if needed)

---

## Sprint Schedule

### Week 1 (28 November - 4 December)

**Saturday 28 Nov:**
- Sprint planning meeting (1 hour)
- Labels, sprint milestones, issues and product backlog on GitHub ✅

**Sunday 29 Nov:**
- Daily standup (15 min)
- Set up development environments (JDK 21, MySQL, VS Code)

**Monday 30 Nov:**
- Spring Boot project structure pushed (Story T1) ✅
- GitHub Projects board created ✅

**Tuesday 1 Dec:**
- Daily standup (15 min)
- Team formation document added ✅

**Thursday 3 Dec:**
- Daily standup (15 min)
- Entities, repositories and services pushed (Story T1) ✅

**Friday 4 Dec:**
- CI pipeline merged into main (Story T1 complete) ✅

### Week 2 (5 December - 12 December)

**Saturday 5 Dec:**
- MySQL configuration, User entity with roles, base page layout

**Sunday 6 Dec:**
- Daily standup (15 min)
- Start Story #1 (registration) and Story #3 (doctor profiles)

**Tuesday 8 Dec:**
- Daily standup (15 min)
- Complete Story #1
- Start Story #2 (login and security)
- Doctor pages for Story #3

**Thursday 10 Dec:**
- Daily standup (15 min)
- Complete Story #2 and Story #3
- Tests, pull request reviews and bug fixing

**Friday 11 Dec:**
- Final testing on main (CI pipeline green)
- Product Owner acceptance
- Sprint review preparation

**Saturday 12 Dec:**
- Sprint review meeting (1 hour)
- Sprint retrospective (45 min)

---

## Daily Standup Schedule

**Time:** 8:00 PM  
**Days:** Sunday, Tuesday, Thursday  
**Duration:** 15 minutes maximum  
**Location:** Video call in the team's WhatsApp group

**Format:**  
Each member answers:
1. What did I complete since last standup?
2. What will I work on next?
3. Any blockers or help needed?

---

## Sprint Review Plan

**Date/Time:** Saturday, 12 December 2026 (last day of the sprint)  
**Attendees:** Team + Instructor

**Agenda:**
1. Review sprint goal - Scrum Master (5 min)
2. Demo completed features - Developers (30 min)
   - Story T1: Project setup and the CI pipeline (green run on GitHub Actions)
   - Story #1: Patient registration
   - Story #2: Login and role-based access
   - Story #3: Managing doctor profiles
3. Review incomplete work - Team (5 min)
4. Get feedback - Instructor (15 min)
5. Discuss next sprint priorities - Product Owner (5 min)

---

## Sprint Retrospective Plan

**Date/Time:** Saturday, 12 December 2026, after the sprint review  
**Attendees:** Team only

**Format:**
1. What went well?
2. What didn't go well?
3. What will we improve?
4. Action items for Sprint 2

---

## Risks and Mitigation

**Risk 1: Team member unavailable (exams, illness, power or internet cuts)**
- Mitigation: Push work to GitHub every day, keep tasks small, pair programming and knowledge sharing

**Risk 2: Technical complexity higher than estimated (Spring Security is new to the team)**
- Mitigation: Start login and security early in week 2, ask for help early, reduce scope if needed

**Risk 3: Integration issues between pages and backend code**
- Mitigation: Integrate early and often through small pull requests; the CI pipeline checks every pull request

**Risk 4: Time constraints (other courses, exams)**
- Mitigation: Communicate early in the standups, adjust workload, move unfinished work to Sprint 2

---

## Communication Plan

**Daily:**
- Check the WhatsApp group
- Update progress on GitHub
- Move cards on the project board

**Sunday/Tuesday/Thursday:**
- 15-minute standup

**As Needed:**
- Technical discussions on GitHub issues
- Pair programming sessions
- Code review on pull requests

**Every sprint:**
- Sprint ceremonies (planning, review, retrospective)

---

## Success Metrics

Sprint 1 will be successful if:
- [ ] Sprint goal achieved
- [ ] All selected stories completed (15 points)
- [ ] All acceptance criteria met
- [ ] Working software demonstrated
- [ ] No major bugs
- [ ] Good code quality (reviews and Checkstyle passed)
- [ ] Test coverage ≥ 70%
- [ ] Team learned and improved
- [ ] Ready to start Sprint 2

---

## Project Board Update

- [x] Selected stories linked to the Sprint 1 milestone (issues #1, #9 and #10)
- [x] Selected stories moved from "Backlog" to "To Do" on the CareFlow Project Board
- [x] Each selected story assigned to its lead on GitHub
- [x] Tasks kept as a checklist inside each story issue (separate sub-task issues are optional)

---

## Notes

- Story points come from the product backlog (`docs/product-backlog.md`) and can be updated by the team at the next planning meeting.
- Story T1 was finished early: the project structure (30 Nov), the core entities and services (3 Dec) and the CI pipeline (4 Dec). The pipeline now checks every pull request, so `main` must stay green.
- Unfinished work at the end of the sprint goes back to the Product Backlog and is planned again in Sprint 2.

---

## Team Sign-off

**Prepared by:** Ehab Mohra (Scrum Master)  
**Date:** 6 December 2026  
**Reviewed by Team:** Muayad Sarsour, Ehab Mohra, Iyad, Malek

**Team Commitment:**  
We commit to working together, communicating openly, supporting each other, and delivering our best work this sprint.

**Signatures:**
- Muayad Sarsour - 6/12/2026
- Ehab Mohra - 6/12/2026
- Iyad - 6/12/2026
- Malek - 6/12/2026
