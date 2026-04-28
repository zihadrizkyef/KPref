# KPref - Kotlin SharedPreferences Property Delegate

KPref is a lightweight Kotlin library for Android that simplifies `SharedPreferences` usage through property delegates. It provides a type-safe and clean way to manage app preferences with built-in support for primitive types and object serialization using Gson.

## Features

- ✅ **Property Delegates**: Access SharedPreferences as if they were simple variables using the `by` keyword.
- ✅ **Type Safe**: Supports primitive types (Int, Long, Float, Boolean) and Strings.
- ✅ **Gson Support**: Automatically serializes and deserializes complex objects (including nullable types).
- ✅ **Customizable**: Easily configure file names, write modes (APPLY/COMMIT), and custom Gson instances.
- ✅ **Clean Syntax**: Eliminates boilerplate code for getting and setting preferences.

## Setup

Initialize `KPrefConfig` in your `Application` class:

```kotlin
class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Standard initialization
        KPrefConfig.init(this)
        
        // Or with a custom Gson instance
        // KPrefConfig.init(this, myCustomGson)
    }
}
```

## Usage

### 1. Create a Preferences Object
Create an object or class that extends `KPref`:

```kotlin
object UserSettings : KPref() {
    // Optional: Customize file name (Default is class name)
    override var prefName = "user_settings"
    
    // Optional: Set write mode (Default is WriteMode.APPLY)
    override var writeMode = WriteMode.COMMIT

    var isDarkMode by booleanPref(default = false)
    var userName by stringPref(default = "Guest")
    var userAge by intPref(default = 0)
    var authToken by stringNullablePref()
}
```

### 2. Accessing Preferences
You can now read and write values directly:

```kotlin
// Writing values
UserSettings.userName = "John Doe"
UserSettings.isDarkMode = true

// Reading values
val currentName = UserSettings.userName
println("Hello, $currentName")

// Clear all data in this preference file
UserSettings.clear()
```

### 3. Storing Objects (Gson)
KPref supports complex objects out of the box:

```kotlin
data class UserProfile(val id: String, val email: String)

object AppData : KPref() {
    var profile by gsonPref(default = UserProfile("0", "none@mail.com"))
    var lastLoginMeta by gsonNullablePref<Map<String, String>>()
}
```

## Supported Types

| Delegate Function | Return Type |
| --- | --- |
| `booleanPref(default, key)` | `Boolean` |
| `intPref(default, key)` | `Int` |
| `longPref(default, key)` | `Long` |
| `floatPref(default, key)` | `Float` |
| `stringPref(default, key)` | `String` |
| `stringNullablePref(key)` | `String?` |
| `gsonPref(default, key)` | `T` (Object) |
| `gsonNullablePref(key)` | `T?` (Object) |

---

## Contributing
Contributions are welcome! Please feel free to submit a Pull Request or open an Issue.

## License
```
Copyright 2024 Zenwel

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
