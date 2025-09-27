# Walkthrough — Design Choices & How to Explain the Codebase

This file helps the candidate walk reviewers through the codebase, file-by-file, and explains the key decisions.

## High-level goals
- Keep each class small and focused (Single Responsibility Principle).
- Each class in its own file (per instruction).
- Use standard Java packages to allow easy navigation.
- Provide robust error handling and retries for transient failures.
- Use interfaces and abstractions so implementations can be swapped easily.

## Key utility classes
- `com.patterns.demo.util.LogUtil` — configures a shared java.util.logging.Logger. Use this to show where/how logging is centralized.
- `com.patterns.demo.util.RetryUtil` — generic retry helper using exponential backoff. Emphasize why it's important for transient network or I/O failures.

## Behavioral patterns
- **Observer** (`behavioural.observer.*`):
  - `Subject` / `Observer` interfaces.
  - `WeatherStation` is the subject and publishes updates.
  - `DisplayUnit` and `MobileApp` are observers; they demonstrate different update behaviors.
  - `ObserverDemo` shows registering/unregistering and sending updates.

- **Strategy** (`behavioural.strategy.*`):
  - `PaymentStrategy` interface and concrete strategies.
  - `PaymentContext` holds the active strategy and demonstrates runtime switching.

## Creational patterns
- **Factory Method** (`creational.factory.*`):
  - `VehicleFactory` (abstract creator) and concrete factories like `CarFactory`.
  - `VehicleFactoryDemo` shows how factories encapsulate object creation.

- **Builder** (`creational.builder.*`):
  - `UserProfile` with nested static `Builder`.
  - Demonstrates creation of complex objects with optional fields and validations.

## Structural patterns
- **Adapter** (`structural.adapter.*`):
  - `ThirdPartyPaymentService` simulates a legacy API with cents-based amounts.
  - `ThirdPartyPaymentAdapter` adapts it to our `PaymentGateway` interface.
  - `AdapterDemo` shows usage and how it isolates third-party details.

- **Decorator** (`structural.decorator.*`):
  - `DataService` interface, `BasicDataService` implementation.
  - `DataServiceDecorator` base class and `LoggingDecorator` / `CachingDecorator`.
  - `DecoratorDemo` shows stacking decorators in different orders.
