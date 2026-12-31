# 🛍️ Store App - MVI Compose Multiplatform Template ✨

A beautiful, modern E-Commerce application built with Compose Multiplatform featuring MVI architecture,
type-safe navigation, and dynamic theming. Explore products, manage favorites/wishlist, add items to cart,
and enjoy a seamless experience across Android, Desktop, iOS, and Web (`JS` / `WasmJs`) platforms powered by DummyJSON API.

[![Live Web Demo](https://img.shields.io/badge/Live_Demo-GitHub_Pages-0077B5?style=for-the-badge&logo=github&logoColor=white)](https://coding-meet.github.io/CMP-MVI-Template/)

<img width="1280" height="720" alt="07_grand_showcase" src="https://github.com/user-attachments/assets/0e3d97d9-7886-4f76-a533-192393113330" />

## ✨ Features

### 🎯 Core Features

- 📱 **Multiplatform**: Android, Desktop, iOS, and Web (`JS` & `WasmJs`) support with shared business logic and UI
- 🏗️ **MVI Architecture**: Clean, unidirectional data flow (Intent/Event -> ViewModel -> State & Effect)
- 🧭 **Type-Safe Navigation**: Kotlin Serialization-based routing with adaptive navigation (Bottom Bar & Navigation Rail)
- 🎨 **Material 3 Design**: Modern UI with dynamic theming and Material You integration
- 🌓 **Theme Management**: Dark / Light / System default modes + Android Dynamic Colors persisted via DataStore
- 💾 **Offline Support**: Room 3 Multiplatform (`androidx.room3`) with SQLite (Bundled Driver + WebWorker OPFS Driver on Web) for persistent favorites and shopping cart
- 🔄 **Reactive UI**: StateFlow and SharedFlow for real-time, responsive UI updates
- 👁️ **MultiPreview Support**: Comprehensive `@ComponentPreviews`, `@AllAdaptivePreviews`, and `@PhonePreview` annotations with custom `MyThemeWrapper`
- 🧪 **Unit & UI Testing**: Shared `commonTest` (UseCases, `ProductPagingSource`, ViewModels, Compose UI tests) and `jvmTest` (Room 3 in-memory DAOs)

### 🛍️ Product & E-Commerce Features

- 🔍 **Product Catalog**: AndroidX Paging 3 infinite scroll pagination
- 🔎 **Instant Search & Filters**: 350ms debounced live search, horizontal category pill filter, and dynamic sorting by Price (Low/High) & Rating
- 🛒 **Shopping Cart System**: Room DB persisted cart with real-time bottom nav badge, quantity controls, discount calculations, item deletion, and checkout simulation
- 👤 **User Authentication & Profile**: JWT token persistence via DataStore, 1-click demo login (`emilys`), detailed user profile view, and logout support
- ❤️ **Favorites / Wishlist**: Add/remove products from favorites with 1-click heart toggle
- 📊 **Rich Detailed View**: Multi-image carousel with thumbnails, adaptive 2-column layout on larger screens, specs, customer reviews, and direct "Add to Cart" action
- ✨ **Shimmer Loading**: Polished shimmer placeholder animations for smooth loading states

### 🎭 UI/UX Features

- 🌊 **Smooth Animations**: Animated transitions, bottom sheet modals, and micro-interactions
- 📱 **Adaptive UI**: Responsive layouts scaling seamlessly from phones to tablets and desktop screens
- 🌈 **Dynamic Colors**: Android 12+ Material You dynamic color extraction
- ⚡ **Performance**: Optimized with Coil3 image caching, Room query flows, and lazy composables

---

## Getting Started

### Installation 🛠️

1. Clone this repository:
   ```bash
   git clone https://github.com/Coding-Meet/CMP-MVI-Template.git
   ```
2. Open in the latest version of Android Studio or IntelliJ IDEA.
3. Build configuration with BuildConfig (via BuildKonfig):
   Create or update your `local.properties` file in the project root:
   ```properties
   Is_Debug_Build=true
   ```
   *(Note: The app is powered by the public [DummyJSON API](https://dummyjson.com/) — no external API key is required!)*

### Run the app on your device or emulator:

- **Android**: Run the `androidApp` module by selecting the `app` run configuration in Android Studio.
- **iOS**: Run the `iosApp` scheme in Xcode or via Android Studio's Kotlin Multiplatform plugin.
- **Desktop**: Run the Gradle task:
  ```bash
  ./gradlew :desktopApp:run
  ```
- **Web (WasmJs / JS)**: Run the Gradle task:
  ```bash
  ./gradlew :webApp:wasmJsBrowserDevelopmentRun
  # or for JS:
  ./gradlew :webApp:jsBrowserDevelopmentRun
  ```

---

## Screenshots 💻

### 📱 Android (Google Pixel 9)

<details open>
<summary><b>🌙 Dark Mode (12 Screens — Click to collapse)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/android/dark/01_products_catalog.png" alt="Products Catalog" width="220" /></td>
    <td align="center"><b>02. Shimmer Loading</b><br><img src="image/android/dark/02_products_shimmer.png" alt="Shimmer Loading" width="220" /></td>
    <td align="center"><b>03. Live Search & Filters</b><br><img src="image/android/dark/03_products_search.png" alt="Search & Filters" width="220" /></td>
    <td align="center"><b>04. Sort Bottom Sheet</b><br><img src="image/android/dark/04_product_sort_sheet.png" alt="Sort Sheet" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. Product Details</b><br><img src="image/android/dark/05_product_details.png" alt="Product Details" width="220" /></td>
    <td align="center"><b>06. Shopping Cart</b><br><img src="image/android/dark/06_cart_items.png" alt="Shopping Cart" width="220" /></td>
    <td align="center"><b>07. Checkout Dialog</b><br><img src="image/android/dark/07_checkout_success_dialog.png" alt="Checkout Dialog" width="220" /></td>
    <td align="center"><b>08. Favorites / Wishlist</b><br><img src="image/android/dark/08_favorites_list.png" alt="Favorites" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>09. User Profile (Auth)</b><br><img src="image/android/dark/09_profile_logged_in.png" alt="User Profile" width="220" /></td>
    <td align="center"><b>10. Settings Screen</b><br><img src="image/android/dark/10_settings_screen.png" alt="Settings" width="220" /></td>
    <td align="center"><b>11. Theme Selection</b><br><img src="image/android/dark/11_theme_selection_dialog.png" alt="Theme Selection" width="220" /></td>
    <td align="center"><b>12. Onboarding</b><br><img src="image/android/dark/12_onboarding_screen.png" alt="Onboarding" width="220" /></td>
  </tr>
</table>

</details>

<details>
<summary><b>☀️ Light Mode (12 Screens — Click to expand)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/android/light/01_products_catalog.png" alt="Products Catalog" width="220" /></td>
    <td align="center"><b>02. Shimmer Loading</b><br><img src="image/android/light/02_products_shimmer.png" alt="Shimmer Loading" width="220" /></td>
    <td align="center"><b>03. Live Search & Filters</b><br><img src="image/android/light/03_products_search.png" alt="Search & Filters" width="220" /></td>
    <td align="center"><b>04. Sort Bottom Sheet</b><br><img src="image/android/light/04_product_sort_sheet.png" alt="Sort Sheet" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. Product Details</b><br><img src="image/android/light/05_product_details.png" alt="Product Details" width="220" /></td>
    <td align="center"><b>06. Shopping Cart</b><br><img src="image/android/light/06_cart_items.png" alt="Shopping Cart" width="220" /></td>
    <td align="center"><b>07. Checkout Dialog</b><br><img src="image/android/light/07_checkout_success_dialog.png" alt="Checkout Dialog" width="220" /></td>
    <td align="center"><b>08. Favorites / Wishlist</b><br><img src="image/android/light/08_favorites_list.png" alt="Favorites" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>09. User Profile (Auth)</b><br><img src="image/android/light/09_profile_logged_in.png" alt="User Profile" width="220" /></td>
    <td align="center"><b>10. Settings Screen</b><br><img src="image/android/light/10_settings_screen.png" alt="Settings" width="220" /></td>
    <td align="center"><b>11. Theme Selection</b><br><img src="image/android/light/11_theme_selection_dialog.png" alt="Theme Selection" width="220" /></td>
    <td align="center"><b>12. Onboarding</b><br><img src="image/android/light/12_onboarding_screen.png" alt="Onboarding" width="220" /></td>
  </tr>
</table>

</details>

<br>

### 🍎 iOS (Apple iPhone 16 Pro)

<details open>
<summary><b>🌙 Dark Mode (12 Screens — Click to collapse)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/ios/dark/01_products_catalog.png" alt="Products Catalog" width="220" /></td>
    <td align="center"><b>02. Shimmer Loading</b><br><img src="image/ios/dark/02_products_shimmer.png" alt="Shimmer Loading" width="220" /></td>
    <td align="center"><b>03. Live Search & Filters</b><br><img src="image/ios/dark/03_products_search.png" alt="Search & Filters" width="220" /></td>
    <td align="center"><b>04. Sort Bottom Sheet</b><br><img src="image/ios/dark/04_product_sort_sheet.png" alt="Sort Sheet" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. Product Details</b><br><img src="image/ios/dark/05_product_details.png" alt="Product Details" width="220" /></td>
    <td align="center"><b>06. Shopping Cart</b><br><img src="image/ios/dark/06_cart_items.png" alt="Shopping Cart" width="220" /></td>
    <td align="center"><b>07. Checkout Dialog</b><br><img src="image/ios/dark/07_checkout_success_dialog.png" alt="Checkout Dialog" width="220" /></td>
    <td align="center"><b>08. Favorites / Wishlist</b><br><img src="image/ios/dark/08_favorites_list.png" alt="Favorites" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>09. User Profile (Auth)</b><br><img src="image/ios/dark/09_profile_logged_in.png" alt="User Profile" width="220" /></td>
    <td align="center"><b>10. Settings Screen</b><br><img src="image/ios/dark/10_settings_screen.png" alt="Settings" width="220" /></td>
    <td align="center"><b>11. Theme Selection</b><br><img src="image/ios/dark/11_theme_selection_dialog.png" alt="Theme Selection" width="220" /></td>
    <td align="center"><b>12. Onboarding</b><br><img src="image/ios/dark/12_onboarding_screen.png" alt="Onboarding" width="220" /></td>
  </tr>
</table>

</details>

<details>
<summary><b>☀️ Light Mode (12 Screens — Click to expand)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/ios/light/01_products_catalog.png" alt="Products Catalog" width="220" /></td>
    <td align="center"><b>02. Shimmer Loading</b><br><img src="image/ios/light/02_products_shimmer.png" alt="Shimmer Loading" width="220" /></td>
    <td align="center"><b>03. Live Search & Filters</b><br><img src="image/ios/light/03_products_search.png" alt="Search & Filters" width="220" /></td>
    <td align="center"><b>04. Sort Bottom Sheet</b><br><img src="image/ios/light/04_product_sort_sheet.png" alt="Sort Sheet" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. Product Details</b><br><img src="image/ios/light/05_product_details.png" alt="Product Details" width="220" /></td>
    <td align="center"><b>06. Shopping Cart</b><br><img src="image/ios/light/06_cart_items.png" alt="Shopping Cart" width="220" /></td>
    <td align="center"><b>07. Checkout Dialog</b><br><img src="image/ios/light/07_checkout_success_dialog.png" alt="Checkout Dialog" width="220" /></td>
    <td align="center"><b>08. Favorites / Wishlist</b><br><img src="image/ios/light/08_favorites_list.png" alt="Favorites" width="220" /></td>
  </tr>
  <tr>
    <td align="center"><b>09. User Profile (Auth)</b><br><img src="image/ios/light/09_profile_logged_in.png" alt="User Profile" width="220" /></td>
    <td align="center"><b>10. Settings Screen</b><br><img src="image/ios/light/10_settings_screen.png" alt="Settings" width="220" /></td>
    <td align="center"><b>11. Theme Selection</b><br><img src="image/ios/light/11_theme_selection_dialog.png" alt="Theme Selection" width="220" /></td>
    <td align="center"><b>12. Onboarding</b><br><img src="image/ios/light/12_onboarding_screen.png" alt="Onboarding" width="220" /></td>
  </tr>
</table>

</details>

<br>

### 🖥️ Desktop (macOS Large Window Two-Pane Layout)

<details open>
<summary><b>🌙 Dark Mode (7 Screens — Click to collapse)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/mac/dark/01_desktop_products_catalog.png" alt="Products Catalog" /></td>
    <td align="center"><b>02. Product Details</b><br><img src="image/mac/dark/02_desktop_product_details.png" alt="Product Details" /></td>
  </tr>
  <tr>
    <td align="center"><b>03. Shopping Cart Summary</b><br><img src="image/mac/dark/03_desktop_cart_summary.png" alt="Shopping Cart Summary" /></td>
    <td align="center"><b>04. Favorites Wishlist</b><br><img src="image/mac/dark/04_desktop_favorites_list.png" alt="Favorites Wishlist" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. User Profile</b><br><img src="image/mac/dark/05_desktop_profile_screen.png" alt="User Profile" /></td>
    <td align="center"><b>06. Settings Screen</b><br><img src="image/mac/dark/06_desktop_settings_screen.png" alt="Settings Screen" /></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><b>07. Theme Selection Dialog</b><br><img src="image/mac/dark/07_desktop_theme_dialog.png" alt="Theme Selection Dialog" width="600" /></td>
  </tr>
</table>

</details>

<details>
<summary><b>☀️ Light Mode (7 Screens — Click to expand)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/mac/light/01_desktop_products_catalog.png" alt="Products Catalog" /></td>
    <td align="center"><b>02. Product Details</b><br><img src="image/mac/light/02_desktop_product_details.png" alt="Product Details" /></td>
  </tr>
  <tr>
    <td align="center"><b>03. Shopping Cart Summary</b><br><img src="image/mac/light/03_desktop_cart_summary.png" alt="Shopping Cart Summary" /></td>
    <td align="center"><b>04. Favorites Wishlist</b><br><img src="image/mac/light/04_desktop_favorites_list.png" alt="Favorites Wishlist" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. User Profile</b><br><img src="image/mac/light/05_desktop_profile_screen.png" alt="User Profile" /></td>
    <td align="center"><b>06. Settings Screen</b><br><img src="image/mac/light/06_desktop_settings_screen.png" alt="Settings Screen" /></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><b>07. Theme Selection Dialog</b><br><img src="image/mac/light/07_desktop_theme_dialog.png" alt="Theme Selection Dialog" width="600" /></td>
  </tr>
</table>

</details>

<br>

### 🌐 Web (Google Chrome Browser Frame)

<details open>
<summary><b>🌙 Dark Mode (7 Screens — Click to collapse)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/web/dark/01_web_products_catalog.png" alt="Web Products Catalog" /></td>
    <td align="center"><b>02. Product Details</b><br><img src="image/web/dark/02_web_product_details.png" alt="Web Product Details" /></td>
  </tr>
  <tr>
    <td align="center"><b>03. Shopping Cart Summary</b><br><img src="image/web/dark/03_web_cart_summary.png" alt="Web Shopping Cart" /></td>
    <td align="center"><b>04. Favorites Wishlist</b><br><img src="image/web/dark/04_web_favorites_list.png" alt="Web Favorites" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. User Profile</b><br><img src="image/web/dark/05_web_profile_screen.png" alt="Web User Profile" /></td>
    <td align="center"><b>06. Settings Screen</b><br><img src="image/web/dark/06_web_settings_screen.png" alt="Web Settings" /></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><b>07. Theme Selection Dialog</b><br><img src="image/web/dark/07_web_theme_dialog.png" alt="Web Theme Dialog" width="600" /></td>
  </tr>
</table>

</details>

<details>
<summary><b>☀️ Light Mode (7 Screens — Click to expand)</b></summary>
<br>

<table>
  <tr>
    <td align="center"><b>01. Products Catalog</b><br><img src="image/web/light/01_web_products_catalog.png" alt="Web Products Catalog" /></td>
    <td align="center"><b>02. Product Details</b><br><img src="image/web/light/02_web_product_details.png" alt="Web Product Details" /></td>
  </tr>
  <tr>
    <td align="center"><b>03. Shopping Cart Summary</b><br><img src="image/web/light/03_web_cart_summary.png" alt="Web Shopping Cart" /></td>
    <td align="center"><b>04. Favorites Wishlist</b><br><img src="image/web/light/04_web_favorites_list.png" alt="Web Favorites" /></td>
  </tr>
  <tr>
    <td align="center"><b>05. User Profile</b><br><img src="image/web/light/05_web_profile_screen.png" alt="Web User Profile" /></td>
    <td align="center"><b>06. Settings Screen</b><br><img src="image/web/light/06_web_settings_screen.png" alt="Web Settings" /></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><b>07. Theme Selection Dialog</b><br><img src="image/web/light/07_web_theme_dialog.png" alt="Web Theme Dialog" width="600" /></td>
  </tr>
</table>

</details>

---

## 🏗️ Architecture

### Clean Architecture + MVI Pattern

```
📱 Presentation Layer (UI)
├── 🎭 Compose Screens (Declarative UI)
├── 🧠 ViewModels (MVI State & Effect Emitters)
└── 📊 State Management (StateFlow & SharedFlow)

💼 Domain Layer (Business Logic)  
├── 📋 Use Cases (Single-responsibility business rules)
├── 🏪 Repository Interfaces (Domain contracts)
└── 📦 Domain Models (Pure Kotlin entities)

💾 Data Layer (Data Sources)
├── 🌐 Remote (Ktor + DummyJSON API)
├── 💿 Local (Room Database + Preferences DataStore)  
└── 🔄 Repository Implementation (Data orchestration & mapping)
```

### Tech Stack

- 🎯 **UI**: Compose Multiplatform + Material 3 + Adaptive Layouts
- 🏗️ **Architecture**: MVI (Model-View-Intent) + Clean Architecture + Domain Use Cases
- 🧭 **Navigation**: Jetpack Compose Navigation + Type-safe Serialization Routes
- 📄 **Pagination**: AndroidX Paging 3
- 🌐 **Networking**: Ktor Client (OkHttp / Darwin / JS) + kotlinx.serialization
- 💾 **Database**: Room 3 (`androidx.room3` 3.0.3) + SQLite Bundled Driver & `WebWorkerSQLiteDriver` (OPFS)
- 🎨 **Theming & Preferences**: androidx.datastore 1.3.0 (Preferences DataStore + `WebLocalStorage`)
- 🔧 **Dependency Injection**: Koin Multiplatform
- 🖼️ **Image Loading**: Coil3 (Async Image Loading & Memory Caching)

---

## 📁 Project Structure

```
CMP-MVI-Template/
├── shared/                                 # ✅ KMP library — shared code for all platforms
│   ├── build.gradle.kts                    # ➕ Gradle config (com.android.kotlin.multiplatform.library)
│   ├── setting.preferences_pb              # 📦 Proto DataStore schema for user settings
│   ├── sqlite-web-worker/                  # 🌐 Local NPM package for Room 3 WebWorker SQLite WASM + OPFS
│   │
│   └── src/
│       ├── androidMain/                    # 🤖 Android-specific implementations (Toast, SQLite Driver, Engine)
│       ├── iosMain/                        # 🍎 iOS-specific code (Darwin HTTP Engine, MainViewController)
│       ├── jvmMain/                        # 🖥 Desktop-specific implementations (JVM Engine, Toast)
│       ├── webMain/                        # 🌐 Web (JS & WasmJs) implementations (WebLocalStorage, WebWorkerSQLiteDriver, Ktor JS)
│       │
│       ├── commonMain/                     # 🔁 Shared code between all platforms
│       │   ├── composeResources/           # 🎨 Compose Multiplatform resources (drawables, strings)
│       │   └── kotlin/com/example/cmp_mvi_template/
│       │       ├── app/                    # 🌐 Root app navigation, AppScaffold, AppViewModel
│       │       ├── di/                     # 🧩 Dependency Injection modules (AppModule, CoreModule, initKoin)
│       │       ├── core/                   # 📚 Core reusable utilities, domain errors, networking, local DB
│       │       │   ├── data/               # 🗃️ Local database, DataStore, Ktor client factory
│       │       │   ├── domain/             # 📦 Base models, ResultWrapper, DataError
│       │       │   ├── platform/           # 🌍 Expect/actual platform bridges (Database, Toast, DataStore)
│       │       │   └── utility/            # 🔧 WindowSize, AppLogger, UiText, StateController
│       │       ├── ui/                     # 🧱 Reusable UI components, themes, and dialogs
│       │       │   ├── component/          # 🧩 15+ Material3 custom components (Buttons, TopAppBar, etc.)
│       │       │   ├── dialog/             # 💬 ToastPopup, LoadingDialog
│       │       │   ├── layout/             # 📐 ErrorMessageLayout
│       │       │   ├── navigation/         # 🧭 AdaptiveNavigation, BottomNavigationBar, Destinations
│       │       │   └── theme/              # 🎨 Material3 Theme, Dimens, and MultiPreview Annotations
│       │       └── feature/                # 🌟 Feature modules (Clean Architecture + MVI per feature)
│       │           ├── product/            # 🛍️ Catalog, Search, Categories, Sort, Details, Favorites
│       │           ├── cart/               # 🛒 Room-backed Shopping Cart & Checkout
│       │           ├── auth/               # 👤 User Authentication & Profile (DataStore JWT token)
│       │           ├── onboarding/         # 🚀 First-launch Onboarding Pager
│       │           ├── splash/             # ⏳ App Splash Flow & Initial Route Resolution
│       │           ├── setting/            # ⚙️ Theme Selection & Dynamic Colors
│       │           └── sample_example/     # 🧪 Reference MVI feature template
│       │
│       ├── commonTest/                     # 🧪 Shared unit & Compose UI tests
│       └── jvmTest/                        # 🧪 Room 3 in-memory DAO tests
│
├── androidApp/                             # 🤖 Android entry point module
│   ├── build.gradle.kts                    # ➕ Gradle config (com.android.application)
│   └── src/main/kotlin/                    # 🚀 MainActivity & MyApplication (Koin setup)
│
├── desktopApp/                             # 🖥 Desktop entry point module
│   ├── build.gradle.kts                    # ➕ Gradle config (Compose Desktop application)
│   └── src/desktopMain/kotlin/             # 💻 Desktop launcher (main.kt)
│
├── webApp/                                 # 🌐 Web entry point module (JS & WasmJs)
│   ├── build.gradle.kts                    # ➕ Gradle config (browser targets)
│   ├── webpack.config.d/                   # ⚙️ COOP/COEP headers for SQLite OPFS
│   └── src/webMain/                        # 🚀 Web launcher, index.html & styles.css
│
└── iosApp/                                 # 🍎 iOS Xcode project entry point
```

---

## 📁 Detailed Project Structure

```
└── CMP-MVI-Template/
├── androidApp/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── kotlin/com/example/cmp_mvi_template/
│           ├── MyApplication.kt
│           └── MainActivity.kt
├── desktopApp/
│   ├── build.gradle.kts
│   └── src/desktopMain/kotlin/com/example/cmp_mvi_template/
│       └── main.kt
├── shared/
│   ├── build.gradle.kts
│   └── src/
│       ├── androidMain/kotlin/com/example/cmp_mvi_template/core/platform/
│       │   ├── theme/PlatformTheme.android.kt
│       │   ├── datastore/createDataStore.android.kt
│       │   ├── toast/AndroidToastManager.kt
│       │   ├── http_engine/GetHttpClientEngine.android.kt
│       │   └── database/getDatabaseBuilder.android.kt
│       ├── commonMain/
│       │   ├── composeResources/
│       │   │   ├── drawable/
│       │   │   └── values/strings.xml
│       │   └── kotlin/com/example/cmp_mvi_template/
│       │       ├── app/
│       │       │   ├── presentation/
│       │       │   │   ├── App.kt
│       │       │   │   ├── AppThemeState.kt
│       │       │   │   └── AppViewModel.kt
│       │       │   └── di/AppModule.kt
│       │       ├── di/
│       │       │   ├── initKoin.kt
│       │       │   └── CoreModule.kt
│       │       ├── core/
│       │       │   ├── data/
│       │       │   │   ├── datastore/
│       │       │   │   │   ├── ThemeMode.kt
│       │       │   │   │   ├── ThemePreferences.kt
│       │       │   │   │   └── onboarding/OnboardingPreferences.kt
│       │       │   │   ├── local/
│       │       │   │   │   ├── AppDatabase.kt
│       │       │   │   │   ├── AppDatabaseConstructor.kt
│       │       │   │   │   └── dao/
│       │       │   │   │       ├── ProductDao.kt
│       │       │   │   │       └── CartDao.kt
│       │       │   │   └── network/
│       │       │   │       ├── HttpClientFactory.kt
│       │       │   │       └── NetworkExtensions.kt
│       │       │   ├── domain/
│       │       │   │   ├── DataError.kt
│       │       │   │   ├── DataErrorToUiTextExtension.kt
│       │       │   │   ├── Error.kt
│       │       │   │   └── ResultWrapper.kt
│       │       │   ├── platform/
│       │       │   │   ├── database/getDatabaseBuilder.kt
│       │       │   │   ├── datastore/AppSettings.kt
│       │       │   │   ├── datastore/createDataStore.kt
│       │       │   │   ├── http_engine/GetHttpClientEngine.kt
│       │       │   │   ├── theme/PlatformTheme.kt
│       │       │   │   └── toast/
│       │       │   │       ├── ToastDuration.kt
│       │       │   │       ├── ToastManager.kt
│       │       │   │       └── ToastManagerFactory.kt
│       │       │   └── utility/
│       │       │       ├── AppLogger.kt
│       │       │       ├── ComposableExtensions.kt
│       │       │       ├── IconResource.kt
│       │       │       ├── StateController.kt
│       │       │       ├── UiText.kt
│       │       │       └── WindowSize.kt
│       │       ├── ui/
│       │       │   ├── component/
│       │       │   │   ├── badges/Badges.kt
│       │       │   │   ├── bottom_app_bar/BottomAppBar.kt
│       │       │   │   ├── button/Button.kt
│       │       │   │   ├── checkbox/Checkbox.kt
│       │       │   │   ├── divider/Divider.kt
│       │       │   │   ├── fab/Fab.kt
│       │       │   │   ├── icon_button/IconButton.kt
│       │       │   │   ├── navigation_bar/NavigationBar.kt
│       │       │   │   ├── progress_indicator/ProgressIndicators.kt
│       │       │   │   ├── radio_button/RadioButton.kt
│       │       │   │   ├── segmented_button/SegmentedButton.kt
│       │       │   │   ├── slider/Slider.kt
│       │       │   │   ├── switch_custom/Switch.kt
│       │       │   │   ├── text/Text.kt
│       │       │   │   └── top_app_bar/TopAppBar.kt
│       │       │   ├── dialog/
│       │       │   │   ├── LoadingDialog.kt
│       │       │   │   └── ToastPopup.kt
│       │       │   ├── layout/ErrorMessageLayout.kt
│       │       │   ├── navigation/
│       │       │   │   ├── AdaptiveNavigation.kt
│       │       │   │   ├── AppDestination.kt
│       │       │   │   ├── NavigationExtensions.kt
│       │       │   │   └── bottom_navigation_bar/
│       │       │   │       ├── BottomNavigationBar.kt
│       │       │   │       └── NavigationItem.kt
│       │       │   └── theme/
│       │       │       ├── AnnotationPreview.kt
│       │       │       ├── Color.kt
│       │       │       ├── Dimens.kt
│       │       │       ├── Theme.kt
│       │       │       └── Type.kt
│       │       └── feature/
│       │           ├── product/
│       │           │   ├── di/ProductModule.kt
│       │           │   ├── data/
│       │           │   │   ├── mapper/toDomain.kt
│       │           │   │   ├── remote/
│       │           │   │   │   ├── api/
│       │           │   │   │   │   ├── ProductApiService.kt
│       │           │   │   │   │   └── ProductApiServiceImpl.kt
│       │           │   │   │   └── dto/ProductDto.kt
│       │           │   │   └── repository/ProductRepositoryImpl.kt
│       │           │   ├── domain/
│       │           │   │   ├── entity/
│       │           │   │   │   ├── Product.kt
│       │           │   │   │   └── ProductEntity.kt
│       │           │   │   ├── repository/ProductRepository.kt
│       │           │   │   └── usecase/
│       │           │   │       ├── CheckIfProductFavoriteUseCase.kt
│       │           │   │       ├── GetCategoriesUseCase.kt
│       │           │   │       ├── GetFavoriteProductsUseCase.kt
│       │           │   │       ├── GetProductDetailsUseCase.kt
│       │           │   │       ├── GetProductListUseCase.kt
│       │           │   │       └── ToggleFavoriteProductUseCase.kt
│       │           │   └── presentation/
│       │           │       ├── component/
│       │           │       │   ├── ProductCard.kt
│       │           │       │   └── ShimmerEffect.kt
│       │           │       ├── product_list/
│       │           │       │   ├── component/
│       │           │       │   │   ├── CategoryChipsRow.kt
│       │           │       │   │   ├── ProductListGrid.kt
│       │           │       │   │   └── SortBottomSheet.kt
│       │           │       │   ├── paging/
│       │           │       │   │   └── ProductPagingSource.kt
│       │           │       │   └── screen/
│       │           │       │       ├── ProductListEffect.kt
│       │           │       │       ├── ProductListEvent.kt
│       │           │       │       ├── ProductListScreen.kt
│       │           │       │       ├── ProductListState.kt
│       │           │       │       └── ProductListViewModel.kt
│       │           │       ├── product_details/
│       │           │       │   ├── component/
│       │           │       │   │   ├── ProductDetailsContent.kt
│       │           │       │   │   ├── ProductImageCarousel.kt
│       │           │       │   │   ├── ProductInfoSection.kt
│       │           │       │   │   ├── ProductReviewsSection.kt
│       │           │       │   │   └── ProductSpecsSection.kt
│       │           │       │   └── screen/
│       │           │       │       ├── ProductDetailsEffect.kt
│       │           │       │       ├── ProductDetailsEvent.kt
│       │           │       │       ├── ProductDetailsScreen.kt
│       │           │       │       ├── ProductDetailsState.kt
│       │           │       │       └── ProductDetailsViewModel.kt
│       │           │       └── favorites/
│       │           │           ├── component/
│       │           │           │   ├── EmptyFavoritesScreen.kt
│       │           │           │   └── FavoritesGrid.kt
│       │           │           └── screen/
│       │           │               ├── FavoritesEffect.kt
│       │           │               ├── FavoritesEvent.kt
│       │           │               ├── FavoritesScreen.kt
│       │           │               ├── FavoritesState.kt
│       │           │               └── FavoritesViewModel.kt
│       │           ├── cart/
│       │           │   ├── di/CartModule.kt
│       │           │   ├── data/
│       │           │   │   ├── mapper/toDomain.kt
│       │           │   │   └── repository/CartRepositoryImpl.kt
│       │           │   ├── domain/
│       │           │   │   ├── entity/
│       │           │   │   │   ├── CartItem.kt
│       │           │   │   │   └── CartItemEntity.kt
│       │           │   │   ├── repository/CartRepository.kt
│       │           │   │   └── usecase/
│       │           │   │       ├── AddToCartUseCase.kt
│       │           │   │       ├── ClearCartUseCase.kt
│       │           │   │       ├── GetCartCountUseCase.kt
│       │           │   │       ├── GetCartItemsUseCase.kt
│       │           │   │       ├── RemoveFromCartUseCase.kt
│       │           │   │       └── UpdateCartQuantityUseCase.kt
│       │           │   └── presentation/
│       │           │       ├── component/
│       │           │       │   ├── CartItemCard.kt
│       │           │       │   ├── CartSummaryCard.kt
│       │           │       │   ├── CheckoutSuccessDialog.kt
│       │           │       │   └── EmptyCartScreen.kt
│       │           │       └── screen/
│       │           │           ├── CartEffect.kt
│       │           │           ├── CartEvent.kt
│       │           │           ├── CartScreen.kt
│       │           │           ├── CartState.kt
│       │           │           └── CartViewModel.kt
│       │           ├── auth/
│       │           │   ├── di/AuthModule.kt
│       │           │   ├── data/
│       │           │   │   ├── datastore/AuthPreferences.kt
│       │           │   │   ├── mapper/toDomain.kt
│       │           │   │   ├── remote/
│       │           │   │   │   ├── api/
│       │           │   │   │   │   ├── AuthApiService.kt
│       │           │   │   │   │   └── AuthApiServiceImpl.kt
│       │           │   │   │   └── dto/AuthDto.kt
│       │           │   │   └── repository/AuthRepositoryImpl.kt
│       │           │   ├── domain/
│       │           │   │   ├── entity/AuthUser.kt
│       │           │   │   ├── repository/AuthRepository.kt
│       │           │   │   └── usecase/
│       │           │   │       ├── GetAuthStateUseCase.kt
│       │           │   │       ├── LoginUseCase.kt
│       │           │   │       └── LogoutUseCase.kt
│       │           │   └── presentation/screen/
│       │           │       ├── AuthEffect.kt
│       │           │       ├── AuthEvent.kt
│       │           │       ├── AuthState.kt
│       │           │       ├── AuthViewModel.kt
│       │           │       └── ProfileScreen.kt
│       │           ├── onboarding/
│       │           │   ├── di/OnboardingModule.kt
│       │           │   └── presentation/
│       │           │       ├── model/OnboardingPage.kt
│       │           │       ├── component/
│       │           │       │   ├── OnboardingPageContent.kt
│       │           │       │   └── OnboardingPageIndicator.kt
│       │           │       └── screen/
│       │           │           ├── OnboardingEffect.kt
│       │           │           ├── OnboardingEvent.kt
│       │           │           ├── OnboardingScreen.kt
│       │           │           ├── OnboardingState.kt
│       │           │           └── OnboardingViewModel.kt
│       │           ├── splash/
│       │           │   ├── di/SplashModule.kt
│       │           │   └── presentation/screen/
│       │           │       ├── SplashEffect.kt
│       │           │       ├── SplashScreen.kt
│       │           │       └── SplashViewModel.kt
│       │           ├── setting/
│       │           │   ├── di/SettingModule.kt
│       │           │   └── presentation/
│       │           │       ├── component/
│       │           │       │   ├── DynamicThemeToggleAndroidOnly.kt
│       │           │       │   ├── ThemePreview.kt
│       │           │       │   ├── ThemeSelectionDialog.kt
│       │           │       │   └── ThemeSelectionRow.kt
│       │           │       └── screen/
│       │           │           ├── SettingEffect.kt
│       │           │           ├── SettingEvent.kt
│       │           │           ├── SettingScreen.kt
│       │           │           ├── SettingState.kt
│       │           │           └── SettingViewModel.kt
│       │           └── sample_example/
│       │               ├── di/SampleExampleModule.kt
│       │               └── presentation/screen/
│       │                   ├── SampleEffect.kt
│       │                   ├── SampleEvent.kt
│       │                   ├── SampleExampleScreen.kt
│       │                   ├── SampleExampleViewModel.kt
│       │                   └── SampleState.kt
│       ├── desktopMain/kotlin/com/example/cmp_mvi_template/core/platform/
│       │   ├── database/getDatabaseBuilder.desktop.kt
│       │   ├── datastore/createDataStore.desktop.kt
│       │   ├── http_engine/GetHttpClientEngine.desktop.kt
│       │   ├── theme/PlatformTheme.desktop.kt
│       │   └── toast/
│       │       ├── DesktopToastManager.kt
│       │       ├── RoundedPanel.kt
│       │       └── ToastManager.desktop.kt
│       ├── iosMain/kotlin/com/example/cmp_mvi_template/
│       │   ├── MainViewController.kt
│       │   └── core/platform/
│       │       ├── database/getDatabaseBuilder.ios.kt
│       │       ├── datastore/createDataStore.ios.kt
│       │       ├── http_engine/GetHttpClientEngine.ios.kt
│       │       ├── theme/PlatformTheme.ios.kt
│       │       └── toast/
│       │           ├── IosToastManager.kt
│       │           └── ToastManager.ios.kt
│       ├── webMain/kotlin/com/example/cmp_mvi_template/core/platform/
│       │   ├── database/getDatabaseBuilder.web.kt
│       │   ├── datastore/createDataStore.web.kt
│       │   ├── http_engine/GetHttpClientEngine.web.kt
│       │   ├── theme/PlatformTheme.web.kt
│       │   └── toast/ToastManager.web.kt
│       ├── commonTest/kotlin/com/example/cmp_mvi_template/
│       │   ├── ComposeAppCommonTest.kt
│       │   ├── fakes/
│       │   │   ├── FakeAuthRepository.kt
│       │   │   ├── FakeCartRepository.kt
│       │   │   ├── FakeProductRepository.kt
│       │   │   └── InMemoryPreferencesDataStore.kt
│       │   └── feature/
│       │       ├── auth/
│       │       │   ├── domain/usecase/AuthUseCasesTest.kt
│       │       │   └── presentation/screen/AuthViewModelTest.kt
│       │       ├── cart/
│       │       │   ├── data/repository/CartRepositoryImplTest.kt
│       │       │   ├── domain/usecase/CartUseCasesTest.kt
│       │       │   └── presentation/
│       │       │       ├── component/
│       │       │       │   ├── CartItemCardTest.kt
│       │       │       │   ├── CartSummaryCardTest.kt
│       │       │       │   ├── CheckoutSuccessDialogTest.kt
│       │       │       │   └── EmptyCartScreenTest.kt
│       │       │       └── screen/CartViewModelTest.kt
│       │       ├── onboarding/presentation/screen/OnboardingViewModelTest.kt
│       │       ├── product/
│       │       │   ├── domain/usecase/ProductUseCasesTest.kt
│       │       │   └── presentation/
│       │       │       ├── component/ProductCardTest.kt
│       │       │       ├── favorites/screen/FavoritesViewModelTest.kt
│       │       │       ├── product_details/
│       │       │       │   ├── component/
│       │       │       │   │   ├── ProductInfoSectionTest.kt
│       │       │       │   │   ├── ProductReviewsSectionTest.kt
│       │       │       │   │   └── ProductSpecsSectionTest.kt
│       │       │       │   └── screen/ProductDetailsViewModelTest.kt
│       │       │       └── product_list/
│       │       │           ├── component/
│       │       │           │   ├── CategoryChipsRowTest.kt
│       │       │           │   └── SortOptionsContentTest.kt
│       │       │           ├── paging/ProductPagingSourceTest.kt
│       │       │           └── screen/ProductListViewModelTest.kt
│       │       ├── setting/presentation/screen/SettingViewModelTest.kt
│       │       └── splash/presentation/screen/SplashViewModelTest.kt
│       └── jvmTest/kotlin/com/example/cmp_mvi_template/
│           └── core/data/local/dao/
│               ├── CartDaoTest.kt
│               └── ProductDaoTest.kt
```

---

## 🎯 Next Goals

Here are realistic, upcoming enhancements and engineering improvements planned for this template:

- 🏷️ **Koin Annotations / Compiler Plugin**
  - Adopt Koin Annotations (`@Single`, `@Factory`, `@KoinViewModel`) to reduce manual DI module boilerplate.

---

## Contributing 🤝

Feel free to contribute to this project by submitting issues, feature suggestions, or pull requests. Your contributions are always welcome! 🙌

## ❤ Show your support

Give a ⭐️ if this project helped you!

<a href="https://www.buymeacoffee.com/codingmeet" target="_blank">
<img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy Me A Coffee" width="160">
</a>

Your generosity is greatly appreciated! Thank you for supporting this project.

## Connect with me

[![](https://img.shields.io/badge/Youtube-red?style=for-the-badge&logo=youtube&logoColor=white)](https://youtube.com/@CodingMeet26?si=FuKwU-aBaf_5kukR)
[![](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/coding-meet-a74933273/)
[![](https://img.shields.io/badge/Twitter-1DA1F2?style=for-the-badge&logo=twitter&logoColor=white)](https://twitter.com/CodingMeet)

## Author

**Meet**
