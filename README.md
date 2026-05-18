# Smart Petrol Cost Calculator with BUDI MADANI Rebate 🇲🇾

An elegant, modern Android application developed using **Java** and **Android Studio** for the **ICT602 Mobile Technology** individual assignment. This app accurately estimates total petrol costs for drivers in Malaysia and applies the official BUDI MADANI fuel subsidy framework to eligible users to compute final payable amounts and total net savings.

---

## 📱 Features & Highlights
* **Dynamic Material 3 UI:** Built using premium Material Design 3 cards, modern text layouts, and clean visual structures.
* **Context-Aware Controls:** The BUDI MADANI subsidy toggle automatically locks and resets if a user selects non-eligible fuel types (RON97 or Diesel), eliminating calculation entry errors.
* **Inline Math Calculations:** Instantly evaluates values based on strict official assignment requirements.
* **Responsive Layout:** Embedded inside a `ScrollView` component to guarantee usability across different screen form factors and orientations.
* [**Native Navigation Menu:** Fully functional Top App Bar options menu to cycle smoothly between the calculation workspace and the author profile.

---

## 📊 Core Formulas & Application Logic
The core computation engine mirrors the standardized assignment specifications:

1. **Total Petrol Cost**:
   {Total Petrol Cost} = {Fuel Usage (Liters)} times {Petrol Price per Liter (RM)}

2. **BUDI Rebate** (Applies strictly to **RON95** for verified eligible applicants): :
   {BUDI Rebate} = {Fuel Usage (Liters)} times {RM 1.99} 

3. **Total Saving / Final Payable Amount**:
   {Total Saving} = {Total Petrol Cost} - {BUDI Rebate}

---

## 🛠️ Tech Stack & Requirements
* **IDE:** Android Studio (VViews Activity Architecture)
* **Language:** Java (JDK 17+)
* **Minimum SDK:** API 24 (Android 7.0 Nougat)
* **UI Theme:** Material Design Components (`Theme.MaterialComponents.DayNight.NoActionBar`)

---

## 👥 Author Information
* **Name:** MUHAMMAD LUQMAN BIN ZUL
* **Matric No:** 2025159653
* **Course:** CS2515A
* **Submission Event:** Week 8 Lab Evaluation

---

## 📜 Copyright Notice
© 2026 Smart Petrol App Project. Developed individually for academic assessment purposes under ICT602 curriculum guidelines. All rights reserved.