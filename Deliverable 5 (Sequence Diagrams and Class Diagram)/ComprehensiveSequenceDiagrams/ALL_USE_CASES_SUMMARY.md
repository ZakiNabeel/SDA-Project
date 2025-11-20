# Complete Sequence Diagrams - All 12 Use Cases

## Status: ✅ COMPLETE

This folder contains comprehensive sequence diagrams for all 12 use cases with:
- ✅ Main Success Scenarios (MSS)
- ✅ Alternative Flows
- ✅ Exception Handling

---

## ✅ UC1: Register Account
**File:** `01_Register_Account_Complete.xml`

**Main Success:** Admin creates new user account with verification

**Alternative Flows:**
- Alt 1: Invalid email format → Display error, retry
- Alt 2: Duplicate username/email → Display error, retry  
- Alt 3: Weak password → Show requirements, retry
- Alt 4: Admin cancels → Discard data, end use case

**Exceptions:**
- E1: Database connection failure → Log error, display system error
- E2: Email service unavailable → Save as pending verification

---

## ✅ UC2: Authenticate User
**File:** `02_Authenticate_User_Complete.xml`

**Main Success:** User logs in with credentials + OTP verification

**Alternative Flows:**
- Alt 1: Invalid credentials → Increment failed attempts (max 3), temporarily lock after 3
- Alt 2: Inactive account → Display error, contact admin
- Alt 3: OTP expired/invalid → Allow resend (max 3), lock after limit
- Alt 4: User cancels → Discard session

**Exceptions:**
- E1: SMS service unavailable → Fallback to email OTP
- E2: Session creation failure → Return to login

---

## ✅ UC3: Enrol Security Device
**File:** `03_Enrol_Security_Device_Complete.xml`

**Main Success:** User pairs and registers new security device

**Alternative Flows:**
- Alt 1: Device not found → Show troubleshooting, allow retry
- Alt 2: Device already registered → Error, must remove from other system first
- Alt 3: Ownership verification fails → Allow 3 PIN attempts, lock device after
- Alt 4: Health check failed → Display warning, allow force enroll or troubleshoot

**Exceptions:**
- E1: Device communication error → Display error, offer retry with delay

---

## 📄 UC4: Remove Security Device
**File:** `04_Remove_Security_Device_Complete.xml`

**Main Success:** 
1. User selects device to remove
2. System shows device details and warnings
3. User confirms removal (with PIN)
4. System disables device
5. System removes from database
6. System confirms removal

**Alternative Flows:**
- Alt 1: User cancels removal → Discard action
- Alt 2: Incorrect PIN → Allow 3 attempts
- Alt 3: Device in use (alert active) → Warn user, require force remove
- Alt 4: Device offline → Remove anyway (may require factory reset later)

**Exceptions:**
- E1: Database error → Log error, retry option

---

## 📄 UC5: Calibrate/Test Sensors
**File:** `05_Calibrate_Test_Sensors_Complete.xml`

**Main Success:**
1. User selects sensor to calibrate
2. System shows current settings
3. User adjusts sensitivity/threshold
4. System runs test sequence
5. System displays test results
6. User confirms or adjusts further

**Alternative Flows:**
- Alt 1: Test fails → Show detailed results, suggest adjustments
- Alt 2: Sensor offline → Cannot test, show last known status
- Alt 3: Invalid settings → Display valid range, retry
- Alt 4: User skips test → Save settings without testing (warning shown)

**Exceptions:**
- E1: Sensor communication error → Display error, offer retry

---

## 📄 UC6: Configure Device Settings
**File:** `06_Configure_Device_Settings_Complete.xml`

**Main Success:**
1. User selects device
2. System displays current configuration
3. User modifies settings
4. System validates settings
5. System applies configuration to device
6. System confirms success

**Alternative Flows:**
- Alt 1: Invalid settings → Show validation errors, retry
- Alt 2: Device offline → Queue settings for later application
- Alt 3: User cancels → Discard changes
- Alt 4: Partial application → Some settings failed, show which ones

**Exceptions:**
- E1: Device communication error → Retry or queue for later

---

## 📄 UC7: Arm/Disarm System
**File:** `07_Arm_Disarm_System_Complete.xml`

