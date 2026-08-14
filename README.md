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

## 📸 Output

### Registration Screen

Displays a registration form with:
- Full Name
- USN
- Email
- Mobile Number
- Password
- Course Selection
- Terms & Conditions
- Register Button

### Registration Details Screen

Displays:
- Name
- USN
- Email
- Mobile Number
- Course
- Back Button

---

## 🧪 Test Cases

### Test Case 1 – Launch Application

**Objective**

Verify that the application launches successfully.

**Input**

Launch the application.

**Expected Result**

The registration screen opens with all input fields, spinner, checkbox, and Register button.

**Actual Result**

The application launched successfully and displayed the registration form.

**Status**

✅ Passed

**Screenshot**

`screenshots/testcase1.png`

---

### Test Case 2 – Registration Using Valid Details

**Objective**

Verify that user details are transferred successfully using Explicit Intent.

**Input**

Name : Manikandan P

USN : 25MCAR0186

Email : manikandan021103@gmail.com

Mobile : 9876543210

Course : MCA

Accept Terms & Conditions

Click **Register**

**Expected Result**

The application navigates to the second activity and displays all registration details correctly.

**Actual Result**

The second activity displayed all user details successfully.

**Status**

✅ Passed

**Screenshot**

`screenshots/testcase2.png`

---

### Test Case 3 – Terms & Conditions Validation

**Objective**

Verify that the application prevents registration when the Terms & Conditions checkbox is not selected.

**Input**

Enter all required details but leave the Terms & Conditions checkbox unchecked.

**Expected Result**

A Toast message prompts the user to accept the Terms & Conditions, and the application remains on the registration screen.

**Actual Result**

The Toast message was displayed and navigation to the second activity was prevented.

**Status**

✅ Passed

**Screenshot**

`screenshots/testcase3.png`

---

## 🎥 Demo Video

https://github.com/your-username/your-repository/assets/video.mp4

*(Replace the above link with your uploaded GitHub video URL.)*

---

## 🎯 Learning Outcomes

- Understood the concept of Android Activities.
- Implemented Explicit Intents for activity navigation.
- Passed data between activities using Intent Extras.
- Designed user interfaces using XML.
- Performed input validation and handled user interactions.
- Developed an Android application using Kotlin and Android Studio.

---

## 📌 Conclusion

This experiment successfully demonstrated activity navigation using Explicit Intents in Android. User registration details entered in the first activity were transferred to the second activity and displayed correctly. The implementation improved understanding of activity communication, intent-based data transfer, user interface design, and event handling in Android application development.
