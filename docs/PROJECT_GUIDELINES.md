# Android Project Guidelines & Best Practices

This document outlines the coding standards, best practices, and guidelines for the Training Android application. Following these guidelines ensures code quality, maintainability, and consistency across the project.

## 📱 Project Overview

**Training App** - A banking application that displays account information using MVVM architecture with Clean Architecture principles.

## 🏗️ Architecture Guidelines

### Clean Architecture Principles

1. **Separation of Concerns**: Each layer has a specific responsibility
2. **Dependency Rule**: Dependencies point inward (Domain → Data → Presentation)
3. **Testability**: Each layer can be tested independently
4. **Maintainability**: Easy to modify and extend

### Layer Structure

```
Presentation Layer (UI, ViewModels)
    ↓
Domain Layer (Use Cases, Entities, Repository Interfaces)
    ↓
Data Layer (Repository Implementations, Data Sources, DTOs)
```

## 📁 Project Structure

### Package Organization

```
com.lambao.training/
├── data/                           # Data Layer
│   ├── dto/                       # Data Transfer Objects
│   ├── entity/                    # Room Database Entities
│   ├── local/                     # Local Data Sources
│   ├── mapper/                    # Data Mappers
│   ├── remote/                    # Remote Data Sources
│   └── repository/                # Repository Implementations
├── di/                            # Dependency Injection
├── domain/                        # Domain Layer
│   ├── model/                     # Domain Models
│   ├── repository/                # Repository Interfaces
│   └── usecase/                   # Business Logic Use Cases
├── presentation/                   # Presentation Layer
│   ├── base/                      # Base Classes
│   ├── accounts/                  # Accounts List Screen
│   └── accountdetail/             # Account Detail Screen
└── TrainingApplication.kt         # Application Class
```

## 🎨 XML Layout Guidelines

### File Naming Convention

- **Activities**: `activity_*.xml`
- **Fragments**: `fragment_*.xml`
- **List Items**: `item_*.xml`
- **Dialogs**: `dialog_*.xml`
- **Bottom Sheets**: `bottom_sheet_*.xml`

### Layout Structure

```xml
<?xml version="1.0" encoding="utf-8"?>
<layout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools">

    <data>
        <!-- Data binding variables -->
    </data>

    <!-- Root layout with proper hierarchy -->
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:background="@color/background">

        <!-- Content organized by importance -->
        
    </androidx.constraintlayout.widget.ConstraintLayout>
</layout>
```

### Data Binding Best Practices

1. **Variable Naming**: Use descriptive names (e.g., `accountDetail`, not just `account`)
2. **Type Safety**: Always specify the type in data binding variables
3. **Null Safety**: Use safe navigation operators when needed

```xml
<!-- Good -->
<variable
    name="accountDetail"
    type="com.lambao.training.domain.model.Account" />

<!-- Avoid -->
<variable
    name="a"
    type="Object" />
```

### Layout Hierarchy Guidelines

1. **Use ConstraintLayout** for complex layouts
2. **Minimize nesting** - avoid deep view hierarchies
3. **Use proper margins** instead of padding for spacing between views
4. **Group related views** logically

### Text Styling

**Always use common text styles instead of inline attributes:**

```xml
<!-- ✅ Good - Using common styles -->
<TextView
    android:text="@{account.accountHolderName}"
    android:textAppearance="@style/TextAppearance.Training.Body1" />

<!-- ❌ Bad - Inline attributes -->
<TextView
    android:text="@{account.accountHolderName}"
    android:textColor="@color/text_primary"
    android:textSize="16sp"
    android:textStyle="bold" />
```

### Resource References

1. **Colors**: Use semantic color names
2. **Dimensions**: Define reusable dimensions in `dimens.xml`
3. **Strings**: Always use string resources, never hardcode text

```xml
<!-- ✅ Good -->
android:text="@string/account_number_label"
android:background="@color/surface"
android:layout_margin="@dimen/spacing_medium"

<!-- ❌ Bad -->
android:text="Account Number"
android:background="#FFFFFF"
android:layout_margin="16dp"
```

### Accessibility

1. **Content Description**: Always provide for ImageViews
2. **Semantic Properties**: Use proper content descriptions
3. **Touch Targets**: Minimum 48dp for interactive elements

```xml
<ImageView
    android:contentDescription="@string/account_icon_description"
    android:minHeight="48dp"
    android:minWidth="48dp" />
```

## 🔧 Kotlin Code Guidelines

### File Naming Convention

