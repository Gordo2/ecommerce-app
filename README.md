# E-Commerce Android App

Production-ready Android mobile application for E-commerce platform built with Kotlin and Jetpack Compose.

## Features

- **Authentication**: Google Sign-In with JWT token management
- **Product Browsing**: Search, filter, and view detailed product information
- **Shopping Cart**: Add, update, remove items with real-time total calculation
- **Checkout**: Multi-step checkout with GPS location picker
- **Payments**: M-Pesa integration + Cash on Delivery
- **Orders**: Order history and status tracking
- **Push Notifications**: Real-time updates via Firebase Cloud Messaging
- **Offline Support**: Room database caching
- **Dark Mode**: Full Material3 theme support

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose (Material3)
- **Architecture**: MVVM + Clean Architecture
- **DI**: Hilt
- **Networking**: Retrofit + OkHttp
- **Local Storage**: Room Database + DataStore
- **Image Loading**: Coil
- **Maps**: Google Maps Compose
- **Authentication**: Google Sign-In
- **Notifications**: Firebase Cloud Messaging

## Prerequisites

- Android Studio Hedgehog or later
- JDK 17
- Android SDK 34
- Google Services JSON file
- Backend API running (see backend README)

## Project Structure

```
app/src/main/java/com/ecommerce/android/
├── data/
│   ├── local/          # Room DB, DataStore
│   ├── remote/         # Retrofit API
│   ├── repository/     # Repository implementations
│   └── model/          # Data models
├── domain/
│   ├── model/          # Domain models
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Use cases
├── presentation/
│   ├── auth/           # Login screens
│   ├── products/       # Product list/detail
│   ├── cart/           # Shopping cart
│   ├── checkout/       # Checkout flow
│   ├── orders/         # Order history
│   ├── theme/          # Material3 theme
│   ├── components/     # Reusable composables
│   └── navigation/     # Navigation graph
├── di/                 # Hilt modules
└── util/               # Utilities
```

## Setup

### 1. Clone and Open Project

```bash
git clone <repository-url>
cd android
```

Open the project in Android Studio.

### 2. Configure Backend API

Update `app/build.gradle`:

```gradle
// For emulator (default)
buildConfigField "String", "API_BASE_URL", "\"http://10.0.2.2:8080/api/\""

// For physical device (use your computer's IP)
buildConfigField "String", "API_BASE_URL", "\"http://192.168.1.X:8080/api/\""
```

### 3. Google Sign-In Setup

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create OAuth 2.0 Client ID for Android
3. Get SHA-1 fingerprint:
   ```bash
   ./gradlew signingReport
   ```
4. Add SHA-1 to Google Console
5. Download `google-services.json`
6. Place it in `app/` directory

### 4. Firebase Cloud Messaging

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Add Android app to your project
3. Download `google-services.json` (same file as above)
4. Enable Cloud Messaging in Firebase

### 5. Google Maps API

1. Enable Maps SDK for Android in Google Cloud Console
2. Create API key
3. Add to `local.properties`:
   ```
   MAPS_API_KEY=your-api-key-here
   ```

## Build and Run

### Debug Build

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Or use Android Studio's Run button.

### Release Build

1. Create keystore:
   ```bash
   keytool -genkey -v -keystore ecommerce-release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias ecommerce
   ```

2. Add to `local.properties`:
   ```
   storeFile=../ecommerce-release.jks
   storePassword=your-password
   keyAlias=ecommerce
   keyPassword=your-password
   ```

3. Build release APK:
   ```bash
   ./gradlew assembleRelease
   ```

## Key Components

### Authentication
- Google Sign-In integration
- JWT token storage in DataStore
- Automatic token refresh
- Secure API requests with AuthInterceptor

### Product Management
- Lazy loading with pagination
- Search and category filtering
- Image caching with Coil
- Offline product viewing

### Shopping Cart
- Real-time cart updates
- Stock validation
- Cart persistence
- Subtotal and total calculation

### Checkout & Orders
- Multi-step checkout flow
- GPS location picker with Google Maps
- Manual address entry
- Order status tracking
- Payment method selection

### Payments
- M-Pesa STK Push integration
- Cash on Delivery option
- Payment status monitoring
- Payment success/failure handling

### Notifications
- FCM token registration
- Order updates
- Payment notifications
- Background and foreground handling

## Testing

```bash
# Unit tests
./gradlew testDebugUnitTest

# Instrumented tests
./gradlew connectedAndroidTest
```

## Architecture

The app follows Clean Architecture principles with MVVM pattern:

- **Presentation Layer**: Composables + ViewModels
- **Domain Layer**: Use Cases + Domain Models
- **Data Layer**: Repositories + Data Sources (Remote & Local)

### Data Flow

```
UI (Composable) 
  ↓
ViewModel 
  ↓
Use Case (optional)
  ↓
Repository 
  ↓ 
Data Source (API / Database)
```

## Dependencies

See `app/build.gradle` for complete list. Key dependencies:
- Compose BOM 2024.01.00
- Hilt 2.50
- Retrofit 2.9.0
- Room 2.6.1
- Firebase BOM 32.7.1
- Coil 2.5.0

## Configuration Files Needed

Create these files (not tracked in git):

1. `google-services.json` - Firebase configuration
2. `local.properties` - Local API keys:
   ```
   MAPS_API_KEY=your-maps-api-key
   ```

## Troubleshooting

### Cannot connect to backend
- Emulator: Use `10.0.2.2` instead of `localhost`
- Physical device: Ensure same WiFi network, use computer's IP

### Google Sign-In fails
- Verify SHA-1 fingerprint matches
- Check `google-services.json` is in correct location
- Ensure OAuth consent screen is configured

### Maps not showing
- Verify Maps API key in `local.properties`
- Enable Maps SDK for Android in Google Cloud
- Check API key restrictions

### FCM notifications not received
- Verify Firebase configuration
- Check notification permissions granted
- Test with FCM console test message

## License

MIT
