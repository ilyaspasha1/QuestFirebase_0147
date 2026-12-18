# QuestFirebase_0147 - Activity 11: Firebase Integration

This repository contains the full implementation for **Activity 11 - Firebase Integration** in Android using **Jetpack Compose**, **Material Design 3**, **Firebase Cloud Firestore**, and modern **Android Architecture Components** (ViewModel, StateFlow/State, Navigation Compose, and Manual Dependency Injection with App Container).

- **Package Name**: `com.ilyas.meeting14`
- **Application Title**: Data Firebase / Aplikasi Data Siswa
- **GitHub Repository**: [https://github.com/ilyaspasha1/QuestFirebase_0147.git](https://github.com/ilyaspasha1/QuestFirebase_0147.git)

---

## 📱 Features

1. **Display Student List (Home Screen)**
   - Fetches and displays student records from Firebase Cloud Firestore.
   - Shows loading state, error retry state, empty data state, and card items with student name, address, and phone.

2. **Add Student (Entry Screen)**
   - Form inputs with real-time validation (Submit button enabled only when all required fields are filled).
   - Saves student records directly to Firebase Firestore collection `siswa`.

3. **Student Detail (Detail Screen)**
   - Displays full detailed information for a selected student.
   - Includes Edit and Delete action triggers.

4. **Edit Student (Edit Screen)**
   - Pre-fills form fields with existing student details.
   - Updates records in Firebase Cloud Firestore.

5. **Delete Student (Confirmation Dialog)**
   - Interactive confirmation dialog (`Perhatian! Apakah yakin akan menghapus ini?`).
   - Removes records from Firebase Cloud Firestore upon confirmation.

---

## 🏗️ Architecture & Package Structure

The project follows Clean Architecture guidelines and MVVM pattern:

```text
com.ilyas.meeting14
├── modeldata
│   └── Siswa.kt                   // Data classes: Siswa, DetailSiswa, UIStateSiswa & extension mapping functions
├── repositori
│   ├── RepositorySiswa.kt         // Repository interface & FirebaseRepositorySiswa Firestore implementation
│   └── ContainerApp.kt            // App Container DI & Application class (AplikasiDataSiswa)
├── viewmodel
│   ├── HomeViewModel.kt           // State management for Student List (StatusUiSiswa)
│   ├── EntryViewModel.kt          // State management for Adding Student
│   ├── DetailViewModel.kt         // State management for Student Detail & Deletion
│   ├── EditViewModel.kt           // State management for Editing Student
│   └── PenyediaViewModel.kt       // ViewModel Factory providing Repository injection
├── view
│   ├── route
│   │   ├── DestinasiNavigasi.kt   // Navigation route interface
│   │   ├── DestinasiHome.kt       // Home route definition
│   │   ├── DestinasiEntry.kt      // Entry route definition
│   │   ├── DestinasiDetail.kt     // Detail route definition with arguments
│   │   └── DestinasiEdit.kt       // Edit route definition with arguments
│   ├── controllNavigasi
│   │   └── PetaNavigasi.kt        // NavHost & App navigation graph
│   ├── SiswaTopAppBar.kt          // Reusable TopAppBar component
│   ├── HalamanHome.kt             // Home Screen Composable
│   ├── HalamanEntry.kt            // Entry Screen Composable
│   ├── HalamanDetail.kt           // Detail Screen Composable
│   └── HalamanEdit.kt             // Edit Screen Composable
└── MainActivity.kt                // Main Activity entry point
```

---

## 🔥 Firebase Configuration

- Registered Package: `com.ilyas.meeting14`
- Active `google-services.json` present under `:app` module.
- Gradle Plugins applied: `com.google.gms.google-services` (v4.4.2)
- Firebase Dependencies:
  - `com.google.firebase:firebase-bom:33.7.0`
  - `com.google.firebase:firebase-firestore`
  - `com.google.firebase:firebase-analytics`
  - `org.jetbrains.kotlinx:kotlinx-coroutines-play-services`

---

## 📸 Application Screenshots

| Home Screen (List Siswa) | Tambah Siswa Form |
| :---: | :---: |
| ![Home Screen](screenshots/halaman_home.png) | ![Tambah Siswa](screenshots/halaman_tambah.png) |

| Detail Siswa Screen | Edit Siswa Screen | Konfirmasi Hapus Dialog |
| :---: | :---: | :---: |
| ![Detail Siswa](screenshots/halaman_detail.png) | ![Edit Siswa](screenshots/halaman_edit.png) | ![Hapus Confirmation](screenshots/halaman_hapus.png) |

---

## Firebase Screenshot

![Firebase Screenshot](screenshots/firebase_screenshot.jpg)

---

## 🚀 How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/ilyaspasha1/QuestFirebase_0147.git
   ```
2. Open the project in **Android Studio**.
3. Perform a **Gradle Sync**.
4. Run on an Android Emulator (e.g., Pixel 4 / Android 14+) or a physical device.

---

## 📜 Assignment Checklist & Verification

- [x] Correct package name `com.ilyas.meeting14`
- [x] Firebase Cloud Firestore integration
- [x] Full CRUD operations (Create, Read, Update, Delete)
- [x] MVVM Architecture + Jetpack Compose
- [x] All 20 development commits pushed to GitHub
- [x] Genuine emulator screenshots added to README.md
