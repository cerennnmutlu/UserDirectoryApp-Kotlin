# User Directory App 📱

A modern Android application for viewing user lists and detailed user information.

## 📋 Features

- ✅ Display user list
- 🔍 Real-time search functionality
- 👤 User detail page
- 🌐 JSONPlaceholder API integration
- 📱 Material Design UI
- 🔄 Loading and error state management
- 🏗️ MVVM Architecture Pattern

## 🛠 Technology Stack

### **Development Environment**
- **Platform:** Android (Native)
- **Language:** Kotlin 2.0.21
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 36

### **Libraries**
- **Retrofit 2.9.0** - API calls
- **Gson 2.10.1** - JSON parsing
- **OkHttp 4.11.0** - HTTP client
- **Material Design 1.12.0** - UI components
- **LiveData & ViewModel 2.7.0** - Architecture Components
- **RecyclerView 1.3.2** - List display

## 🏗 Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   MainActivity  │    │ UserDetailActivity│    │   UserViewModel │
│                 │    │                 │    │                 │
│ - User List     │◄──►│ - User Details  │◄──►│ - API Calls     │
│ - Search        │    │ - Navigation    │    │ - LiveData      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                        │                        │
         └────────────────────────┼────────────────────────┘
                                  ▼
                    ┌─────────────────────────┐
                    │    JSONPlaceholder API  │
                    │                         │
                    │ - /users (GET)          │
                    │ - /users/{id} (GET)     │
                    └─────────────────────────┘
```

## 📁 Project Structure

```
app/src/main/java/com/cerenmutludevelopment/userdirectoryappui/
├── model/
│   └── User.kt                 # User data model
├── network/
│   ├── ApiClient.kt           # Retrofit client
│   └── UserApiService.kt      # API service interface
├── adapter/
│   └── UserAdapter.kt         # RecyclerView adapter
├── viewmodel/
│   └── UserViewModel.kt       # ViewModel class
├── MainActivity.kt            # Main page
└── UserDetailActivity.kt      # Detail page
```

## 🚀 Installation

### Requirements
- Android Studio Arctic Fox or later
- JDK 11 or later
- Android SDK 24+
- Internet connection (for API calls)

### Steps

1. **Clone the project:**
   ```bash
   git clone https://github.com/username/UserDirectoryApp.git
   cd UserDirectoryApp
   ```

2. **Open in Android Studio:**
   - Launch Android Studio
   - Select "Open an existing project"
   - Choose the project folder

3. **Gradle sync:**
   - Android Studio will automatically start gradle sync
   - Wait for all dependencies to download

4. **Run the application:**
   - Connect an emulator or physical device
   - Press the Run button (Shift+F10)

## 📱 Usage

### Main Page
- All users are listed when the app opens
- Use the search bar to filter users
- Tap any user to navigate to the detail page

### Detail Page
- Displays complete user information
- Use the back button to return to the main page

### Search Function
- Real-time search
- Filter by name, username, and email
- Case-insensitive

## 🔧 API Integration

**Base URL:** `https://jsonplaceholder.typicode.com/`

### Endpoints
- `GET /users` - Fetch all users
- `GET /users/{id}` - Fetch specific user

### Sample Response
```json
{
  "id": 1,
  "name": "Leanne Graham",
  "username": "Bret",
  "email": "Sincere@april.biz",
  "phone": "1-770-736-8031 x56442",
  "website": "hildegard.org"
}
```

## 🧪 Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

## 👨‍💻 Developer

**Ceren Mutlu**
![WhatsApp Image 2025-09-05 at 18 01 09](https://github.com/user-attachments/assets/550d7244-da44-4cda-a637-d619d4c61911)

![WhatsApp Image 2025-09-05 at 18 01 10](https://github.com/user-attachments/assets/60fc0a65-5f5a-4012-9a8a-b8a7b85ca7e2)


---

**Note:** This application was developed for educational purposes and uses the JSONPlaceholder test API.
