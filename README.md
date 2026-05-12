# CineFlix Android

A sleek and intuitive movie streaming application built with Kotlin and Jetpack Compose for Android. Discover, search, and track your favorite movies with a modern UI powered by The Movie Database (TMDB) API.

## Features

- 🎬 **Browse Movies** - Explore trending and popular movies with beautiful UI
- 🔍 **Search** - Find movies by title with real-time search functionality
- ⭐ **Favorites** - Save your favorite movies for quick access
- 📱 **Watch History** - Keep track of movies you've watched
- 🎯 **Movie Details** - View comprehensive information about movies including ratings, release dates, and overviews
- 🎨 **Modern Design** - Material Design 3 UI with smooth animations and responsive layouts
- 💾 **Offline Access** - Local database to store favorites and watch history

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (Local persistence)
- **API**: TMDB (The Movie Database API)
- **Networking**: Retrofit
- **Build System**: Gradle with Kotlin DSL

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/shelbyg2/cineflix/
│   │   │   ├── ui/
│   │   │   │   ├── screens/          # Compose screens (Home, Search, Details, Favorites)
│   │   │   │   ├── viewmodel/        # ViewModels for state management
│   │   │   │   ├── components/       # Reusable UI components
│   │   │   │   └── theme/            # App theme and styling
│   │   │   ├── data/
│   │   │   │   ├── models/           # Data models (Movie, WatchHistoryItem, etc.)
│   │   │   │   ├── local/            # Room database entities and DAOs
│   │   │   │   ├── repository/       # Data repositories
│   │   │   │   └── network/          # API services
│   │   │   ├── navigation/           # Navigation routing
│   │   │   └── MainActivity.kt       # App entry point
│   │   └── res/                      # Resources (strings, colors, themes)
│   ├── test/                         # Unit tests
│   └── androidTest/                  # Instrumented tests
├── build.gradle.kts                  # App-level dependencies and build config
└── proguard-rules.pro                # ProGuard/R8 obfuscation rules
```

## Getting Started

### Prerequisites

- Android Studio (Arctic Fox or newer)
- Android SDK 31 or higher
- TMDB API Key

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/shelbyg2/cineflix-android.git
   cd cineflix-android
   ```

2. **Get your TMDB API Key**
   - Visit [The Movie Database (TMDB)](https://www.themoviedb.org)
   - Create a free account and request an API key

3. **Add your API key**
   - Create or edit `local.properties` file in the project root:
   ```properties
   tmdb.api.key=YOUR_API_KEY_HERE
   ```

4. **Build and Run**
   - Open the project in Android Studio
   - Connect an Android device or start an emulator
   - Click "Run" or press `Shift + F10`

## Usage

### Home Screen
- Browse trending and popular movies
- Tap on any movie to view details

### Search
- Use the search bar to find movies by title
- See real-time results as you type

### Movie Details
- View comprehensive information including plot, rating, and release date
- Add/remove from favorites
- Mark as watched to track viewing history

### Favorites & Watch History
- Access your saved favorites
- View your complete watch history

## API Reference

This app uses the TMDB API v3. Key endpoints used:

- `/trending/movie/week` - Get trending movies
- `/search/movie` - Search for movies
- `/movie/{movie_id}` - Get movie details

## Contributing

Contributions are welcome! Feel free to submit issues and enhancement requests.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- [The Movie Database (TMDB)](https://www.themoviedb.org) for providing the movie data API
- [Jetpack Compose](https://developer.android.com/jetpack/compose) documentation and samples
- [Android Architecture Components](https://developer.android.com/topic/architecture)

---

**Note**: This is a personal project built for learning and portfolio purposes.
