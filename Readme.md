# 🛒 Suffasoftwareandtech

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![API](https://img.shields.io/badge/Min%20SDK-API%2024-orange?style=for-the-badge)

An Android app (Java + XML) for selling **laptops and mobiles**.
It contains the screens of **Assignment 2** and the new features of **Assignment 3**.

**Student:** Waleed Abdullah | **Roll No:** 24-ARID-973

---

## ✅ Assignment 2 Features
- Splash, Login, Register, Forgot Password and Reset Password screens with validation
- Home dashboard with cards, and Profile screen with Logout
- `strings.xml` and night-mode colors
- LinearLayout, GridLayout and ConstraintLayout
- Explicit Intents for navigation

## 🆕 Assignment 3 Features

| Feature | Implementation |
|---------|----------------|
| Adapter | Custom `ProductAdapter` (BaseAdapter) with ListView |
| Data Source | Internal data, `ArrayList` in `ProductData.java` |
| Options Menu | 3-dot menu: Home, Cart, My Account, Logout |
| Context Menu | Long-press a product: View Details, Delete |
| Popup Menu | ⋮ button on each product: View Details, Add to Cart |
| Tab Navigation | Laptops and Mobiles tabs |
| Navigation Drawer | Side drawer on Home screen |
| Cart and Checkout | Add to cart, enter address, open it in Google Maps, place order |

## 🧭 Navigation Flow

Splash → Login → Home

- Login → Register / Forgot Password → Reset Password → Login
- Home → Products (Tabs) → Cart → Checkout → Home
- Home → Profile → Logout → Login
- Home → Navigation Drawer → Laptops / Mobiles / Profile / Logout

## 🔑 Test Login
- Email: `test@gmail.com`
- Password: `123456`

## ▶️ How to Run
1. Open the project in Android Studio and wait for Gradle sync
2. Select an emulator or phone (Android 7.0 or higher)
3. Press Run ▶