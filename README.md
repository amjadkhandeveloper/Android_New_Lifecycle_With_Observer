# Android Lifecycle Demo with Observer and LifecycleScope

This Android project demonstrates the implementation of Android Lifecycle components, including lifecycle states, observers, and lifecycleScope for handling coroutines tied to the lifecycle.

## 📋 Overview

This demo showcases:
- **Lifecycle States**: Understanding the different states of an Android Activity lifecycle
- **Lifecycle Observer**: Implementing an observer that watches and responds to lifecycle state changes
- **LifecycleScope**: Using lifecycleScope to handle coroutines that automatically cancel when the lifecycle is destroyed

## 🏗️ Project Structure

```
app/src/main/java/demo/amjadkhan/lifecycle/
├── MainActivity.kt              # Main activity demonstrating lifecycle callbacks
└── observers/
    └── MyObserver.kt            # Custom lifecycle observer implementation
```

## 🔄 Android Lifecycle States

The Android Activity lifecycle consists of the following states and callbacks:

1. **onCreate()** - Called when the activity is first created
2. **onStart()** - Called when the activity becomes visible to the user
3. **onResume()** - Called when the activity starts interacting with the user
4. **onPause()** - Called when the activity loses focus but is still visible
5. **onStop()** - Called when the activity is no longer visible to the user
6. **onRestart()** - Called when the activity is restarting after being stopped
7. **onDestroy()** - Called when the activity is being destroyed

### Lifecycle State Flow

```
onCreate() → onStart() → onResume() → [Running]
                                      ↓
onPause() ← onStop() ← onDestroy() ← [User navigates away]
```

## 👀 Lifecycle Observer

### Implementation

The project includes a custom `MyObserver` class that implements `DefaultLifecycleObserver` to monitor lifecycle state changes:

```kotlin
class MyObserver : DefaultLifecycleObserver {
    override fun onCreate(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onCreate")
    }
    
    override fun onStart(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onStart")
    }
    
    // ... other lifecycle callbacks
}
```

### Usage

In `MainActivity`, the observer is registered to watch lifecycle events:

```kotlin
myLifecycleOwner = this
myLifecycleOwner.lifecycle.addObserver(MyObserver())
```

### Benefits

- **Separation of Concerns**: Lifecycle logic is separated from UI code
- **Reusability**: Observer can be reused across different activities
- **Testability**: Easier to test lifecycle-related logic independently

## 🔁 LifecycleScope

`lifecycleScope` is a `CoroutineScope` tied to the lifecycle of a `LifecycleOwner`. Coroutines launched in this scope are automatically cancelled when the lifecycle is destroyed.

### Implementation Example

```kotlin
// LifecycleScope example - automatically cancelled when lifecycle is destroyed
lifecycleScope.launch {
    Log.d("LifecycleDemo", "LifecycleScope: Starting coroutine")
    delay(2000) // Simulate some async work
    Log.d("LifecycleDemo", "LifecycleScope: Coroutine completed")
}
```

### Key Features

- **Automatic Cancellation**: Coroutines are cancelled when the lifecycle reaches `DESTROYED` state
- **Lifecycle-Aware**: Automatically handles lifecycle state changes
- **Memory Leak Prevention**: Prevents memory leaks by cancelling coroutines when not needed

### When to Use LifecycleScope

- Network requests that should be cancelled when the activity is destroyed
- Background tasks tied to the UI lifecycle
- Any coroutine work that should not continue after the lifecycle ends

## 📱 Running the Demo

1. **Clone the repository**:
   ```bash
   git clone https://github.com/amjadkhandeveloper/Android_New_Lifecycle_With_Observer.git
   ```

2. **Open in Android Studio**:
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Build and Run**:
   - Sync Gradle files
   - Run the app on an emulator or physical device

4. **View Logs**:
   - Open Logcat in Android Studio
   - Filter by tag: `LifecycleDemo`
   - Observe the lifecycle callbacks and observer events

## 📊 Expected Log Output

When you run the app, you should see logs in the following order:

```
LifecycleDemo: MainActivity onCreate
LifecycleDemo: MyObserver onCreate
LifecycleDemo: LifecycleScope: Starting coroutine
LifecycleDemo: MainActivity onStart
LifecycleDemo: MyObserver onStart
LifecycleDemo: MainActivity onResume
LifecycleDemo: MyObserver onResume
LifecycleDemo: LifecycleScope: Coroutine completed
```

When navigating away or closing the app:

```
LifecycleDemo: MainActivity onPause
LifecycleDemo: MyObserver onPause
LifecycleDemo: MainActivity onStop
LifecycleDemo: MyObserver onStop
LifecycleDemo: MainActivity onDestroy
LifecycleDemo: MyObserver onDestroy
```

## 🛠️ Dependencies

The project uses the following key dependencies:

- **AndroidX Lifecycle Runtime KTX**: `2.10.0`
  - Provides lifecycle-aware components and lifecycleScope
- **AndroidX Core KTX**: `1.17.0`
  - Kotlin extensions for Android
- **Jetpack Compose**: For modern UI development

## 📚 Key Concepts

### LifecycleOwner

`LifecycleOwner` is an interface that has a lifecycle. Activities and Fragments implement this interface. The lifecycle can be observed by `LifecycleObserver` implementations.

### DefaultLifecycleObserver

A convenient interface that provides default empty implementations for all lifecycle callbacks. You only need to override the methods you're interested in.

### LifecycleScope

A `CoroutineScope` that is automatically cancelled when the lifecycle reaches the `DESTROYED` state. It's available as an extension property on `LifecycleOwner`.

## 🎯 Use Cases

1. **Network Requests**: Cancel API calls when the activity is destroyed
2. **Location Updates**: Stop location tracking when the app goes to background
3. **Resource Cleanup**: Release resources when lifecycle ends
4. **UI Updates**: Update UI only when the activity is in the correct state

## 📝 Notes

- The observer pattern allows multiple observers to watch the same lifecycle
- LifecycleScope prevents memory leaks by automatically cancelling coroutines
- Always use lifecycle-aware components for long-running operations
- Logs are tagged with `LifecycleDemo` for easy filtering in Logcat

## 🤝 Contributing

Feel free to submit issues and enhancement requests!

## 📄 License

This project is open source and available for learning purposes.

## 👤 Author

**Amjad Khan**
- GitHub: [@amjadkhandeveloper](https://github.com/amjadkhandeveloper)

---

**Happy Coding! 🚀**

