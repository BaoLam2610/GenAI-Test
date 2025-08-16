# Training App - Coding Standards

This document defines the specific coding standards and patterns used in the Training Android application. These standards are based on the actual implementation and should be followed consistently.

## 🏗️ Architecture Standards

### MVVM with Clean Architecture

```kotlin
// ✅ Standard ViewModel structure
class AccountsViewModel(
    private val getAccountsUseCase: GetAccountsUseCase,
    private val refreshAccountsUseCase: RefreshAccountsUseCase
) : BaseViewModel() {
    
    private val _state = MutableStateFlow(AccountsState())
    val state: StateFlow<AccountsState> = _state
    
    fun loadAccounts() {
        launchCoroutine {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val accounts = getAccountsUseCase()
                _state.value = _state.value.copy(
                    accounts = accounts,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}
```

### State Management Pattern

```kotlin
// ✅ Standard state data class
data class AccountsState(
    val accounts: List<Account> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

// ✅ State updates using copy
_state.value = _state.value.copy(
    accounts = newAccounts,
    isLoading = false
)
```

## 📱 UI Layer Standards

### Fragment Structure

```kotlin
// ✅ Standard fragment structure
class AccountsFragment : BaseFragment<FragmentAccountsBinding>() {
    
    private val viewModel: AccountsViewModel by viewModels()
    
    override fun getViewBinding(): FragmentAccountsBinding {
        return FragmentAccountsBinding.inflate(layoutInflater)
    }
    
    override fun setupViews() {
        setupRecyclerView()
        setupSwipeRefresh()
    }
    
    override fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: AccountsState) {
        binding.progressBar.isVisible = state.isLoading
        binding.emptyText.isVisible = state.accounts.isEmpty() && !state.isLoading
        
        if (state.error != null) {
            // Handle error
        }
    }
}
```

### Base Classes Usage

```kotlin
// ✅ Always extend base classes
class AccountsFragment : BaseFragment<FragmentAccountsBinding>()
class AccountDetailFragment : BaseFragment<FragmentAccountDetailBinding>()
class AccountsViewModel : BaseViewModel()
```

## 🗄️ Data Layer Standards

### Repository Pattern

```kotlin
// ✅ Standard repository implementation
class AccountRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource,
    private val mapper: AccountMapper
) : AccountRepository {
    
    override suspend fun getAccounts(): Flow<List<Account>> {
        return localDataSource.getAccounts().map { entities ->
            entities.map { mapper.mapToDomain(it) }
        }
    }
    
    override suspend fun refreshAccounts() {
        try {
            val remoteAccounts = remoteDataSource.getAccounts()
            val entities = remoteAccounts.map { mapper.mapToEntity(it) }
            localDataSource.insertAccounts(entities)
        } catch (e: Exception) {
            // Handle error - local data remains available
        }
    }
}
```

### Mapper Pattern

```kotlin
// ✅ Standard mapper structure
object AccountMapper {
    
    fun mapToEntity(dto: AccountDto): AccountEntity {
        return AccountEntity(
            id = dto.id,
            accountHolderName = dto.accountHolderName,
            accountNumber = dto.accountNumber,
            balance = dto.balance,
            currency = dto.currency,
            createdAt = dto.createdAt,
            lastUpdated = System.currentTimeMillis()
        )
    }
    
    fun mapToDomain(entity: AccountEntity): Account {
        return Account(
            id = entity.id,
            accountHolderName = entity.accountHolderName,
            accountNumber = entity.accountNumber,
            balance = entity.balance,
            currency = entity.currency,
            createdAt = entity.createdAt
        )
    }
    
    fun mapToDomain(dto: AccountDto): Account {
        return Account(
            id = dto.id,
            accountHolderName = dto.accountHolderName,
            accountNumber = dto.accountNumber,
            balance = dto.balance,
            currency = dto.currency,
            createdAt = dto.createdAt
        )
    }
}
```

### Use Case Pattern

```kotlin
// ✅ Standard use case structure
class GetAccountsUseCase(
    private val repository: AccountRepository
) {
    suspend operator fun invoke(): Flow<List<Account>> {
        return repository.getAccounts()
    }
}

class GetAccountByIdUseCase(
    private val repository: AccountRepository
) {
    suspend operator fun invoke(id: String): Flow<Account?> {
        return repository.getAccountById(id)
    }
}
```

## 🌐 Network Layer Standards

### API Service

```kotlin
// ✅ Standard API service interface
interface AccountApiService {
    @GET("accounts")
    suspend fun getAccounts(): List<AccountDto>
    
    @GET("accounts/{id}")
    suspend fun getAccountById(@Path("id") id: String): AccountDto
}
```

