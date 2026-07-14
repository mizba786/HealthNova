
#  HealthNova Hospital Management System

HealthNova Hospital Management System is a full-stack web application developed to simplify and automate hospital operations. The system provides secure role-based access for Super Admin,Admin, Doctors, Receptionists, Lab Technicians, Pharmacists, and Billing Staff. It streamlines appointment scheduling, laboratory services, pharmacy management, billing, and report generation through a modern and user-friendly interface.

---

# Project Description

The HealthNova Hospital Management System is designed to digitize hospital workflows and improve operational efficiency. It enables healthcare staff to manage patients, appointments, laboratory reports, prescriptions, medicines, billing, and user accounts from a centralized platform.

The application uses Spring Boot for the backend, React (Vite) for the frontend, MySQL for database management, and JWT Authentication with Spring Security for secure role-based access.

---

# Features

- Secure JWT Authentication
- One-Time Super Admin Registration
- Role-Based Access Control (RBAC)
- Doctor Management
- Appointment Scheduling
- Receptionist Dashboard
- Doctor Dashboard
- Lab Technician Dashboard
- Laboratory Report Management
- Pharmacy Management
- Billing Management
- Patient Billing History
- Prescription Management
- Dashboard Analytics
- OTP-Based Password Recovery
- Responsive User Interface
- Secure Logout

---

# Tech Stack

## Frontend
- React.js
- Vite
- JavaScript
- HTML5
- CSS3
- Axios
- React Router DOM

## Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- Maven

## Database
- MySQL

## Tools
- IntelliJ IDEA
- VS Code
- Postman
- Git
- GitHub

---

# Installation

## Backend

1. Clone the repository

```bash
git clone https://github.com/mizba786/HealthNova.git
```

2. Open the project in IntelliJ IDEA.

3. Configure the MySQL database.

4. Update the `application.properties` file.

5. Run the Spring Boot application.

6. Access the backend at:

http://localhost:8080

---




## Frontend

1. Open the frontend folder.

```bash
cd frontend
```

2. Install dependencies.

```bash
npm install
```

3. Start the development server.

```bash
npm run dev
```

4. Open your browser.

```
http://localhost:5173
```

---

# Modules

## Authentication Module
- One-Time Super Admin Registration
- Login
- Forgot Password
- OTP Verification
- JWT Authentication
- Secure Logout

## Super Admin Module
- Manage Users
- Create Staff Accounts
- Manage Hospital Resources
- Dashboard Overview

## Doctor Module
- Doctor Dashboard
- Appointment Management
- Patient Details
- Prescription Management
- Lab Request Generation

## Receptionist Module
- Register Patients
- Book Appointments
- Manage Appointments
- Patient Search

## Lab Technician Module
- Dashboard
- Accept Lab Requests
- Manage Active Requests
- Upload Laboratory Reports
- View Uploaded Reports

## Pharmacy Module
- Dashboard
- Pending Prescriptions
- Dispense Medicines
- View Dispensed Prescriptions
- Medicine Management

## Billing Module
- Dashboard
- Generate Patient Bills
- View All Bills
- Bill Details
- Patient Billing History

---

#  Security

- JWT Authentication
- Spring Security
- BCrypt Password Encryption
- Role-Based Authorization
- Protected APIs
- Secure Logout
- OTP-Based Password Recovery

---




---indetail explination about the modules

## One-Time Super Admin Registration

The system provides a secure one-time setup page to create the first Super Admin. This feature is available only during the initial application setup.

### Features
- Create the first Super Admin account
- One-time registration only
- Register using Name, Email, Phone Number, and Password
- Password encryption using BCrypt
- Prevent duplicate Super Admin creation
- Automatic role assignment as **SUPER_ADMIN**
- Redirect to the Login page after successful registration

### Registration Workflow
1. Open the **Create First Super Admin** page.
2. Enter the required details:
   - Name
   - Email
   - Phone Number
   - Password
3. Click **Create Super Admin**.
4. The system securely creates the first Super Admin account.
5. Once created, the registration page is permanently disabled.
6. The Super Admin can then log in and manage the entire Hospital Management System.

### Security Features
- One-Time Initialization
- BCrypt Password Encryption
- Duplicate Super Admin Prevention
- Secure Role Assignment
- Spring Security Integration
- JWT Authentication Support






