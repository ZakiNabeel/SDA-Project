# Comprehensive Sequence Diagrams

This folder contains complete sequence diagrams for all 12 use cases of the Home Security System (SafeNest), including:
- **Main Success Scenario** (MSS)
- **Alternative Flows** (Extensions)
- **Exception Handling**

## Use Cases Covered

| UC # | Use Case Name | Actors | Complexity |
|------|--------------|--------|------------|
| UC1  | Register Account | Admin | Medium |
| UC2  | Authenticate User | User (Homeowner) | High |
| UC3  | Enrol Security Device | User (Homeowner) | High |
| UC4  | Remove Security Device | User (Homeowner) | Medium |
| UC5  | Calibrate/Test Sensors | User (Homeowner) | Medium |
| UC6  | Configure Device Settings | User (Homeowner) | Medium |
| UC7  | Arm/Disarm System | User (Homeowner) | High |
| UC8  | View Live Status Dashboard | User (Homeowner) | Low |
| UC9  | Review Event History & Export Log | User (Homeowner) | Medium |
| UC10 | Schedule Arming/Disarming | User (Homeowner) | Medium |
| UC11 | Configure Alert Rules & Channels | User (Homeowner) | High |
| UC12 | Receive & Acknowledge Alert | User (Homeowner) | High |

## Flow Types Included

### Main Success Scenario (MSS)
The happy path where everything works as expected with valid inputs and no errors.

### Alternative Flows
Common variations from the main scenario:
- Invalid inputs (format errors, missing data)
- Duplicate data (username/email already exists)
- User cancellations
- Timeouts (OTP expiry, session timeout)
- Insufficient permissions
- Hardware/device errors

### Exception Handling
System-level failures that require error handling:
- Database connection failures
- Network errors
- External service failures (SMS/Email providers)
- Hardware communication errors
- System overload/unavailability

## Common Patterns

### 1. Input Validation
```
User -> System: enterData()
System -> System: validateInput()
alt [valid]
    continue with operation
else [invalid]
    System -> User: displayErrorMessage()
    return to input step
```

### 2. Authentication Check
```
User -> System: performAction()
System -> System: checkPermissions()
alt [authorized]
    continue with operation
else [unauthorized]
    System -> User: displayAccessDenied()
    end use case
```

### 3. Confirmation Pattern
```
User -> System: requestAction()
System -> User: displayConfirmationDialog()
User -> System: confirm()
System: execute action
```

### 4. Exception Handling
```
System -> ExternalSystem: sendRequest()
ExternalSystem -> System: throw Exception
System -> System: logError()
System -> User: displayErrorMessage()
```

## UC1: Register Account

### Main Success Scenario
1. Admin opens create account interface
2. System displays registration form
3. Admin enters applicant details (name, email, loginID, username, password, role)
4. System validates format and checks uniqueness
5. Admin confirms creation
6. System creates user record
7. System assigns permissions based on role
8. System generates verification token and sends OTP
9. System displays success summary
10. Admin activates account (after verification)
11. System confirms activation

### Alternative Flows

#### 1a. Invalid Email Format
- At step 4, if email format is invalid
- System displays error message
- System returns to step 3

#### 1b. Duplicate Username/Email
- At step 4, if username or email already exists
- System displays error "Username/Email already registered"
- System returns to step 3

#### 1c. Weak Password
- At step 4, if password doesn't meet security requirements
- System displays password requirements
- System returns to step 3

#### 1d. Admin Cancels
- At any time before step 5
- Admin selects cancel
- System discards entered data
- Use case ends

### Exceptions

#### E1. Database Connection Failure
- At step 6 or 7, if database is unavailable
- System logs error
- System displays "Registration failed. Please try again later."
- Use case ends

#### E2. Email Service Unavailable
- At step 8, if OTP cannot be sent
- System logs warning
- System saves user as "Pending Verification"
- System displays success message with manual verification note

## UC2: Authenticate User

### Main Success Scenario
1. User opens sign-in page
2. System displays login fields
3. User enters credentials (loginID, password)
4. System validates credentials
5. System checks account status (active/inactive)
6. System generates and sends OTP
7. User enters OTP
8. System verifies OTP
9. System creates session
10. System redirects to dashboard

### Alternative Flows

#### 2a. Invalid Credentials
- At step 4, if credentials don't match
- System increments failed attempt counter
- System displays "Invalid credentials"
- System returns to step 3
- After 3 failed attempts: account temporarily locked

#### 2b. Inactive Account
- At step 5, if account status is inactive
- System displays "Account inactive. Contact administrator."
- Use case ends

#### 2c. OTP Expired/Invalid
- At step 8, if OTP is expired or incorrect
- System displays error
- System allows resend OTP (max 3 times)
- If exceeded: session locked for 15 minutes

