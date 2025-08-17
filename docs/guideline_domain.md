# Domain Layer Guidelines

## Overview
The Domain layer contains the business logic of the application. It should be independent of Android framework components.

## Rules
- Define **Domain Models** that represent clean data for the UI (not tied to DTO or Entity).
- Implement **UseCases** to encapsulate business logic:
  - **UseCase**: simple one-time execution.
  - **FlowUseCase**: handles streaming data or continuous updates.
- Ensure each UseCase is a **single responsibility** function and can be reused across different features.
- Domain layer should not depend on the Data or Presentation layer.
- Use **Kotlin Coroutines + Flow** for asynchronous and reactive operations.
