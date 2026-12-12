# Suffasoftwareandtech

An Android application (Java + XML, minimum API 24 / Android 7.0) for selling laptops and mobiles.

**Student:** Your Name
**Roll No:** Your Roll Number

This project contains the work of Assignment 2 and Assignment 3. Assignment 3 extends the same app.

## Assignment 2 Features
- Splash screen, Login, Register, Forgot Password and Reset Password screens with input validation
- Home dashboard using cards in a GridLayout
- Profile screen with user information and Logout
- strings.xml and night-mode colors (values-night)
- LinearLayout, GridLayout and ConstraintLayout used across screens
- Explicit Intents for navigation between Activities

Login is simulated with hardcoded values (test@gmail.com / 123456).

## Assignment 3 Features (New)
- **Adapter:** Custom adapter (`ProductAdapter`, extends BaseAdapter) shows products in a ListView
- **Data Source:** Internal data, products are stored in an `ArrayList` (`ProductData.java`)
- **Options Menu:** 3-dot menu on Home and Products screens (Home, Cart, My Account, Logout)
- **Context Menu:** Long-press a product to View Details or Delete
- **Popup Menu:** Item button on each product with View Details and Add to Cart
- **Tab Navigation:** Tabs to switch between Laptops and Mobiles
- **Navigation Drawer:** Side drawer on the Home screen (Home, Laptops, Mobiles, Profile, Logout)
- **Cart and Checkout:** Added products appear in the Cart. Purchase opens a Checkout screen where the user enters an address, opens it in Google Maps (via Intent) and places the order

## Navigation Flow
Splash -> Login -> Home

- Login -> Register -> Login
- Login -> Forgot Password -> Reset Password -> Login
- Home -> Products screen (Laptops / Mobiles tabs) -> Cart -> Checkout -> Home
- Home -> Profile -> Logout -> Login
- Home -> Navigation Drawer -> Laptops / Mobiles / Profile / Logout

## Login Details for Testing
- Email: `test@gmail.com`
- Password: `123456`