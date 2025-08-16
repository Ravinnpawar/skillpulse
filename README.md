# SkillPulse - Android App

A modern Android application built with Jetpack Compose, following MVVM architecture with Hilt dependency injection, Room database, and Firebase backend.

## 🚀 Features

### Core Features
- **Splash Screen**: Animated branding with SkillPulse logo and tagline
- **Authentication**: Multiple sign-in options (Google, Microsoft, Cognizant SSO, Guest mode)
- **Onboarding**: Interactive introduction to app features
- **Home Dashboard**: Central hub with XP progress, quick actions, and AI recommendations
- **Learning Recommendations**: AI-powered course suggestions
- **Gamification**: XP system, badges, and achievements
- **Leaderboards**: Company-wide and department rankings
- **Progress Tracking**: Streak monitoring and learning analytics
- **Profile Management**: User settings and preferences
- **AI Chatbot**: On-demand AI mentor (planned feature)

### Technical Features
- **MVVM Architecture**: Clean separation of concerns
- **Hilt Dependency Injection**: Modern DI framework
- **Room Database**: Local data persistence
- **Firebase Integration**: Authentication, Firestore, Analytics
- **Jetpack Compose**: Modern declarative UI
- **Navigation Component**: Type-safe navigation
- **Material 3 Design**: Latest Material Design guidelines

## 🛠 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Local Database**: Room
- **Backend**: Firebase (Auth, Firestore, Analytics)
- **Navigation**: Navigation Compose
- **Image Loading**: Coil
- **Animations**: Lottie
- **Build System**: Gradle with Version Catalogs

## 📱 Screen Flow

1. **Splash Screen** → Shows branding and loading animation
2. **Login Screen** → Multiple authentication options
3. **Onboarding** → 4 slides introducing app features
4. **Home Dashboard** → Main hub with XP progress and quick actions
5. **Learning Recommendations** → AI-suggested courses
6. **Course Detail** → Individual course information
7. **Gamification** → Badges and achievements
8. **Leaderboard** → Rankings and competition
9. **Progress Tracking** → Learning analytics
10. **Profile** → User settings and preferences
11. **AI Chat** → Interactive AI mentor (planned)

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 24+
- Kotlin 2.0.21+
- Java 11+

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd SkillPulse1
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory and select it

3. **Configure Firebase** (Optional for demo)
   - Go to [Firebase Console](https://console.firebase.google.com/)
   - Create a new project or use existing one
   - Add Android app with package name `com.vibe.skillpulse`
   - Download `google-services.json` and replace the placeholder in `app/` directory
   - Enable Authentication, Firestore, and Analytics services

4. **Build and Run**
   - Sync project with Gradle files
   - Connect Android device or start emulator
   - Click "Run" button or press Shift+F10

### Demo Mode
The app includes a demo mode that doesn't require Firebase setup:
- Click "Continue as Guest" on the login screen
- All features work with mock data
- Perfect for testing and demonstration

## 📁 Project Structure

```
app/src/main/java/com/vibe/skillpulse/
├── data/
│   ├── local/
│   │   ├── dao/           # Room DAOs
│   │   ├── entity/        # Room entities
│   │   └── SkillPulseDatabase.kt
│   ├── mapper/            # Data mappers
│   └── repository/        # Repository implementations
├── di/                    # Hilt dependency injection modules
├── domain/
│   └── model/             # Domain models
├── navigation/            # Navigation setup
├── ui/
│   ├── screens/           # UI screens
│   │   ├── home/
│   │   ├── login/
│   │   ├── onboarding/
│   │   └── splash/
│   └── theme/             # App theme and styling
└── MainActivity.kt
```

## 🎨 Design System

### Colors
- **Primary**: Blue (#2563EB)
- **Secondary**: Purple (#8B5CF6)
- **Success**: Green (#10B981)
- **Warning**: Orange (#F59E0B)
- **Error**: Red (#EF4444)
- **XP Gold**: (#FFD700)

### Typography
- **Headlines**: Bold, large text for titles
- **Body**: Regular text for descriptions
- **Captions**: Small text for metadata

### Components
- **Cards**: Rounded corners with elevation
- **Buttons**: Material 3 design with proper states
- **Progress Indicators**: Animated progress bars
- **Navigation**: Bottom navigation with icons

## 🔧 Configuration

### Build Variants
- **Debug**: Development build with logging
- **Release**: Production build with optimizations

### Dependencies
All dependencies are managed through Version Catalogs in `gradle/libs.versions.toml`

## 🧪 Testing

### Unit Tests
- Repository tests
- Use case tests
- ViewModel tests

### UI Tests
- Screen navigation tests
- Component interaction tests

### Manual Testing
- Test all authentication flows
- Verify data persistence
- Check offline functionality

## 📦 Build & Deploy

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

### APK Location
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the documentation

## 🔮 Future Enhancements

- [ ] AI Chatbot integration
- [ ] Push notifications
- [ ] Offline mode improvements
- [ ] Social features
- [ ] Advanced analytics
- [ ] Multi-language support
- [ ] Dark/Light theme toggle
- [ ] Accessibility improvements

---

**SkillPulse** - Level Up Your Skills. Earn. Compete. Grow. 🚀

