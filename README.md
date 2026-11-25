# Product Catalog (Android)

An Android app that shows products from an external API, with search, category filters, sorting and a detail screen. Built with Kotlin, Jetpack Compose and Clean Architecture.

**Demo video (60 sec):** [add link]
**APK:** [add GitHub Release link]

| Product list | Search | Product details |
|---|---|---|
| ![list](screenshots/list.png) | ![search](screenshots/search.png) | ![detail](screenshots/detail.png) |

## Features

- Product grid with images, price, discount badge and rating
- Search (debounced, runs on the server)
- Filter by category, sort by price or rating
- Detail screen with image gallery, description, tags and reviews
- Loading, empty and error states, with a Retry button

## Tech stack

Kotlin, Jetpack Compose (Material 3), Navigation Compose, Hilt, Retrofit, OkHttp, kotlinx.serialization, Coil, Coroutines and Flow.

Data comes from the free [DummyJSON](https://dummyjson.com/docs/products) API.

## Architecture

```
presentation/   Compose screens, ViewModels, navigation
domain/         Models, repository interface, use cases (plain Kotlin)
data/           Retrofit API, DTOs, mappers, repository implementation
di/             Hilt modules
```

