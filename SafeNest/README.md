# SafeNest Smart Home Security System UI

JavaFX + FXML starter project for the SafeNest dashboard.  
Implements the application shell, navigation scaffold, placeholder views, and sample data models so a student team can iterate on visuals and behavior.

## Project Structure

```
SafeNest
 ├─ pom.xml
 ├─ README.md
 └─ src
    └─ main
       ├─ java
       │  └─ com.safenest
       │     ├─ app          # SafeNestApplication, AppNavigator
       │     ├─ controller   # UI controllers (dashboard, devices, alerts,…)
       │     ├─ model        # POJOs for devices, alerts, schedules, users
       │     └─ service      # Mock data provider and state helpers
       └─ resources
          └─ com.safenest
             ├─ view        # FXML layouts
             ├─ styles      # CSS themes
             └─ icons       # vector/png placeholders
```

## Requirements

- JDK 21 (or 17+) with JavaFX SDK installed.
- Maven 3.9+ (for javafx-maven-plugin) – install if not already available.

Set `JAVA_FX_HOME` or update `pom.xml` with the preferred JavaFX dependency coordinates.

## Running locally

1. Install JavaFX SDK and Maven.
2. From the project root:
   ```bash
   mvn clean javafx:run
   ```
3. The SafeNest shell loads with sidebar navigation and placeholder content for:
   - Dashboard
   - Devices & device details
   - Alerts (active alerts, rules, channels)
   - Schedules
   - History / Logs
   - Admin user management

## Next steps

- Replace mock data in `com.safenest.service.MockDataService`.
- Hook controllers to real services / persistence.
- Flesh out validation, dialogs, and device operations according to the requirements documents.
- Add SVG icons to `src/main/resources/com/safenest/icons`.

This scaffold focuses on clarity, modularity, and alignment with the SafeNest UI blueprint so the team can iterate quickly.

