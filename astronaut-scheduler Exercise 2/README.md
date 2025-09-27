# Astronaut Daily Schedule Organizer (Console Java App)

Simple console application that demonstrates:
- Singleton Pattern (ScheduleManager)
- Factory Pattern (TaskFactory)
- Observer Pattern (ConflictObserver)
- SOLID design, defensive programming, logging, and basic CLI

## Run
```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.astronaut.scheduler.Main
```

## Notes
- Each class lives in its own file under `src/com/astronaut/scheduler`.
- Uses `java.time.LocalTime` for time handling (24-hour HH:mm).
- No infinite hard-coded loops; the CLI uses a controlled `while(!exit)` loop.
