# Presentation Layer Guidelines

## Overview
The Presentation layer is responsible for displaying data to the user and handling UI logic. It should use **MVVM** with **Clean Architecture** principles.

## Rules
- Use **MVVM pattern** with:
  - **View (XML layouts + DataBinding)**
  - **ViewModel (extends BaseViewModel)**
- Implement **Base classes** for consistency:
  - `BaseActivity`
  - `BaseFragment`
  - `BaseDialog`
  - `BaseBottomSheet`
  - `BaseViewModel`
- Use **DataBinding** to bind ViewModels directly to XML views.
- ViewModel should only expose **immutable LiveData/StateFlow** to the UI.
- UI should observe **state objects** (sealed classes or data classes) for rendering screens.
- Apply **Android Jetpack Components** (Navigation, Lifecycle, LiveData/StateFlow, ViewModel, Room, WorkManager, etc.).
- Handle one-time events (e.g., navigation, toast, dialog) via **SingleLiveEvent** or **Channel/SharedFlow**.
