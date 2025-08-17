# Coding Conventions

## Overview
This guideline defines conventions for writing clean, consistent, and maintainable Kotlin code.

## General Rules
- Follow **Kotlin Coding Conventions** (naming, spacing, line breaks).
- Use **CamelCase** for variable, function, and property names.
- Use **PascalCase** for class, interface, and object names.
- Keep functions small and focused on a single task.

## Architecture Rules
- Follow **MVVM + Clean Architecture**.
- Keep **Separation of Concerns** between layers.
- Avoid business logic inside ViewModel or View; delegate to **UseCases**.

## Code Style
- Prefer **immutability** (`val` over `var`).
- Use **extension functions** to add utility functionality.
- Use **sealed classes** and **data classes** for representing state and events.
- Follow **SOLID principles** when structuring classes.
- Write **unit tests** for UseCases, Mappers, and Repositories.

## Dependency Injection
- Use **Koin** for DI.
- Define modules per feature or layer (e.g., `dataModule`, `domainModule`, `presentationModule`).