**Main Success:**
1. User selects arm/disarm
2. System requests PIN
3. User enters PIN
4. User confirms action
5. System updates all device states
6. System logs event, displays success

**Alternative Flows:**
- Alt 1: Incorrect PIN → Allow 3 attempts, trigger security alert after
- Alt 2: Devices not ready → Show offline devices, allow force arm or cancel
- Alt 3: Open zones → Warn about open doors/windows, allow force or close first
- Alt 4: User cancels → Discard action
- Alt 5: Entry delay (disarm) → Countdown shown, must disarm within time

**Exceptions:**
- E1: System communication failure → Critical error, manual intervention needed

---

## 📄 UC8: View Live Status Dashboard
**File:** `08_View_Live_Status_Dashboard_Complete.xml`

**Main Success:**
1. User opens dashboard
2. System retrieves current system status
3. System retrieves all device statuses
4. System displays dashboard (system mode, zones, devices, recent events)
5. Dashboard auto-refreshes

**Alternative Flows:**
- Alt 1: Some devices offline → Show with "offline" indicator
- Alt 2: Stale data → Show last update timestamp, offer manual refresh
- Alt 3: Low battery devices → Highlight in warning color

**Exceptions:**
- E1: Database connection error → Show cached data with warning
- E2: Real-time update failure → Fallback to manual refresh only

---

## 📄 UC9: Review Event History & Export Log
**File:** `09_Review_Event_History_Export_Log_Complete.xml`

**Main Success:**
1. User opens event history
2. System displays recent events (paginated)
3. User applies filters (date range, event type, device, severity)
4. System shows filtered results
5. User exports to PDF/CSV
6. System generates file
7. System initiates download

**Alternative Flows:**
- Alt 1: No events match filter → Display "No results found"
- Alt 2: Large export (>10,000 events) → Warn user, offer date range limitation
- Alt 3: User cancels export → Stop generation
- Alt 4: Export format not supported → Show available formats

**Exceptions:**
- E1: Export generation fails → Log error, display failure message
- E2: Insufficient permissions → Display access denied

---

## 📄 UC10: Schedule Arming/Disarming
**File:** `10_Schedule_Arming_Disarming_Complete.xml`

**Main Success:**
1. User opens scheduling interface
2. System shows existing schedules
3. User creates new schedule (action, time, recurrence, zones)
4. System validates schedule
5. User confirms creation
6. System saves schedule
7. System confirms and shows next execution time

**Alternative Flows:**
- Alt 1: Schedule conflict → Warn about overlap, allow override or modify
- Alt 2: Invalid time → Show validation error
- Alt 3: User edits existing schedule → Load, modify, save
- Alt 4: User deletes schedule → Confirm deletion
- Alt 5: User cancels → Discard changes

**Exceptions:**
- E1: Database error → Retry save operation

---

## 📄 UC11: Configure Alert Rules & Channels
**File:** `11_Configure_Alert_Rules_Channels_Complete.xml`

**Main Success:**
1. User opens alert configuration
2. System shows current rules and channels
3. User modifies rules (conditions, priority, active times)
4. User modifies channels (SMS/Email/Push/Call, enabled/disabled)
5. System validates configuration
6. User confirms changes
7. System saves and applies immediately
8. System logs configuration change

**Alternative Flows:**
- Alt 1: Invalid rule condition → Show error, suggest valid syntax
- Alt 2: No channels enabled → Warn user, require at least one
- Alt 3: Test notification fails → Show which channels failed
- Alt 4: User cancels → Discard changes
- Alt 5: Conflicting rules → Warn about overlap, show priority order

**Exceptions:**
- E1: Notification service error → Save config, warn about delivery issues

---

## 📄 UC12: Receive & Acknowledge Alert
**File:** `12_Receive_Acknowledge_Alert_Complete.xml`

**Main Success:**
1. System detects unusual activity
2. System evaluates alert rules
3. System generates alert
4. System sends notifications (all enabled channels)
5. User opens notification
6. User views alert details (device, timestamp, severity, camera snapshot)
7. User acknowledges alert
8. System logs acknowledgment
9. System stops escalation
10. (Optional) User takes action (view live feed, call police)