### Remote Data Source

```kotlin
// ✅ Standard remote data source
class RemoteDataSource(
    private val apiService: AccountApiService
) {
    suspend fun getAccounts(): List<AccountDto> {
        return try {
            apiService.getAccounts()
        } catch (e: Exception) {
            throw NetworkException("Failed to fetch accounts", e)
        }
    }
}
```

## 🗄️ Database Standards

### Entity Structure

```kotlin
// ✅ Standard entity structure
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

### DAO Interface

```kotlin
// ✅ Standard DAO structure
@Dao
interface AccountDao {
    @Query("SELECT * FROM accounts ORDER BY lastUpdated DESC")
    fun getAllAccounts(): Flow<List<AccountEntity>>
    
    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getAccountById(id: String): AccountEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccounts(accounts: List<AccountEntity>)
    
    @Delete
    suspend fun deleteAllAccounts()
}
```

## 🎨 Layout Standards

### Data Binding Variables

```xml
<!-- ✅ Standard data binding structure -->
<data>
    <variable
        name="account"
        type="com.lambao.training.domain.model.Account" />
    
    <variable
        name="viewModel"
        type="com.lambao.training.presentation.accounts.AccountsViewModel" />
</data>
```

### Text Styling

```xml
<!-- ✅ Always use common text styles -->
<TextView
    android:text="@{account.accountHolderName}"
    android:textAppearance="@style/TextAppearance.Training.Body1" />

<TextView
    android:text="@{account.formattedBalance}"
    android:textAppearance="@style/TextAppearance.Training.BalanceMedium" />

<TextView
    android:text="@{account.accountType}"
    android:textAppearance="@style/TextAppearance.Training.AccountType" />
```

### Layout Structure

```xml
<!-- ✅ Standard layout hierarchy -->
<layout>
    <data>
        <!-- Variables -->
    </data>
    
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:background="@color/background">
        
        <!-- AppBarLayout for top navigation -->
        <com.google.android.material.appbar.AppBarLayout>
            <!-- Toolbar -->
        </com.google.android.material.appbar.AppBarLayout>
        
        <!-- Main content area -->
        <androidx.core.widget.NestedScrollView>
            <!-- Content -->
        </androidx.core.widget.NestedScrollView>
        
        <!-- Loading indicator -->
        <ProgressBar
            android:id="@+id/progressBar"
            android:visibility="gone" />
            
    </androidx.constraintlayout.widget.ConstraintLayout>
</layout>
```

## 🔧 Dependency Injection Standards

### Koin Module Structure

```kotlin
// ✅ Standard Koin module structure
val appModule = module {
    
    // Database
    single { AppDatabase.getInstance(get()) }
    single { get<AppDatabase>().accountDao() }
    
    // Network
    single { createOkHttpClient() }
    single { createRetrofit(get()) }
    single { get<Retrofit>().create(AccountApiService::class.java) }
    
    // Data sources
    single<RemoteDataSource> { RemoteDataSource(get()) }
    single<LocalDataSource> { LocalDataSource(get()) }
    
    // Mapper
    single { AccountMapper }
    
    // Repository
    single<AccountRepository> { AccountRepositoryImpl(get(), get(), get()) }
    
    // Use cases
    single { GetAccountsUseCase(get()) }
    single { GetAccountByIdUseCase(get()) }
    single { RefreshAccountsUseCase(get()) }
    
    // ViewModels
    factory { AccountsViewModel(get(), get()) }
    factory { AccountDetailViewModel(get()) }
}
```

## 📱 Navigation Standards

### Navigation Graph

```xml
<!-- ✅ Standard navigation structure -->
<navigation xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/nav_graph"
    app:startDestination="@id/accountsFragment">

    <fragment
        android:id="@+id/accountsFragment"
        android:name="com.lambao.training.presentation.accounts.AccountsFragment"
        android:label="Accounts" />

    <fragment
        android:id="@+id/accountDetailFragment"
        android:name="com.lambao.training.presentation.accountdetail.AccountDetailFragment"
        android:label="Account Details">
        
        <argument
            android:name="accountId"
            app:argType="string" />
    </fragment>
</navigation>
```

### Navigation in Fragments

```kotlin
// ✅ Standard navigation pattern
private fun navigateToAccountDetail(accountId: String) {
    findNavController().navigate(
        AccountsFragmentDirections.actionAccountsFragmentToAccountDetailFragment(accountId)
    )
}
```

## 🎨 UI Component Standards

### RecyclerView Adapter

```kotlin
// ✅ Standard adapter structure
class AccountsAdapter : ListAdapter<Account, AccountsAdapter.ViewHolder>(AccountDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAccountBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class ViewHolder(
        private val binding: ItemAccountBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(account: Account) {
            binding.account = account
            binding.executePendingBindings()
        }
    }
}
```

### Card Design

```xml
<!-- ✅ Standard card structure -->
<com.google.android.material.card.MaterialCardView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardCornerRadius="16dp"
    app:cardElevation="8dp">
    
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="24dp">
        
        <!-- Card content -->
        
    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
