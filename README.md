# Android REST Client - Retrofit XML & JSON

A modern Android application demonstrating REST API integration using Retrofit with support for both JSON and XML data formats. This project showcases best practices for building Android clients that consume RESTful web services.

## 📋 Features

- **Dual Format Support**: Seamlessly switch between JSON and XML data formats
- **CRUD Operations**: Complete Create, Read, Update, Delete functionality for bank accounts
- **Modern UI**: Material Design components with RecyclerView for efficient list display
- **Repository Pattern**: Clean architecture with separation of concerns
- **Error Handling**: Comprehensive error handling and user feedback
- **Dynamic Format Switching**: Real-time switching between JSON and XML without app restart

## 🛠️ Technologies

- **Language**: Java 11
- **Framework**: Android SDK
- **Networking**: Retrofit 2.9.0
- **JSON Parsing**: Gson Converter
- **XML Parsing**: SimpleXML Converter
- **UI Components**: Material Design Components
- **Architecture**: Repository Pattern
- **Build System**: Gradle (Kotlin DSL)

## 📦 Dependencies

- Retrofit 2.9.0
- Gson Converter 2.9.0
- SimpleXML 2.7.1
- SimpleXML Converter 2.9.0
- Material Design Components
- AndroidX Libraries

## 🚀 Installation

### Prerequisites

- Android Studio (latest version recommended)
- JDK 11 or higher
- Android SDK with API level 24+ (Android 7.0)
- Gradle 7.0+

### Setup Instructions

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd Client-REST-Android-Retrofit-XML-JSON
   ```

2. **Open in Android Studio**

   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory

3. **Configure Base URL**

   - Open `app/src/main/java/ma/projet/restclient/config/RetrofitClient.java`
   - Update `BASE_URL` to match your server endpoint:
     ```java
     private static final String BASE_URL = "http://10.0.2.2:8082/";
     ```
   - For Android Emulator: Use `10.0.2.2` to access localhost
   - For Physical Device: Use your computer's IP address

4. **Sync Gradle**

   - Android Studio will automatically sync Gradle dependencies
   - If not, click "Sync Now" when prompted

5. **Run the Application**
   - Connect an Android device or start an emulator
   - Click "Run" or press `Shift+F10`
   - Select your target device

## 📁 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/ma/projet/restclient/
│   │   │   ├── adapter/
│   │   │   │   └── CompteAdapter.java          # RecyclerView adapter
│   │   │   ├── api/
│   │   │   │   └── CompteService.java          # Retrofit API interface
│   │   │   ├── config/
│   │   │   │   └── RetrofitClient.java         # Retrofit client configuration
│   │   │   ├── entities/
│   │   │   │   ├── Compte.java                 # Account entity model
│   │   │   │   └── CompteList.java             # XML wrapper for account list
│   │   │   ├── repository/
│   │   │   │   └── CompteRepository.java       # Data repository layer
│   │   │   └── MainActivity.java               # Main activity
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml           # Main activity layout
│   │   │   │   ├── dialog_add_compte.xml       # Add/Edit dialog layout
│   │   │   │   └── item_compte.xml             # RecyclerView item layout
│   │   │   └── values/                         # Resources (strings, colors, etc.)
│   │   └── AndroidManifest.xml
│   └── test/                                   # Unit tests
└── build.gradle.kts                            # App-level build configuration
```

## 🏗️ Architecture

### Components

1. **MainActivity**: Main UI controller handling user interactions
2. **CompteService**: Retrofit interface defining API endpoints
3. **RetrofitClient**: Singleton Retrofit client with dynamic converter selection
4. **CompteRepository**: Repository layer abstracting data operations
5. **CompteAdapter**: RecyclerView adapter for displaying account list
6. **Compte/CompteList**: Data models with XML annotations

### Data Flow

```
User Action → MainActivity → CompteRepository → CompteService → Retrofit → API Server
                                                                    ↓
User Interface ← CompteAdapter ← MainActivity ← Callback ← Response
```

## 🔧 Configuration

### API Endpoints

The application expects the following REST endpoints:

- `GET /banque/comptes` - Get all accounts (JSON/XML)
- `GET /banque/comptes/{id}` - Get account by ID
- `POST /banque/comptes` - Create new account
- `PUT /banque/comptes/{id}` - Update account
- `DELETE /banque/comptes/{id}` - Delete account

### Format Selection

The app uses RadioGroup to switch between JSON and XML formats:

- **JSON**: Uses GsonConverterFactory
- **XML**: Uses SimpleXmlConverterFactory

## 📱 Usage

1. **View Accounts**: Accounts are automatically loaded on app start
2. **Switch Format**: Use the radio buttons at the top to switch between JSON and XML
3. **Add Account**: Click the floating action button (+), enter balance and select account type
4. **Edit Account**: Click "Edit" on any account item
5. **Delete Account**: Click "Supprimer" and confirm deletion

## 🎯 Key Concepts Demonstrated

- **Retrofit Interface**: Defining REST endpoints with annotations
- **Converter Factories**: Handling different response formats
- **Repository Pattern**: Separating data access logic
- **RecyclerView**: Efficient list rendering
- **Material Design**: Modern Android UI components
- **Async Operations**: Handling network calls with callbacks

## 🔍 Important Notes

- **Emulator Networking**: Use `10.0.2.2` instead of `localhost` to access host machine
- **XML Parsing**: Requires `CompteList` wrapper class for XML list responses
- **Converter Order**: Only one converter factory is active at a time based on format selection
- **Thread Safety**: UI updates are handled on the main thread using `runOnUiThread()`

## 🐛 Troubleshooting

### Connection Issues

- Verify server is running and accessible
- Check BASE_URL configuration
- Ensure network permissions in AndroidManifest.xml
- For emulator, verify `10.0.2.2` is used correctly

### XML Parsing Errors

- Ensure `inline = true` in `@ElementList` annotation
- Verify XML structure matches entity annotations
- Check SimpleXML converter is properly configured

### Build Errors

- Sync Gradle: `File → Sync Project with Gradle Files`
- Invalidate caches: `File → Invalidate Caches / Restart`
- Clean project: `Build → Clean Project`

## 📄 License

This project is provided for educational purposes.

## 👤 Author

Educational project for learning Android REST API integration.

## 📚 Additional Resources

- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Android Developer Guide](https://developer.android.com/)
- [Material Design Components](https://material.io/components)