- **Classes**: PascalCase (e.g., `AccountDetailFragment`)
- **Files**: Match class names exactly
- **Functions**: camelCase (e.g., `getAccountById`)
- **Variables**: camelCase (e.g., `accountList`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_RETRY_COUNT`)

### Class Structure

```kotlin
package com.lambao.training.presentation.accounts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AccountsViewModel(
    private val getAccountsUseCase: GetAccountsUseCase,
    private val refreshAccountsUseCase: RefreshAccountsUseCase
) : BaseViewModel() {

    // Private properties
    private val _state = MutableStateFlow(AccountsState())
    
    // Public properties
    val state: StateFlow<AccountsState> = _state

    // Public functions
    fun loadAccounts() {
        // Implementation
    }

    // Private helper functions
    private fun handleError(error: Throwable) {
        // Implementation
    }

    companion object {
        private const val TAG = "AccountsViewModel"
    }
}
```

### Function Guidelines

1. **Single Responsibility**: Each function should do one thing
2. **Descriptive Names**: Function names should clearly describe what they do
3. **Parameter Validation**: Validate parameters at the beginning
4. **Return Early**: Use early returns to reduce nesting

```kotlin
// ✅ Good
fun getAccountById(id: String): Flow<Account?> {
    if (id.isBlank()) {
        return flowOf(null)
    }
    
    return repository.getAccountById(id)
}

// ❌ Bad
fun getAccountById(id: String): Flow<Account?> {
    if (id.isBlank()) {
        return flowOf(null)
    } else {
        return repository.getAccountById(id)
    }
}
```

### Variable Declaration

1. **Use `val` by default**, only use `var` when necessary
2. **Type inference**: Let Kotlin infer types when obvious
3. **Explicit types**: Use explicit types for complex or unclear cases

```kotlin
// ✅ Good
val accountList = mutableListOf<Account>()
val isLoading: Boolean = false
val accountId = args.accountId

// ❌ Bad
var accountList = mutableListOf<Account>()
var isLoading = false
var accountId = args.accountId
```

### Coroutines Best Practices

1. **Use appropriate dispatchers** for different operations
2. **Handle exceptions** properly
3. **Cancel coroutines** when not needed

```kotlin
// ✅ Good
viewModelScope.launch {
    try {
        val accounts = getAccountsUseCase()
        _state.value = _state.value.copy(
            accounts = accounts,
            isLoading = false
        )
    } catch (e: Exception) {
        _state.value = _state.value.copy(
            error = e.message,
            isLoading = false
        )
    }
}

// ❌ Bad
viewModelScope.launch {
    val accounts = getAccountsUseCase()
    _state.value = _state.value.copy(
        accounts = accounts,
        isLoading = false
    )
}
```

### State Management

1. **Use StateFlow** for reactive state
2. **Immutable state** - never modify state directly
3. **State copying** - always create new state instances

```kotlin
// ✅ Good
data class AccountsState(
    val accounts: List<Account> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

_state.value = _state.value.copy(
    accounts = newAccounts,
    isLoading = false
)

// ❌ Bad
_state.value.accounts = newAccounts
_state.value.isLoading = false
```

## 🗄️ Database Guidelines (Room)

### Entity Design

1. **Primary keys**: Use meaningful primary keys
2. **Indexing**: Add indexes for frequently queried fields
3. **Relationships**: Use proper foreign key relationships

```kotlin
@Entity(
    tableName = "accounts",
    indices = [Index("accountNumber")]
)
data class AccountEntity(
    @PrimaryKey
    val id: String,
    val accountHolderName: String,
    val accountNumber: String,
    val balance: Double,
    val currency: String,
    val createdAt: String,
    val lastUpdated: Long = System.currentTimeMillis()
)
```

### DAO Guidelines

1. **Use suspend functions** for database operations
2. **Return Flow** for reactive data
3. **Handle errors** gracefully

```kotlin
@Dao
interface AccountDao {
    @Query("SELECT * FROM accounts ORDER BY lastUpdated DESC")
    fun getAllAccounts(): Flow<List<AccountEntity>>
    
    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getAccountById(id: String): AccountEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccount(account: AccountEntity)
    
    @Delete
    suspend fun deleteAccount(account: AccountEntity)
}
```

## 🌐 Network Guidelines (Retrofit)

### API Service Design

1. **Use suspend functions** for network calls
2. **Proper error handling** with Result types
3. **Consistent endpoint naming**

```kotlin
interface AccountApiService {
    @GET("accounts")
    suspend fun getAccounts(): List<AccountDto>
    
    @GET("accounts/{id}")
    suspend fun getAccountById(@Path("id") id: String): AccountDto
}
```

### Error Handling

1. **Network errors**: Handle connectivity issues
2. **HTTP errors**: Handle different HTTP status codes
3. **Parsing errors**: Handle JSON parsing issues

```kotlin
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
```

## 🧪 Testing Guidelines

### Unit Tests

1. **Test ViewModels** with coroutine test rules
2. **Mock dependencies** using MockK
3. **Test state changes** and side effects

```kotlin
@get:Rule
val coroutineRule = MainCoroutineRule()

@Test
fun `when loading accounts, state should show loading`() = runTest {
    // Given
    val useCase = mockk<GetAccountsUseCase>()
    
    // When
    viewModel.loadAccounts()
    
    // Then
    assertEquals(true, viewModel.state.value.isLoading)
}
```

### UI Tests

1. **Test navigation** between screens
2. **Test data binding** works correctly
3. **Test user interactions** and state changes

## 📱 UI/UX Guidelines

### Material Design

1. **Follow Material Design** principles
2. **Use Material Components** when possible
3. **Consistent spacing** and typography

### Responsive Design

1. **Support different screen sizes**
2. **Handle orientation changes**
3. **Use ConstraintLayout** for flexible layouts

### Dark/Light Theme

1. **Provide both themes**
2. **Test contrast ratios**
3. **Use semantic colors**

## 🔒 Security Guidelines

### Data Protection

1. **Never log sensitive data**
2. **Use HTTPS** for network calls
3. **Validate user input**

### Network Security

1. **Certificate pinning** for production
2. **API key management** (don't hardcode)
3. **Input validation** on both client and server

## 📊 Performance Guidelines

### Memory Management

1. **Avoid memory leaks** in ViewModels
2. **Use ViewBinding** instead of findViewById
3. **Recycle views** properly in RecyclerViews

### Network Optimization

1. **Implement caching** strategies
2. **Use pagination** for large datasets
3. **Compress data** when possible

## 🚀 Deployment Guidelines

### Build Variants

1. **Debug**: Development and testing
2. **Release**: Production builds
3. **Staging**: Pre-production testing

### Version Management

1. **Semantic versioning** (MAJOR.MINOR.PATCH)
2. **Version codes** for Play Store
3. **Changelog** maintenance

## 📝 Code Review Checklist

### Before Submitting

- [ ] Code compiles without errors
- [ ] All tests pass
- [ ] No lint warnings
- [ ] Follows naming conventions
- [ ] Proper error handling
- [ ] Documentation updated
- [ ] Performance considerations

### Review Points

- [ ] Architecture principles followed
- [ ] Code is readable and maintainable
- [ ] Proper separation of concerns
- [ ] Error handling is comprehensive
- [ ] UI follows Material Design
- [ ] Accessibility requirements met

## 🛠️ Tools and Plugins

### Recommended Android Studio Plugins

1. **Kotlin**: Official Kotlin support
2. **Android Lint**: Code quality checks
3. **SonarLint**: Code quality and security
4. **Rainbow Brackets**: Better bracket visualization
5. **String Manipulation**: String utilities

### Gradle Dependencies

1. **Use version catalogs** for dependency management
2. **Keep dependencies updated**
3. **Use specific versions** instead of dynamic versions

## 📚 Documentation

### Code Documentation

1. **KDoc comments** for public APIs
2. **README files** for each module
3. **Architecture decision records** (ADRs)

### Example KDoc

```kotlin
/**
 * Retrieves an account by its unique identifier.
 *
 * @param id The unique identifier of the account
 * @return A Flow that emits the account if found, or null if not found
 * @throws IllegalArgumentException if the id is blank
 */
fun getAccountById(id: String): Flow<Account?> {
    // Implementation
}
```

## 🔄 Continuous Integration

### Automated Checks

1. **Build verification** on every commit
2. **Code quality checks** (lint, detekt)
3. **Test execution** on all supported platforms
4. **Security scanning** for vulnerabilities

## 📱 Platform Support

### Minimum Requirements

- **API Level**: 21 (Android 5.0)
- **Target API**: 34 (Android 14)
- **Kotlin Version**: 1.9.0+
- **Java Version**: 11+

## 🎯 Future Considerations

### Scalability

1. **Modular architecture** for large apps
2. **Feature flags** for gradual rollouts
3. **A/B testing** framework integration

### Modern Android Features

1. **Jetpack Compose** migration path
2. **Material You** design system
3. **Android 12+** features support

---

## 📋 Quick Reference

### Common Patterns

```kotlin
// ViewModel with StateFlow
class MyViewModel : BaseViewModel() {
    private val _state = MutableStateFlow(MyState())
    val state: StateFlow<MyState> = _state
    
    fun updateState(newState: MyState) {
        _state.value = newState
    }
}

// Repository pattern
class MyRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) : MyRepository {
    override suspend fun getData(): Flow<Data> {
        return localDataSource.getData()
    }
}
```

### XML Best Practices

```xml
<!-- Use data binding -->
<layout>
    <data>
        <variable name="viewModel" type="MyViewModel" />
    </data>
    
    <!-- Use common styles -->
    <TextView
        android:textAppearance="@style/TextAppearance.Training.Body1"
        android:text="@{viewModel.title}" />
</layout>
```

Follow these guidelines to maintain high code quality and consistency across the project. Regular code reviews and automated checks help ensure adherence to these standards.