## Authentication Module

The Authentication Module provides secure user access to the HealthNova Hospital Management System using JWT Authentication and Role-Based Authorization.

### Login
- Secure login using Email and Password
- JWT Token-based authentication
- Role-based dashboard redirection
- Password visibility toggle
- Secure logout functionality

### Forgot Password
- Recover account using registered email
- Send One-Time Password (OTP) to the user's email
- Email validation before sending OTP
- Navigate back to the login page

### OTP Verification
- Verify OTP received through email
- Validate OTP before allowing password reset
- Prevent unauthorized password recovery
- Redirect to the password reset process after successful verification

### Password Reset Workflow
1. User clicks **Forgot Password**.
2. User enters the registered email address.
3. System sends a One-Time Password (OTP) to the registered email.
4. User enters the received OTP for verification.
5. After successful verification, the user is allowed to reset the password.
6. User logs in with the new password.

### Security Features
- JWT Authentication
- Spring Security
- BCrypt Password Encryption
- Role-Based Access Control (RBAC)
- Protected Routes
- Secure Logout
- OTP-Based Password Recovery
- Token Validation for Protected APIs




## Admin Module

The Administrator module is the central management panel of HealthNova Hospital Management System. It allows administrator to manage hospital staff, schedules, departments, medicines, laboratory resources, and monitor hospital statistics through a modern dashboard.

### Admin Dashboard
- View hospital statistics in real time
- Total Doctors
- Total Receptionists
- Total Lab Technicians
- Total Pharmacists
- Total Billing Staff
- Total Patients
- Today's Appointments
- Today's Revenue
- Pending Lab Requests
- Low Stock Medicines

### Doctor Management
- Register new doctors
- Store doctor profile information
- Assign department
- Manage consultation fee
- Set availability status
- Search doctors
- View,Edit and Activate/Deactivate doctor records

### Doctor Schedule Management
- search a doctor by Doctor ID or Name
- Assign weekly working days
- Configure consultation start and end time
- Set consultation duration
- View all doctor schedules

### Receptionist Management
- Register receptionists
- Manage receptionist accounts
- Search receptionists
- View, Edit and Activate/Deactivate receptionist records

### Lab Technician Management
- Register lab technicians
- Assign department
- Assign laboratory test
- Configure work shift
- Manage technician records
- Search lab technicians
- View, Edit and Activate/Deactivate technician accounts

### Pharmacist Management
- Register pharmacists
- Store pharmacist license information
- Assign work shift
- Manage pharmacist records
- Search pharmacists
- View, Edit and Activate/Deactivate pharmacist accounts

### Billing Staff Management
- Register billing staff members
- Store billing staff profile information
- Assign work shifts
- Manage billing staff records
- Search billing staff
- View, Edit and Activate/Deactivate billing staff accounts

### Medicine Management
- Create and manage medicine inventory
- Store medicine details including category, manufacturer, price and stock quantity
- Track medicine availability
- Search medicines
- Update medicine information
- View medicine stock status (Available / Out of Stock)

### Laboratory Test Management
- Create laboratory test catalog
- Manage laboratory test categories
- Configure laboratory test pricing
- Search laboratory tests
- View, Edit and Activate/Deactivate laboratory tests

### Department Management
- Create hospital departments
- Manage department information
- Search departments
- View, Edit and Activate/Deactivate departments

### User Profile
- Display authenticated user information
- View logged-in administrator profile
- Display user ID, role, name and email
- Profile information retrieved securely using JWT authentication

### Security Settings
- Secure password change functionality
- Verify current password before updating
- Update account password
- JWT-based authenticated security settings




## Doctor Module

The Doctor Module provides doctors with a secure dashboard to manage appointments, patients, medical records, prescriptions, laboratory requests, schedules, and account settings.

### Doctor Dashboard
- Displays today's appointments
- Displays upcoming appointments
- Displays completed appointments
- Displays cancelled appointments
- Displays total patients treated
- Quick overview of daily clinical activities

### Appointment Management
- View assigned appointments
- View appointment ID, patient details, date and time
- View appointment reason
- Track appointment status

### Patient Management
- View assigned patients
- Access complete patient profiles
- View demographic information
- View contact details
- View blood group and emergency contact

