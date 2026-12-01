
# CEN4630 – YouPick: Recipe Recommendation App

## Project Overview

This Android application recommends recipes based on the user's selected mood and energy level. Users can browse recommended recipes and view their ingredients, preparation instructions, cooking time, and difficulty.

## Accessing the Codebase

The source code is hosted on GitHub in the **CEN4630-App** repository on the `master` branch.

1. Open the GitHub repository link provided by the project team.
2. Sign in to GitHub if required. If the repository is private, request access from the repository owner and accept the invitation.
3. Select the `master` branch from the branch dropdown.
4. Click the green **Code** button and copy the HTTPS clone URL.

### Option 1: Clone Using Git

Install Git if it is not already installed. Open a terminal and run the following commands, replacing `REPOSITORY_URL` with the copied HTTPS URL:

```bash
git clone --branch master REPOSITORY_URL
cd CEN4630-App
```

### Option 2: Download the Source Code

1. Open the GitHub repository.
2. Click **Code > Download ZIP**.
3. Extract the ZIP file to a location on your computer.
4. Open the extracted project folder in Android Studio.

## Software Requirements

- Android Studio with support for the project's Android Gradle Plugin version
- Java Development Kit (JDK) 17
- Android SDK 36
- Android emulator or physical Android device running Android 7.0 (API 24) or newer
- Internet connection for the initial Gradle dependency download
- Git (optional if downloading the ZIP)

The project includes the Gradle wrapper, so a separate Gradle installation is not required.

## Opening and Running the Application

1. Launch Android Studio.
2. Select **Open** and navigate to the cloned or extracted `CEN4630-App` folder containing `settings.gradle.kts`.
3. Allow Android Studio to synchronize the Gradle project and download dependencies.
4. If necessary, install Android SDK 36 through **Tools > SDK Manager**.
5. If a Java configuration error occurs, check the Gradle JDK under **Settings > Build, Execution, Deployment > Build Tools > Gradle** and use JDK 17, subject to the project's Gradle compatibility requirements.
6. Create an emulator through **Tools > Device Manager**, or connect a physical Android device with USB debugging enabled.
7. Select the `app` run configuration and the target device.
8. Click **Run** to build, install, and launch the application.

### Building the APK Manually

Alternatively, build the debug APK from the project root.

**Windows (PowerShell):**

```powershell
.\gradlew.bat assembleDebug
```

**macOS/Linux:**

```bash
chmod +x gradlew
./gradlew assembleDebug
```

The debug APK is normally generated in:

```text
app/build/outputs/apk/debug/
```

## Making and Testing Changes

Before making changes, retrieve the latest version of the project:

```bash
git checkout master
git pull origin master
```

Create a new feature branch:

```bash
git checkout -b feature/my-update
```

Make and test your changes in Android Studio. Once the changes are ready, run:

```bash
git add app/
git commit -m "Describe the changes"
git push -u origin feature/my-update
```

Open a pull request on GitHub to merge the changes into `master`.

Avoid committing machine-specific configuration files, generated build files, or credentials.
