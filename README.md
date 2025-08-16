# Training Android App

A beautiful Android application that demonstrates MVVM architecture with Clean Architecture principles, built with modern Android development practices.

## Features

- **Accounts List Screen**: Displays a beautiful list of financial accounts with pull-to-refresh functionality
- **Account Detail Screen**: Shows comprehensive details of selected accounts
- **Modern UI**: Material Design 3 with beautiful cards, icons, and smooth animations
- **Theme Support**: Light and dark theme switching
- **Offline Support**: Local database caching with Room
- **Real-time Updates**: Live data with Kotlin Flow

## Architecture

This app follows **Clean Architecture** principles with **MVVM** pattern:

### Domain Layer
- **Models**: Business entities (`Account`)
- **Repository Interface**: Data contract (`AccountRepository`)
- **Use Cases**: Business logic (`GetAccountsUseCase`, `GetAccountByIdUseCase`, `RefreshAccountsUseCase`)

### Data Layer
- **DTOs**: Network response models (`AccountDto`)
- **Entities**: Database models (`AccountEntity`)
- **Mappers**: Data transformation (`AccountMapper`)
- **Remote Data Source**: API calls via Retrofit
- **Local Data Source**: Room database operations
- **Repository Implementation**: Coordinates data sources

### Presentation Layer
- **ViewModels**: State management (`AccountsViewModel`, `AccountDetailViewModel`)
- **Fragments**: UI components (`AccountsFragment`, `AccountDetailFragment`)
- **Adapter**: RecyclerView adapter (`AccountsAdapter`)
- **Base Classes**: Common functionality (`BaseViewModel`, `BaseFragment`, `BaseActivity`)

## Technologies Used

- **Kotlin**: Modern programming language
- **MVVM + Clean Architecture**: Separation of concerns
- **DataBinding**: View-ViewModel binding
- **Room**: Local database
- **Retrofit**: Network API calls
- **Koin**: Dependency injection
- **Navigation Component**: Screen navigation
- **Kotlin Flow**: Reactive programming
- **Material Design**: Beautiful UI components

## Project Structure

```
app/src/main/java/com/lambao/training/
├── data/
│   ├── dto/           # Network response models
│   ├── entity/        # Database models
│   ├── local/         # Local data source
│   ├── mapper/        # Data transformers
│   ├── remote/        # Remote data source
│   └── repository/    # Repository implementations
├── di/                # Dependency injection
├── domain/
│   ├── model/         # Business models
│   ├── repository/    # Repository interfaces
│   └── usecase/       # Business logic
└── presentation/
    ├── accounts/      # Accounts list screen
    ├── accountdetail/ # Account detail screen
    └── base/          # Base classes
```

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd training
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project folder and select it

3. **Sync Project**
   - Wait for Gradle sync to complete
   - Ensure all dependencies are downloaded

4. **Run the App**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon)

## API Endpoint

The app connects to the mock API:
```
https://689bef8058a27b18087c7b97.mockapi.io/accounts
```

## Key Features Implementation

### Data Binding
- XML layouts use `<layout>` tags with `<data>` sections
- ViewModels are bound to layouts for automatic UI updates
- Two-way binding for form inputs

### Navigation
- Navigation graph defined in `nav_graph.xml`
- Safe args for type-safe navigation
- Deep linking support

### Dependency Injection
- Koin modules for clean dependency management
- ViewModels injected automatically
- Repository pattern with clean interfaces

### Offline Support
- Room database for local caching
- Repository pattern with offline-first approach
- Automatic data synchronization

## UI/UX Features

- **Beautiful Cards**: Material Design cards with elevation and shadows
- **Smooth Animations**: RecyclerView animations and transitions
- **Responsive Design**: Adapts to different screen sizes
- **Accessibility**: Proper content descriptions and labels
- **Theme Switching**: Automatic light/dark theme support

## Testing

The project includes:
- Unit tests for ViewModels and Use Cases
- Integration tests for Repository
- UI tests for Fragments

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is for educational purposes and demonstrates modern Android development practices.

## Contact

For questions or feedback, please open an issue in the repository.
