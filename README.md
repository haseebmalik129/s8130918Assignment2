README

Build and Run Instructions
Prerequisites
•	Android Studio Giraffe or newer
•	Gradle 8 or higher
•	Kotlin 1.9 or higher
•	Minimum SDK: 24
•	Target SDK: 34

Dependencies
All dependencies are managed through Gradle and will download automatically when you sync the project in Android Studio.
Key libraries include:
•	junit:junit:4.13.2 – for unit testing
•	io.mockk:mockk:1.13.10 – for mocking dependencies
•	kotlinx-coroutines-test:1.7.3 – for coroutine testing
•	androidx.test.ext:junit:1.1.5 – for Android instrumented tests
•	androidx.test.espresso:espresso-core:3.5.1 – for UI testing

Build Steps
1.	Open Android Studio.
2.	Click File → Open and select your project folder.
3.	Wait for Gradle sync to finish; Android Studio will install all dependencies automatically.
4.	To build the app:
•	In the menu bar, click Build → Make Project
•	Or use the command line: ./gradlew assembleDebug
5.	To install the app on an emulator or physical device:
•	Run ./gradlew installDebug
•	Or click the green Run button in Android Studio.

Running Unit Tests
To run the tests from Android Studio:
•	Open any test class (for example, s8130918LoginViewModelTest).
•	Click the green Run icon next to the class name.
To run all unit tests from the command line:
./gradlew :app:testDebugUnitTest
Successful runs will display BUILD SUCCESSFUL in the Gradle console.

Overview
This project demonstrates a simple, test-driven Android app with a clean login workflow. It uses a layered architecture where the ViewModel handles UI logic, repositories handle data and API calls, and supporting classes such as SessionManager and SimpleCache provide persistence and utility functions. The app’s flow: a user logs in, the app calls an API, validates credentials, and stores a session token.

Architecture
•	ViewModel – controls UI state and handles user actions such as login.
•	Repository – mediates between the ViewModel and the network layer.
•	ApiService – represents the backend interface for login requests.
•	Models – define the data structure for requests and responses.
•	SessionManager – manages authentication tokens and expiry for login sessions.
•	SimpleCache – provides a general-purpose TTL (time-to-live) and LRU (least recently used) cache.

Components Tested
1.	s8130918LoginViewModel – tested for state changes and correct repository interaction.
2.	AuthRepository – tested for API success, failure, and correct request construction.
3.	SessionManager – tested for token validity, expiry, and clearing after logout.
4.	SimpleCache – tested for TTL expiry and LRU eviction.

How the Application Works
When the user enters credentials and taps Login, the ViewModel changes the state to Loading and calls the repository. The repository builds a LoginRequest and calls the ApiService. If the call succeeds, the ViewModel emits Success and the SessionManager stores a token with expiry. If the call fails, the ViewModel emits Error. The SessionManager keeps track of whether the user is logged in and provides token retrieval and clearing for logout. The SimpleCache supports reusable temporary storage with automatic expiry.

Adding a Logout Button
To add logout functionality:
1.	Place a Logout button on the main or dashboard screen layout.
2.	In that screen’s ViewModel, call sessionManager.clear() to remove the token and expiry.
3.	Navigate back to the login screen and clear the back stack so users cannot return to protected pages.
4.	Disable protected features when not logged in.
5.	Optionally write a unit test confirming that logout calls SessionManager.clear and updates UI state.

Project Folder Structure
/
app/
src/
main/java/com/example/a8130918_assignment2/ – contains source code
test/java/com/example/a8130918_assignment2/ – contains unit tests
build.gradle
settings.gradle
README.md

Summary
This README provides all information required to build, run, and test the project. The app follows a clean MVVM structure, all dependencies are declared in Gradle, and four core components are fully unit tested. The next step is to implement a logout button using the SessionManager and navigation logic.