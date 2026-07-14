# Android News App

An Android news application developed using Kotlin and XML. The application fetches news articles from a REST API using Retrofit and displays them in a RecyclerView.

Users can browse news articles, view detailed information about an article, open the complete article in a browser, and customize which information is displayed on the Home Screen.

## Features

- Fetch news articles from a REST API.
- Display articles using RecyclerView.
- Display news images using Glide.
- View detailed information about a selected article.
- Open the complete news article in a web browser.
- Customize the Home Screen.
- Show or hide article description.
- Show or hide news source.
- Show or hide article author.
- Show or hide published date.
- Save customization preferences using SharedPreferences.
- Format API timestamps into readable dates.
- Remove HTML tags and truncation markers from article content.
- Handle missing and failed article images.
- Display loading and error states.
- Retry failed network requests.
- Preserve news data across configuration changes using ViewModel.
- MVVM architecture using ViewModel and Repository.

## Tech Stack

- Kotlin
- XML
- RecyclerView
- Data Binding
- Retrofit
- REST API
- Gson
- Kotlin Coroutines
- ViewModel
- LiveData
- Repository Pattern
- Glide
- SharedPreferences
- Material Components

## Architecture

The application follows the MVVM architecture pattern.

```text
REST API
    ↓
Retrofit / ApiService
    ↓
NewsRepository
    ↓
NewsViewModel
    ↓
LiveData
    ↓
MainActivity
    ↓
NewsAdapter
    ↓
RecyclerView
```

When a user selects an article:

```text
RecyclerView
    ↓
NewsAdapter
    ↓
MainActivity
    ↓
Intent
    ↓
DetailsActivity
```

## Screens

### Home Screen

The Home Screen fetches news articles from the REST API and displays them using RecyclerView.

Each article can display:

- Image
- Title
- Description
- Source
- Author
- Published Date

The displayed fields depend on the user's customization preferences.

### Details Screen

The Details Screen displays information about the selected article, including:

- Article image
- Title
- Source
- Author
- Formatted published date
- Description
- Cleaned article content
- Read Full Article button

### Home Screen Customization

Users can choose which additional information is displayed on news cards.

Available options:

- Show Description
- Show Source
- Show Author
- Show Published Date

Preferences are stored using SharedPreferences and remain available after restarting the application.

## Project Structure

```text
com.example.newsapp
│
├── adapter
│   └── NewsAdapter.kt
│
├── model
│   ├── Article.kt
│   ├── NewsResponse.kt
│   └── Source.kt
│
├── network
│   ├── ApiService.kt
│   └── RetrofitClient.kt
│
├── repository
│   └── NewsRepository.kt
│
├── utils
│   ├── DateUtils.kt
│   └── TextUtils.kt
│
├── viewmodel
│   └── NewsViewModel.kt
│
├── MainActivity.kt
└── DetailsActivity.kt
```

## API Configuration

The application requires a News API key.

Create or open the `local.properties` file in the root project directory and add:

```properties
NEWS_API_KEY=YOUR_API_KEY
```

The API key is exposed to the Android application through `BuildConfig`.

Do not commit `local.properties` or your API key to GitHub.

## How to Run the Project

1. Clone the repository.
2. Open the project in Android Studio.
3. Add a valid News API key to `local.properties`.
4. Sync the project with Gradle files.
5. Start an Android emulator or connect a physical Android device.
6. Run the application.

## Error Handling

The application handles:

- Network connection failures.
- HTTP API errors.
- Empty API responses.
- Missing image URLs.
- Failed image requests.
- Missing article content.

A Retry button allows the user to request news again after a network failure.

## Future Improvements

- Add news categories.
- Add article search.
- Add swipe-to-refresh.
- Add offline caching using Room Database.
- Add pagination.
- Replace LiveData with StateFlow.
- Add dependency injection using Hilt.
- Add unit and UI tests.

## Author

Developed as an Android Development Minor Project.