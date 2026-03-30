# 🚀 Remote Compose SDUI Hybrid (Android)

A **production-ready Server-Driven UI (SDUI)** Android architecture using:

- 🧩 Jetpack Compose (Native UI)
- 🌐 Remote Compose (AndroidX)
- 🧠 MVVM + StateFlow
- 📦 JSON-driven UI rendering
- 🔄 Multi-screen flow (Form → Review → Success)
- 📱 Hybrid rendering (Remote + Native)
- 📴 Offline-ready architecture (extensible)

---

## ✨ Features

- 🔄 **Dynamic UI from backend JSON**
- 🧱 **Hybrid rendering**
  - Remote Compose → banners, cards, summaries
  - Native Compose → inputs, dropdowns, secure UI
- 🧠 **MVVM architecture**
- 📡 **Repository abstraction (API-ready)**
- 🧾 **Form validation engine**
- 🔁 **Multi-screen navigation via JSON**
- ⚡ **Action dispatcher (submit / navigate)**
- 📴 **Offline-ready design (cache layer supported)**

---

## 📸 Flow Overview

Transfer Form → Review Screen → Success Screen

---

## 🏗️ Architecture

ViewModel → Repository → JSON Parser → Renderer (Remote + Native UI)

---

## 🧩 Tech Stack

- Kotlin
- Jetpack Compose
- AndroidX Remote Compose (`androidx.compose.remote`)
- MVVM + StateFlow
- Kotlin Serialization

---

## 📂 Project Structure

app/
├── data/
├── domain/
├── presentation/
├── remote/
├── sdui/
├── ui/
└── util/

---

## ⚙️ Setup

1. Clone repo
2. Open in Android Studio
3. Run app

---

## 📡 API Integration

Replace FakeScreenRepository with your API repository.

---

## 🧾 Example JSON

{
  "screenId": "transfer_form",
  "type": "column",
  "children": [
    {
      "type": "text_input",
      "key": "amount",
      "hint": "Enter amount"
    }
  ]
}

---

## 📴 Offline Strategy

- Cache JSON screens
- Persist form state
- Queue actions for retry

---

## ⚠️ Notes

- Remote Compose is alpha
- Use hybrid approach for production

---

## 🚀 Roadmap

- Conditions (visibleIf / enabledIf)
- Dynamic theming
- Offline cache
- Action queue

---

## 👨‍💻 Author

Shantanu Patra

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!