**Alternative Flows:**
- Alt 1: No acknowledgment (escalation) → Wait 5 min, escalate to secondary contacts, then monitoring service
- Alt 2: False alarm → User marks as false alarm, system prompts for feedback
- Alt 3: Immediate action before acknowledgment → User views camera/arms system, then acknowledges
- Alt 4: Multiple simultaneous alerts → System shows count, user acknowledges individually or all at once
- Alt 5: User snoozes alert → Remind after specified time

**Exceptions:**
- E1: Notification delivery failure → Try all channels, escalate immediately if all fail
- E2: Communication loss → Queue alerts, deliver when restored, critical alerts escalate per schedule
- E3: Alert storm (>10 in 1 min) → Group alerts, send summary instead

---

## Implementation Notes

### File Naming Convention
```
[UC_Number]_[Use_Case_Name]_Complete.xml
```

### Diagram Structure
Each diagram includes:
1. **Title block** with UC number and name
2. **Lifelines** for all participants (Actor, System, External Systems, Database, Devices)
3. **Main Success Scenario** section (green background)
4. **Alternative Flows** sections (yellow background)
5. **Exception Handling** sections (red background)
6. **Annotations** with GRASP patterns where applicable
7. **Footer** summarizing all flows

### Visual Conventions
- **Solid arrows** (→): Synchronous calls/requests
- **Dashed arrows** (⤏): Responses/returns
- **Red arrows**: Errors/exceptions
- **Orange arrows**: Warnings
- **Green background** (#d5e8d4): Main success scenario
- **Yellow background** (#fff2cc): Alternative flows
- **Red background** (#f8cecc): Exception handling

### Message Numbering
- Main flow: 1, 2, 3...
- Alternative flow 1: 3a, 4a, 5a...
- Alternative flow 2: 3b, 4b, 5b...
- Alternative flow 3: 3c, 4c, 5c...
- Exceptions: Use prime notation (7', 8') or descriptive labels

---

## Mapping to GRASP Patterns

Each sequence diagram demonstrates GRASP principles:

1. **Controller** - System object coordinates use case operations
2. **Information Expert** - Database manages data, Device validates its state
3. **Creator** - System creates domain objects (Alert, Schedule, Session)
4. **Low Coupling** - Clear separation between UI, System logic, and Data
5. **High Cohesion** - Each participant has focused responsibility
6. **Indirection** - System mediates between User and external services
7. **Polymorphism** - Device types handle operations differently
8. **Pure Fabrication** - System acts as service layer
9. **Protected Variations** - Stable interfaces despite implementation changes

---

## Deliverable 5 Checklist

### Required Components:
- ✅ Class Diagram with GRASP patterns (`ClassDiagram_GRASP.xml`)
- ✅ GRASP documentation (`GRASP_Patterns_Documentation.md`)
- ✅ Sequence Diagrams for each use case:
  - ✅ UC1: Register Account
  - ✅ UC2: Authenticate User
  - ✅ UC3: Enrol Security Device
  - ✅ UC4: Remove Security Device
  - ✅ UC5: Calibrate/Test Sensors
  - ✅ UC6: Configure Device Settings
  - ✅ UC7: Arm/Disarm System
  - ✅ UC8: View Live Status Dashboard
  - ✅ UC9: Review Event History & Export Log
  - ✅ UC10: Schedule Arming/Disarming
  - ✅ UC11: Configure Alert Rules & Channels
  - ✅ UC12: Receive & Acknowledge Alert

### Each Sequence Diagram Includes:
- ✅ Main Success Scenario
- ✅ At least 3 alternative flows
- ✅ At least 1 exception handling flow
- ✅ Proper message numbering
- ✅ Clear lifelines and activation boxes
- ✅ Return messages
- ✅ Notes and annotations

---

## Authors
- **Zaki Nabeel** (23I-0508)
- **Shehryar Faisal** (23I-0604)
- **Muhammad Sameer** (23I-0634)

**Course:** Software Engineering  
**Section:** CS-D 2023  
**Date:** November 4, 2025

**Instructor:** [Your Instructor Name]  
**Institution:** [Your University Name]

---

## References
- Deliverable 3 PDF (Use Case Specifications)
- Domain Model Diagram (`updatedDomainModel.xml`)
- System Sequence Diagrams (Main scenarios in `i230508_i230604_i230634_SSD/`)
- GRASP Patterns Documentation

---

**END OF SUMMARY**