#### 2d. User Cancels Login
- At any time before step 9
- User closes window or clicks cancel
- System discards session
- Use case ends

### Exceptions

#### E1. SMS Service Unavailable
- At step 6, if OTP cannot be sent
- System offers alternative verification (email OTP)
- Continue with alternative method

#### E2. Session Creation Failure
- At step 9, if session cannot be created
- System logs error
- System displays "Login failed. Please try again."
- Return to step 3

## UC3: Enrol Security Device

### Main Success Scenario
1. User selects "Add/Enrol Device"
2. System shows device types and pairing instructions
3. User chooses device type and provides identifier
4. System discovers and validates device
5. User confirms ownership (one-time PIN)
6. System initiates key exchange and registers device
7. User sets device name and zone
8. System saves settings and performs health check
9. System sends enrollment success with test option

### Alternative Flows

#### 3a. Device Not Found
- At step 4, if device cannot be discovered
- System displays troubleshooting steps
- User retries or cancels

#### 3b. Device Already Registered
- At step 4, if device is already enrolled in another system
- System displays "Device already registered. Remove from other system first."
- Use case ends

#### 3c. Ownership Verification Fails
- At step 5, if PIN is incorrect
- System allows 3 attempts
- After 3 failures: device locked for 10 minutes

#### 3d. Health Check Failed
- At step 8, if device health check fails
- System displays warning
- User can choose to enroll anyway or troubleshoot

### Exceptions

#### E1. Device Communication Error
- At any step involving device communication
- System logs error
- System displays "Cannot communicate with device"
- Offer retry or cancel

## UC7: Arm/Disarm System

### Main Success Scenario
1. User selects arm or disarm action
2. System requests confirmation and PIN
3. User enters PIN
4. User confirms action
5. System updates monitoring mode and device states
6. System displays success and logs event

### Alternative Flows

#### 7a. Incorrect PIN
- At step 3, if PIN is incorrect
- System displays error
- Allow 3 attempts
- After 3 failures: trigger security alert

#### 7b. Devices Not Ready
- At step 5, if some devices are offline or malfunctioning
- System displays warning with device list
- User can force arm (with confirmation) or cancel

#### 7c. User Cancels
- At step 2 or 4
- User cancels operation
- System discards changes
- Use case ends

#### 7d. Entry Delay (for Disarm)
- After arming, user has entry delay period
- System counts down entry delay
- User must disarm within delay period
- If not: alarm triggered

### Exceptions

#### E1. System Communication Failure
- At step 5, if cannot communicate with devices
- System logs critical error
- System notifies admin
- Manual intervention required

## UC12: Receive & Acknowledge Alert

### Main Success Scenario
1. System detects unusual activity
2. System sends notification (SMS/Email/Push)
3. User opens notification and views details
4. User presses acknowledge
5. System logs acknowledgment and stops escalation
6. User takes extra action (optional: view camera, call police)

### Alternative Flows

#### 12a. User Doesn't Acknowledge (Escalation)
- After step 2, if no acknowledgment within 5 minutes
- System escalates to secondary contacts
- If still no acknowledgment: escalate to monitoring service

#### 12b. False Alarm
- At step 4, user marks as "False Alarm"
- System updates alert status
- System prompts for feedback (to improve detection)

#### 12c. User Takes Immediate Action
- At step 3, before acknowledging
- User views live camera feed
- User arms/disarms system
- User contacts authorities
- Then acknowledges alert

#### 12d. Multiple Simultaneous Alerts
- If multiple alerts triggered
- System prioritizes by severity
- System shows count: "3 unacknowledged alerts"
- User can acknowledge all or individually

### Exceptions

#### E1. Notification Delivery Failure
- At step 2, if SMS/Email fails
- System tries alternative channels
- System logs delivery failure
- Escalates immediately if all channels fail

#### E2. Communication Loss
- If user's device loses connectivity
- Alerts queue on server
- Delivered when connection restored
- Critical alerts escalate per schedule

---

## Implementation Notes

### Color Coding
- **Green frames** (#d5e8d4): Main Success Scenario
- **Yellow frames** (#fff2cc): Alternative Flows
- **Red frames** (#f8cecc): Exceptions

### Arrow Styles
- **Solid arrow (→)**: Synchronous message/request
- **Dashed arrow (--→)**: Response/return
- **Red arrow**: Error/exception

### Activation Boxes
- Grey rectangles on lifelines show when object is active/processing

---

**Authors:** Zaki Nabeel (23I-0508), Shehryar Faisal (23I-0604), Muhammad Sameer (23I-0634)  
**Course:** Software Engineering, CS-D 2023  
**Date:** November 4, 2025

