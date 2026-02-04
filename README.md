# My Application

An Android application that allows users to input their first name and last name, then displays a personalized greeting.

## Features

- Input fields for first name and last name
- Submit button to display the entered information
- Clean, user-friendly interface
- Input validation
- Personalized greeting display

## Technologies Used

- **Language**: Java
- **IDE**: Android Studio
- **UI**: ConstraintLayout with Material Design components

## How to Use

1. Open the app
2. Enter your first name in the first text field
3. Enter your last name in the second text field
4. Click the "Submit" button
5. Your personalized greeting will appear below

## Installation

1. Clone this repository
2. Open the project in Android Studio
3. Let Gradle sync the project
4. Run the app on an emulator or physical device

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/myapplication/
│   │   │   └── MainActivity.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml
│   │   │   └── values/
│   │   │       └── strings.xml
│   │   └── AndroidManifest.xml
│   └── test/
└── build.gradle.kts
```

## Clean Code Principles Applied

- Single Responsibility Principle
- Meaningful naming conventions
- Small, focused methods
- Externalized string resources
- Proper separation of concerns

## License

This project is open source and available under the MIT License.

## Author

Created as a learning project for Android development.
