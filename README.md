# Movie-App

## Context Of the Application:
This app is a demo movie application built to showcase my ability to design and develop a complete Android app using modern development practices.
Think of it like a mini Netflix-style app where you can:
1. Browse movies (title, poster, release date, rating).
2. Search movies by name instantly.
3. Tap a movie to see its full details.
4. Bookmark favourites (like adding to a “watchlist”).
5. View your bookmarks in a separate screen, even if you close and reopen the app.

## **Architecture(MVVM)**:
dev.prasad.movieapp
│
├── data_layer        # Retrofit API, Room database, repository implementation
├── domain_layer      # Entities, Repository interface, UseCases
├── presentation_layer# Jetpack Compose UI, ViewModels, UI State
└── di                # Hilt modules, dependency injection setup