```

## 🔒 Error Handling Standards

### Exception Handling

```kotlin
// ✅ Standard error handling pattern
try {
    val result = performOperation()
    handleSuccess(result)
} catch (e: NetworkException) {
    handleNetworkError(e)
} catch (e: Exception) {
    handleGenericError(e)
}
```

### State Error Handling

```kotlin
// ✅ Standard error state pattern
_state.value = _state.value.copy(
    isLoading = false,
    error = e.message ?: "An unknown error occurred"
)
```

## 📱 Theme and Styling Standards

### Color Usage

```xml
<!-- ✅ Use semantic color names -->
android:background="@color/surface"
android:textColor="@color/text_primary"
android:backgroundTint="@color/primary"
```

### Dimension Usage

```xml
<!-- ✅ Use consistent spacing -->
android:layout_margin="@dimen/spacing_medium"
android:padding="@dimen/spacing_large"
android:layout_marginStart="@dimen/spacing_small"
```

## 🧪 Testing Standards

### ViewModel Testing

```kotlin
// ✅ Standard ViewModel test structure
@get:Rule
val coroutineRule = MainCoroutineRule()

@Test
fun `when loading accounts, state should show loading`() = runTest {
    // Given
    coEvery { getAccountsUseCase() } returns flowOf(emptyList())
    
    // When
    viewModel.loadAccounts()
    
    // Then
    assertTrue(viewModel.state.value.isLoading)
}
```

## 📝 Documentation Standards

### KDoc Comments

```kotlin
/**
 * Retrieves a list of all accounts from the repository.
 * 
 * @return A Flow that emits the list of accounts
 * @throws NetworkException when network request fails
 */
suspend fun getAccounts(): Flow<List<Account>>
```

### README Structure

```markdown
# Module Name

## Overview
Brief description of the module's purpose.

## Dependencies
List of dependencies and their purposes.

## Usage
Code examples showing how to use the module.

## Testing
Instructions for testing the module.
```

## 🔄 Code Review Standards

### Required Checks

- [ ] Follows established architecture patterns
- [ ] Uses base classes appropriately
- [ ] Implements proper error handling
- [ ] Uses common text styles
- [ ] Follows naming conventions
- [ ] Includes proper documentation
- [ ] Handles lifecycle correctly
- [ ] Uses data binding properly

### Architecture Compliance

- [ ] Clean Architecture principles followed
- [ ] Proper separation of concerns
- [ ] Dependency injection used correctly
- [ ] Repository pattern implemented
- [ ] Use cases encapsulate business logic
- [ ] ViewModels manage UI state

## 🚫 Anti-Patterns to Avoid

### Code Anti-Patterns

```kotlin
// ❌ Don't use findViewById
val textView = findViewById<TextView>(R.id.textView)

// ❌ Don't modify state directly
_state.value.accounts = newAccounts

// ❌ Don't use global variables
object GlobalState {
    var accounts = listOf<Account>()
}

// ❌ Don't ignore exceptions
try {
    performOperation()
} catch (e: Exception) {
    // Empty catch block
}
```

### Layout Anti-Patterns

```xml
<!-- ❌ Don't use inline text attributes -->
<TextView
    android:textColor="@color/text_primary"
    android:textSize="16sp"
    android:textStyle="bold" />

<!-- ❌ Don't hardcode strings -->
<TextView android:text="Account Number" />

<!-- ❌ Don't use deprecated attributes -->
android:layout_alignParentLeft="true"
```

## 📋 Quick Reference

### Common Imports

```kotlin
// Standard imports for fragments
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController

// Standard imports for ViewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Standard imports for adapters
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
```

### Standard File Structure

```
presentation/
├── base/
│   ├── BaseActivity.kt
│   ├── BaseFragment.kt
│   └── BaseViewModel.kt
├── accounts/
│   ├── AccountsFragment.kt
│   ├── AccountsViewModel.kt
│   ├── AccountsAdapter.kt
│   └── fragment_accounts.xml
└── accountdetail/
    ├── AccountDetailFragment.kt
    ├── AccountDetailViewModel.kt
    └── fragment_account_detail.xml
```

Follow these standards consistently to maintain code quality and project consistency. These standards reflect the actual implementation patterns used in the Training application.
