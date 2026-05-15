# Sante Price Index 🌾
**Android App — GenAI Micro-Finance Track | April 2026**

> A vendor intelligence tool that empowers rural weekly-market vendors with data-driven pricing powered by live Mandi wholesale data.

---

## 📱 Features

| Feature | FR | Status |
|---|---|---|
| Price Watch Dashboard (10+ commodities) | FR-01 | ✅ |
| Transport cost input (per trip + per kg) | FR-02 | ✅ |
| RRP Calculator (Cost-plus formula) | FR-03 | ✅ |
| Waste % & Margin % sliders | FR-04 | ✅ |
| Full-screen Price Board (Yellow/Black) | FR-05 | ✅ |
| Font size adjustment for 3m readability | FR-06 | ✅ |
| Trend indicators (Rising/Stable/Falling) | FR-07 | ✅ |
| Firebase sync + offline Room cache | FR-08 | ✅ |
| Profit Summary screen | FR-09 | ✅ |
| Favourite commodity list | FR-10 | ✅ |
| 7-day price history chart | FR-11 | ✅ |

---

## 🏗️ Architecture

```
MVVM (NFR-10)
├── UI Layer        → Fragments / Activities (ViewBinding)
├── ViewModel       → MainViewModel (shared across fragments)
├── Repository      → CommodityRepository (Firebase + Room)
├── Data Layer      → Room DB (offline cache) + Firebase RTDB
└── Utils           → PricingEngine (pure Kotlin, testable)
```

**RRP Formula (FR-03):**
```
RRP = (MandiPrice + TransportPerKg) × (1 + Waste%) × (1 + Margin%)
```

---

## 🚀 Setup

### 1. Firebase Setup (Required)

1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create project → Add Android app → Package: `com.sante.priceindex`
3. Download `google-services.json` → place in `app/` folder (replace placeholder)
4. Enable **Realtime Database** → Start in test mode
5. Import `firebase_mock_data.json` via **Import JSON** in DB console
6. Set Database Rules:
```json
{
  "rules": {
    ".read": true,
    ".write": false
  }
}
```

### 2. Add MPAndroidChart Repository

In `settings.gradle`, the `mavenCentral()` repo is already included. MPAndroidChart v3.1.0 should resolve. If not, add to `settings.gradle`:
```gradle
maven { url 'https://jitpack.io' }
```

### 3. Build & Run

```bash
./gradlew assembleDebug
# Install on connected device:
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📂 Project Structure

```
app/src/main/java/com/sante/priceindex/
├── data/
│   ├── model/
│   │   ├── Commodity.kt          # Room entity + PriceTrend enum
│   │   ├── PriceHistory.kt       # 7-day history entity
│   │   └── RrpResult.kt          # Calculator output model
│   ├── firebase/
│   │   ├── AppDatabase.kt        # Room database
│   │   └── CommodityDao.kt       # Room DAO
│   └── repository/
│       └── CommodityRepository.kt # Firebase sync + cache
├── viewmodel/
│   └── MainViewModel.kt          # Shared ViewModel
├── ui/
│   ├── MainActivity.kt           # NavHost
│   ├── home/
│   │   ├── HomeFragment.kt       # Price Watch (FR-01, FR-07)
│   │   └── CommodityAdapter.kt
│   ├── calculator/
│   │   └── CalculatorFragment.kt # RRP Calc (FR-02, FR-03, FR-04)
│   ├── priceboard/
│   │   ├── PriceBoardActivity.kt # Full-screen board (FR-05, FR-06)
│   │   └── PriceBoardAdapter.kt
│   ├── trends/
│   │   └── TrendsFragment.kt     # 7-day chart (FR-11)
│   └── profit/
│       └── ProfitFragment.kt     # Profit summary (FR-09)
└── utils/
    ├── PricingEngine.kt          # Pure Kotlin cost-plus algorithm
    └── UserPreferences.kt        # SharedPreferences wrapper
```

---

## 🧪 Testing the Evaluator Criteria

| Criterion | How to Verify |
|---|---|
| Variable transport cost | Enter different trip cost + kg values; RRP updates in real time |
| Price Board readability | Tap FAB on home → stand 3m away → all 5 top items visible |
| ≤2 taps to any feature | Home → tap commodity → Calculator (2 taps). FAB → Board (1 tap) |
| Offline functionality | Enable Airplane Mode after first sync → app still shows prices |
| Firebase integration | Open Firebase console → verify 12 commodities loaded |
| MVVM code quality | Review `MainViewModel.kt`, `CommodityRepository.kt` separation |

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **Architecture:** MVVM + LiveData + Repository
- **Database:** Firebase Realtime Database (remote) + Room (offline cache)
- **UI:** Material 3, ViewBinding, Jetpack Navigation
- **Charts:** MPAndroidChart v3.1.0
- **Min SDK:** 29 (Android 10)
- **Target SDK:** 34 (Android 14)

---

## 📊 Non-Functional Requirements Met

| NFR | Target | Implementation |
|---|---|---|
| NFR-01 Performance | < 3 sec load | Room cache serves instantly; Firebase async |
| NFR-02 Offline | 24 hrs | Room DB persists last sync |
| NFR-03 Readability | 16sp min | All primary text ≥ 16sp in layouts |
| NFR-04 Contrast | 7:1 (WCAG AAA) | #FFD600 on #000000 = 21:1 ratio |
| NFR-05 Navigation | Max 2 taps | Bottom nav + FAB |
| NFR-06 Persistence | 100% | SharedPreferences + Room |
| NFR-08 Privacy | Zero PII | No login, no personal data stored |
| NFR-09 Security | Read-only DB | Firebase rules: read=true, write=false |
| NFR-10 Architecture | MVVM | ViewModel + Repository + UI separated |

---

*Sante Price Index | Android App Development using GenAI | Micro-Finance Track | April 2026*