### Patient Profile
- View complete patient information
- View appointment history
- View medical notes history
- View prescriptions
- View prescribed medicines
- View laboratory requests
- View laboratory reports
- View billing history

### Medical Notes
- Create medical notes for patients
- Record chief complaint
- Record patient vitals
- Record clinical examination
- Record diagnosis/assessment
- Record treatment plan
- View previously created medical notes

### Prescription Management
- Create prescriptions
- Generate prescription using appointment ID
- Add medicines to prescriptions
- Select medicines from available inventory
- Specify medicine quantity
- Track prescription status
- View prescription history

### Laboratory Requests
- Create laboratory requests
- Select laboratory test
- Set request priority
- Track laboratory request status
- View completed laboratory requests

### Doctor Schedule
- View consultation schedule
- View working days
- View consultation duration
- View consultation start and end time
- View schedule details

### Doctor Profile
- View personal information
- View email address
- View role
- View account ID
- Display authenticated user information

### Account Settings
- Change password securely
- Verify old password
- Update account password
- JWT protected settings page

### Authentication & Security
- Secure Doctor Login
- JWT Authentication
- Spring Security Role-Based Authorization
- Protected Routes
- Session Management
- Secure Logout


## Receptionist Module

The Receptionist Module manages patient registration, appointment booking, and front-desk operations.

### Receptionist Dashboard
- View total patients
- View male and female patient count
- View today's appointments
- View upcoming appointments
- View completed appointments
- View cancelled appointments
- View new patients today
- View pending bills

### Patient Management
- Register new patients
- Update patient information
- Delete patient records
- Search patients
- View patient details
- Store demographic information
- Store blood group and emergency contact details

### Appointment Management
- Book appointments for patients
- Select patient using Patient ID
- Select department
- Display available doctors based on the selected department
- Search doctors from the available doctor list
- Select doctor
- Choose appointment date
- Select available time slot
- Enter consultation reason
- Confirm appointment booking

### Smart Doctor Filtering
- Doctors are filtered automatically based on the selected department.
- Only doctors belonging to the selected department are displayed.
- A search feature allows the receptionist to quickly find a specific doctor from the filtered list.
- This simplifies appointment booking and prevents selecting doctors from unrelated departments.

### Appointment History
- View all appointments
- Search appointments
- Filter appointment records
- View appointment status
- Edit booked appointments
- Cancel appointments
- Track completed appointments

### Receptionist Profile
- View account information
- View name
- View email
- View role
- View user ID

### Settings
- Change password securely
- Verify old password
- Update account password
- JWT protected settings page

### Authentication & Security
- Secure Receptionist Login
- JWT Authentication
- Spring Security Role-Based Authorization
- Protected Routes
- Secure Logout

## Lab Technician Module

The Lab Technician Module manages laboratory requests, performs medical tests, uploads laboratory reports, and tracks completed reports.

### Lab Technician Dashboard
- View pending lab requests
- View active laboratory tests
- View completed reports
- View today's uploaded reports
- View total reports uploaded

### Pending Lab Requests
- View all pending laboratory requests
- Display Request ID
- Display Patient Name
- Display Doctor Name
- Display Test Name
- Display Priority
- Display Current Status
- Accept laboratory requests
- Refresh request list

### Request Acceptance Workflow
- Lab technician accepts a pending laboratory request.
- The request status automatically changes from **PENDING** to **IN_PROGRESS**.
- Accepted requests are moved from **Pending Requests** to **My Active Requests**.

### Active Lab Requests
- View accepted laboratory requests
- Track tests currently in progress
- Upload laboratory reports
- Refresh active requests

### Laboratory Report Upload
- Upload laboratory findings
- Enter detailed test results
- Add technician remarks
- Submit laboratory report
- Automatically update request status to **COMPLETED**

### Uploaded Reports
- View all reports uploaded by the logged-in technician
- Display Report ID
- Display Patient Name
- Display Doctor Name
- Display Test Name
- Display Uploaded By
- Display Upload Date & Time
- Refresh uploaded reports

### Workflow
Doctor creates Lab Request
        ↓
Request appears in Pending Requests
        ↓
Lab Technician accepts request
        ↓
Status changes to IN_PROGRESS
        ↓
Request moves to My Active Requests
        ↓
