# Experiment 4 – Linking Activities Using Intents

A simple Android application developed using **Android Studio** and **Kotlin** to demonstrate **linking activities using Explicit Intents**. The application collects student registration details in the first activity and displays them in the second activity after successful registration.

---

## 👨‍💻 Author

**Name:** Manikandan P

**USN:** 25MCAR0186

**Subject:** Mobile Application Development Lab

---

## 📖 Overview

This application demonstrates communication between two Android activities using **Explicit Intents**. Users enter their registration details in the first activity, and the data is passed to the second activity using Intent Extras.

---

## 🚀 Features

- Student Registration Form
- User-friendly Interface
- Explicit Intent Navigation
- Data Transfer Between Activities
- Displays Registration Details
- Course Selection using Spinner
- Input Validation
- Terms & Conditions Checkbox
- Back Button Navigation

---

## 🛠️ Technologies Used

- Android Studio
- Kotlin
- XML
- Android SDK
- Explicit Intents

---

## 📂 Project Structure

```
app
├── manifests
│   └── AndroidManifest.xml
│
├── java
│   ├── MainActivity.kt
│   └── SecondActivity.kt
│
├── res
│   ├── drawable
│   │   ├── gradient_bg.xml
│   │   ├── edittext_bg.xml
│   │   └── button_bg.xml
│   │
│   ├── layout
│   │   ├── activity_main.xml
│   │   └── activity_second.xml
│   │
│   └── values
│       └── strings.xml
│
└── Gradle Scripts
```

---

## 📱 Application Workflow

```
Registration Screen
        │
        │ Enter Details
        ▼
Click Register Button
        │
        │ Explicit Intent
        ▼
Registration Details Screen
```

---

# 🧪 Test Cases

## Test Case 1 – Application Launch

**Objective**

Verify that the application launches successfully.

**Input**

Launch the application.

**Expected Result**

The application opens successfully and displays the **Student Registration** screen with all required UI components, including the registration form, course spinner, terms & conditions checkbox, and Register button.

**Actual Result**

The application launched successfully, and the Student Registration screen was displayed correctly.

**Status**

✅ Passed

**Screenshot**

<img width="400" height="800" alt="1000159273" src="https://github.com/user-attachments/assets/4b53b976-a410-4b94-849f-452d3d6e6f76" />


---

## Test Case 2 – Fill Registration Details

**Objective**

Verify that the application accepts valid student registration details.

**Input**

- Name: **Manikandan **
- USN: **25MCAR0186**
- Email: **mani@gmail.com**
- Mobile Number: **9876543210**
- Password: **123456**
- Course: **MCA**
- Accept Terms & Conditions
- Click **Register**

**Expected Result**

The application accepts all valid inputs and navigates to the Registration Details screen using an Explicit Intent.

**Actual Result**

All registration details were accepted successfully, and the application navigated to the second activity.

**Status**

✅ Passed

**Screenshot**

<img width="400" height="800" alt="1000159269" src="https://github.com/user-attachments/assets/6d73ffb0-39bb-43d8-af3d-756a01356467" />


---

## Test Case 3 – Registration Details Screen

**Objective**

Verify that the second activity displays the student registration details received from the first activity.

**Input**

Complete the registration process and navigate to the second activity.

**Expected Result**

The Registration Details screen displays the following information correctly:

- Name
- USN
- Email
- Mobile Number
- Course

The **Back** button should also be available to return to the registration screen.

**Actual Result**

The second activity displayed all registration details correctly, and the Back button functioned as expected.

**Status**

✅ Passed

**Screenshot**

<img width="400" height="800" alt="1000159270" src="https://github.com/user-attachments/assets/9a712923-b317-4260-aa85-1e26d48df3cc" />


## 🎯 Learning Outcomes

- Understood the concept of Android Activities.
- Implemented Explicit Intents for activity navigation.
- Passed data between activities using Intent Extras.
- Designed user interfaces using XML.
- Performed input validation and handled user interactions.
- Developed an Android application using Kotlin and Android Studio.

