# Ada Flutter Plugin

A Flutter plugin for using the native Ada SDK.

> [!IMPORTANT]
> **Google Mobile Ads SDK 12+ required on iOS.**
> Ada iOS SDK 1.5.0+ supports Google Mobile Ads SDK **12.x and 13.x**.
> Swift Package Manager resolves it in the range **`12.0.0 ..< 14.0.0`**.
> If your app pins Google Mobile Ads to 11.x or 14+, SPM can't resolve
> the dependencies: update your GMA requirement to this range.

## Requirements

| Platform | Minimum version       |
|----------|-----------------------|
| Android  | API 24 (Android 7.0)  |
| iOS      | 15.0                  |
| Google Mobile Ads SDK (iOS) | 12.0.0 (12.x-13.x) |
| Flutter  | 3.24.0                |
| Dart     | 3.3.0                 |

> **Note:** Flutter 3.24.0+ is required for iOS builds (the plugin uses Swift Package Manager).

## Installation

Add the plugin to your `pubspec.yaml`:

```yaml
dependencies:
    ada:
      git:
        url: https://github.com/Aniview/ada-flutter.git
```

Then run:

```bash
flutter pub get
```

On iOS, Flutter will automatically resolve the native SDK via Swift Package Manager.
On Android, make sure the Aniview Maven repository is configured (see [Android configuration](#android-configuration) below).

## Getting Started

1. Initialize `AdaSDK` framework:

```dart
    await Ada.initialize(iosStoreUrl: "STORE_URL_TO_YOUR_APP");
```
   \* on iOS, pass your App Store URL — it is used by the SDK for attribution.

3. Create `AdaViewController` instance:

```dart
class _MyState extends State<MyApp> {
  final _controller = AdaViewController(
    config: const AdaConfig(
      publisherId: "publisher-id",
      tagId: "tag-id",
    ),
  );

  // ...
}
```

4. Create `AdaView` widget:

```dart
class _MyState extends State<MyApp> {
  // ...

  @override
  Widget build(BuildContext context) {
    return AdaView(controller: _controller);
  }
}
```

### Android configuration

Building for Android platform requires repository configuration in the `settings.gradle` file:

```groovy
dependencyResolutionManagement {
    repositories {
        maven {
            url "https://us-central1-maven.pkg.dev/mobile-sdk-fd2e4/adservr-maven"
        }
    }
}
```

#### AGP 9

With Android Gradle Plugin 9+ and its built-in Kotlin, Flutter requires Kotlin Gradle Plugin 2.2.20 or newer.
If the build fails with "Your project's Kotlin version (2.2.10) is lower than Flutter's minimum supported version",
declare a newer KGP in the `plugins` block of `settings.gradle.kts`:

```kotlin
plugins {
    id("com.android.application") version "9.x.x" apply false
    id("org.jetbrains.kotlin.android") version "2.2.21" apply false
}
```