Lab Technician performs laboratory test
        ↓
Laboratory report is uploaded
        ↓
Status changes to COMPLETED
        ↓
Report appears in Uploaded Reports

### Profile
- View technician profile
- View name
- View email
- View role
- View account information

### Settings
- Change password
- Verify old password
- Update password securely

### Authentication & Security
- Secure Lab Technician Login
- JWT Authentication
- Spring Security Role-Based Authorization
- Protected Routes
- Secure Logout




## Pharmacist Module

The Pharmacist Module manages prescriptions, dispenses medicines, tracks inventory status, and maintains dispensing history.

### Pharmacy Dashboard
- View total medicines
- View available medicines
- View out-of-stock medicines
- View low-stock medicines
- View pending prescriptions
- View dispensed prescriptions

### Pending Prescriptions
- View all prescriptions waiting to be dispensed
- Display Prescription ID
- Display Patient Name
- Display Doctor Name
- Display Prescription Status
- View prescription medicines
- Refresh prescription list

### Prescription Details
- View complete prescription information
- Display prescribed medicines
- Display medicine quantity
- Display medicine price
- Calculate total amount automatically
- Display grand total
- Dispense prescription after verification

### Dispensing Workflow
- Doctor creates a prescription.
- Prescription appears in **Pending Prescriptions**.
- Pharmacist reviews the prescribed medicines.
- Medicine availability is verified.
- Prescription is dispensed.
- Status changes from **PENDING** to **DISPENSED**.
- Dispensed prescription is recorded in dispensing history.

### My Dispensed Prescriptions
- View prescriptions dispensed by the logged-in pharmacist
- Display Prescription ID
- Display Patient Name
- Display Doctor Name
- Display Dispensed Date & Time
- Display Dispensed Status
- Refresh dispensing history

### Profile
- View pharmacist profile
- View name
- View email
- View role
- View account details

### Settings
- Change password
- Verify old password
- Update password securely

### Authentication & Security
- Secure Pharmacist Login
- JWT Authentication
- Spring Security Role-Based Authorization
- Protected Routes
- Secure Logout

### Workflow
Doctor Creates Prescription
        ↓
Prescription appears in Pending Prescriptions
        ↓
Pharmacist reviews medicines
        ↓
Medicine availability is verified
        ↓
Prescription is dispensed
        ↓
Status changes to DISPENSED
        ↓
Dispensed prescription appears in My Dispensed Prescriptions



## Billing Module

The Billing Module manages patient billing, payment processing, and billing history.

### Billing Dashboard
- View total generated bills
- View today's bills
- View total revenue
- View today's revenue
- View paid bills
- View pending payments

### Generate Billing
- Generate a bill using Appointment ID
- Select payment method (Cash, Card, UPI, etc.)
- Automatically calculate consultation charges
- Include laboratory charges
- Include medicine charges
- Include additional charges if applicable
- Generate patient bill instantly
- Mark payment status after successful billing

### All Bills
- View all generated bills
- Search bills using Bill ID or Patient Name
- Filter bills by payment status
- View bill details
- Refresh bill list

### Bill Details
Displays complete billing information including:
- Bill ID
- Appointment ID
- Patient Name
- Payment Method
- Consultation Fee
- Laboratory Charges
- Medicine Charges
- Extra Charges
- Discount
- Total Amount
- Payment Status
- Generated By

### Patient History
- Search billing history using Patient ID
- Display all bills generated for the selected patient
- View complete billing details
- Track payment history
- Reset search results

### Billing Workflow
1. Patient completes consultation.
2. Billing staff enters the Appointment ID.
3. Payment method is selected.
4. System calculates the total bill automatically.
5. Bill is generated and marked with the payment status.
6. Generated bill is stored in billing history.
7. Billing history can later be searched using the Patient ID.

### Authentication & Security
- Secure Billing Staff Login
- JWT Authentication
- Spring Security Role-Based Authorization
- Protected Routes
- Secure Logout




# Developer

**S. Mizba Kousar**

B.Tech Computer Science & Engineering

Madanapalle Institute of Technology & Science (MITS)

##Repository
https://github.com/mizba786/HealthNova


---

# License

This project was developed as part of an internship and for educational purposes. It is intended for learning, demonstration, and portfolio use.
