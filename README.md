# 🪙 RaDomTun (ระดมทุน)

**RaDomTun** is a modern fundraising and donation platform built with Kotlin and Jetpack Compose. The application allows users to discover various donation campaigns, contribute to meaningful causes, and personalize their donations with custom names and real-time tracking.

## 🛠 Tech Stack & Versions

- **Language:** Kotlin `2.1.0`
- **UI Framework:** Jetpack Compose (BOM `2024.09.00`)
- **Android Gradle Plugin (AGP):** `8.11.2`
- **Backend/Database:** Supabase
- **Build Tool:** Gradle Kotlin DSL (`build.gradle.kts`)

---

## 🚀 Getting Started

To get this project running on your local machine, follow these steps:

### 1. Environment Configuration (`local.properties`)

For security reasons, sensitive API keys and SDK paths are not tracked by Git. You must manually create a `local.properties` file in the **root directory** of the project.

1.  Create a file named `local.properties` in the project's root folder.
2.  Add the following required variables:

```properties
## Local Configuration - 

# Path to your Android SDK
sdk.dir=/path/to/your/android/sdk

# Supabase Configuration
SUPABASE_URL=YOUR_SUPABASE_PROJECT_URL
SUPABASE_KEY=YOUR_SUPABASE_ANON_KEY
