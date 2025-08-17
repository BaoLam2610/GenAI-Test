# Data Layer Guidelines

## Overview
The Data layer is responsible for handling data operations, including network requests, database access, and caching strategies. It should expose clean APIs for the Domain layer.

## Rules
- Use **DTO (Data Transfer Object)** classes for parsing **network responses**.
- Use **Entity** classes for **Room database** and local storage.
- Implement **Mappers** to transform between DTO, Entity, and Domain models.
- Create a **Repository** as the single source of truth, coordinating:
  - **RemoteDataSource** for API calls
  - **LocalDataSource** for Room database or cache
- Ensure all repository functions return either **Flow** or **suspend functions**.
- Apply **Dependency Injection (DI)** (Koin) for providing repositories and data sources.
- Follow **error handling best practices** (e.g., sealed classes for Result states).
