# 📱 Productivity Assistant — Loyiha haqida to'liq ma'lumot

> **Ilova nomi:** Productivity Assistant  
> **Paket nomi:** `com.snow.productivity`  
> **Loyiha nomi (rootProject):** `loyiha`  
> **Versiya:** 1.0 (versionCode: 1)  
> **Til:** O'zbek (UI matnlari)

---

## 📝 Loyiha tavsifi

**Productivity Assistant** — bu Android uchun shaxsiy unumdorlik yordamchisi ilovasi. Foydalanuvchilarga **qaydlar (notes)** va **vazifalar (tasks)** bilan ishlash imkonini beradi. Ilova to'liq qorong'u (dark) mavzuda ishlab chiqilgan bo'lib, zamonaviy Material Design 3 standartlariga asoslangan.

### Asosiy funksiyalar:
- ✅ Yangi qayd (note) yaratish, ko'rish va o'chirish
- ✅ Yangi vazifa (task) yaratish, bajarish (toggle), va o'chirish
- ✅ Dashboard — so'nggi qaydlar va tezkor vazifalarni ko'rsatadi
- ✅ Splash screen — Lottie animatsiya bilan
- ✅ Muvaffaqiyat animatsiyasi — saqlashdan keyin Lottie dialog
- ✅ Vazifalarni "Work" yoki "Personal" kategoriyaga ajratish
- ✅ Lokal ma'lumotlar bazasi (Room) — oflayn ishlaydi
- ✅ Adaptive app icon — clipboard + checkmark dizayni

---

## 🏗️ Arxitektura

Loyiha **MVVM (Model-View-ViewModel)** arxitekturasi asosida qurilgan:

```
┌─────────────────────────────────────────────────────┐
│                     UI Layer                        │
│  (Compose Screens + Navigation + Theme)             │
├─────────────────────────────────────────────────────┤
│                  ViewModel Layer                    │
│  (ProductivityViewModel)                            │
├─────────────────────────────────────────────────────┤
│                 Repository Layer                    │
│  (ProductivityRepository)                           │
├─────────────────────────────────────────────────────┤
│                   Data Layer                        │
│  (Room Database + DAOs + Entities)                  │
└─────────────────────────────────────────────────────┘
```

**Ma'lumot oqimi:**
```
Screen → ViewModel → Repository → DAO → Room DB
         ↑ (StateFlow / Flow)        ↓ (SQLite)
         └────────────────────────────┘
```

---

## 🛠️ Texnologiyalar va kutubxonalar

| Texnologiya | Versiya | Maqsad |
|---|---|---|
| **AGP (Android Gradle Plugin)** | 9.2.0 | Android build tizimi |
| **Kotlin** | 2.2.10 | Asosiy dasturlash tili |
| **Jetpack Compose** | BOM 2023.08.00 | Deklarativ UI framework |
| **Material 3** | Compose BOM orqali | Zamonaviy dizayn tizimi |
| **Room** | 2.8.4 | Lokal SQLite ma'lumotlar bazasi |
| **KSP** | 2.2.10-2.0.2 | Room uchun annotatsiya protsessori |
| **Navigation Compose** | 2.7.7 | Ekranlar orasida navigatsiya |
| **Lifecycle ViewModel** | 2.7.0 | ViewModel boshqaruvi |
| **Coroutines** | 1.7.3 | Asinxron operatsiyalar |
| **Lottie Compose** | 6.4.0 | JSON animatsiyalar (splash, success) |
| **Material Icons Extended** | Compose BOM orqali | Kengaytirilgan ikonlar to'plami |
| **JUnit** | 4.13.2 | Unit testlar |
| **Espresso** | 3.5.1 | UI testlar |

### Build sozlamalari:
- **compileSdk:** 36
- **minSdk:** 24 (Android 7.0 Nougat)
- **targetSdk:** 34 (Android 14)
- **Java versiyasi:** 17
- **R8/ProGuard:** ✅ Yoqilgan (release build uchun `minifyEnabled true`, `shrinkResources true`)
- **Room Schema Export:** ✅ Yoqilgan (`exportSchema = true`, `$projectDir/schemas`)

---

## 📁 Loyiha tuzilmasi (fayl daraxti)

```
d:\loyiha\
├── .gitignore                            ← Git ignore qoidalari
├── build.gradle                          ← Root build konfiguratsiyasi
├── settings.gradle                       ← Loyiha sozlamalari (rootProject.name = "loyiha")
├── gradle.properties                     ← Gradle JVM sozlamalari
├── gradlew / gradlew.bat                 ← Gradle wrapper
├── info.md                               ← Shu fayl
│
└── app/
    ├── build.gradle                      ← App modul konfiguratsiyasi
    ├── schemas/                           ← Room schema eksport papkasi
    │
    └── src/main/
        ├── AndroidManifest.xml           ← Ilova manifesti
        │
        ├── res/
        │   ├── drawable/
        │   │   ├── ic_launcher_background.xml  ← Icon fon (dark #010409)
        │   │   └── ic_launcher_foreground.xml  ← Icon oldi (clipboard + checkmark)
        │   ├── mipmap-anydpi-v26/
        │   │   ├── ic_launcher.xml       ← Adaptive icon
        │   │   └── ic_launcher_round.xml ← Round adaptive icon
        │   ├── raw/
        │   │   ├── check_animation.json  ← Splash screen Lottie animatsiya
        │   │   └── success_animation.json← Muvaffaqiyat Lottie animatsiya
        │   └── values/
        │       ├── colors.xml            ← XML ranglar
        │       └── themes.xml            ← XML mavzu (splash uchun)
        │
        └── java/com/snow/productivity/
            │
            ├── MainActivity.kt           ← Yagona Activity (entry point)
            │
            ├── data/local/
            │   ├── entity/
            │   │   ├── Note.kt           ← Note entity (Room jadval)
            │   │   └── Task.kt           ← Task entity (Room jadval)
            │   ├── dao/
            │   │   ├── NoteDao.kt        ← Note uchun CRUD operatsiyalari
            │   │   └── TaskDao.kt        ← Task uchun CRUD operatsiyalari
            │   └── database/
            │       └── AppDatabase.kt    ← Room database (Singleton, exportSchema=true)
            │
            ├── repository/
            │   └── ProductivityRepository.kt  ← Data source abstraksiyasi
            │
            ├── viewmodel/
            │   └── ProductivityViewModel.kt   ← UI holat boshqaruvi
            │
            └── ui/
                ├── navigation/
                │   ├── Screen.kt         ← Sealed class navigatsiya marshrutlari
                │   └── AppNavGraph.kt    ← NavHost + BottomBar + animatsiyalar
                │
                ├── screens/
                │   ├── SplashScreen.kt            ← Ochilish animatsiya ekrani
                │   ├── DashboardScreen.kt         ← Bosh sahifa (qaydlar + vazifalar)
                │   ├── NotesScreen.kt             ← Barcha qaydlar ro'yxati
                │   ├── TasksScreen.kt             ← Vazifalar boshqaruvi ekrani
                │   ├── AddNoteScreen.kt           ← Yangi qayd yaratish formasi
                │   ├── AddTaskScreen.kt           ← Yangi vazifa yaratish formasi
                │   └── SuccessAnimationOverlay.kt ← Saqlash muvaffaqiyat dialog
                │
                └── theme/
                    ├── Color.kt          ← Rang konstantalari (Dark/Light)
                    ├── Theme.kt          ← Material3 tema konfiguratsiyasi
                    └── Strings.kt        ← UI matn konstantalari (o'zbek tilida)
```

---

## 🗃️ Ma'lumotlar bazasi (Room)

**Database nomi:** `productivity_db`  
**Versiya:** 1  
**Export schema:** ✅ Ha (`$projectDir/schemas` ga)

### `notes` jadvali

| Ustun | Turi | Tavsif |
|---|---|---|
| `id` | `Int` (PK, auto) | Qayd identifikatori |
| `title` | `String` | Qayd sarlavhasi |
| `content` | `String` | Qayd matni |
| `createdAt` | `Long` | Yaratilgan vaqt (millisekund) |

### `tasks` jadvali

| Ustun | Turi | Tavsif |
|---|---|---|
| `id` | `Int` (PK, auto) | Vazifa identifikatori |
| `title` | `String` | Vazifa sarlavhasi |
| `category` | `String` | "Work" yoki "Personal" |
| `isCompleted` | `Boolean` | Bajarilganlik holati |
| `createdAt` | `Long` | Yaratilgan vaqt (millisekund) |

### DAO operatsiyalari:

**NoteDao:**
- `getAllNotes()` — barcha qaydlar (yangilari yuqorida)
- `getRecentNotes()` — oxirgi 3 ta qayd
- `insertNote(note)` — qayd qo'shish
- `deleteNote(note)` — qayd o'chirish

**TaskDao:**
- `getAllTasks()` — barcha vazifalar
- `getRecentActiveTasks()` — oxirgi 3 ta faol (bajarilmagan) vazifa
- `insertTask(task)` — vazifa qo'shish
- `updateTask(task)` — vazifa yangilash (toggle uchun)
- `deleteTask(task)` — vazifa o'chirish

---

## 🧭 Navigatsiya tizimi

**Navhost startDestination:** `splash`

### Ekranlar (Screen sealed class):

| Marshrut | Ekran | Tavsif |
|---|---|---|
| `splash` | SplashScreen | Lottie animatsiya, keyin Dashboard'ga o'tish |
| `dashboard` | DashboardScreen | Bosh sahifa — qaydlar va vazifalar |
| `notes` | NotesScreen | Barcha qaydlar ro'yxati |
| `tasks` | TasksScreen | Vazifalar boshqaruvi |
| `add_note` | AddNoteScreen | Yangi qayd yaratish |
| `add_task` | AddTaskScreen | Yangi vazifa yaratish |

### Bottom Navigation Bar:
Faqat `dashboard` va `tasks` marshrutlarida ko'rsatiladi:
- 🏠 **Bosh sahifa** → Dashboard
- 📋 **Vazifalar** → Tasks

### Animatsiyalar:
- **Tab switch** (Dashboard ↔ Tasks): fade (250ms)
- **Detail ekranlar** (Notes, AddNote, AddTask): slide + fade (280ms)
- **Splash → Dashboard**: fade out (400ms), splash backstack'dan olib tashlanadi
- **Pop (orqaga)**: parallax-style slide back

---

## 🎨 Dizayn tizimi

### Ranglar (Dark tema — asosiy):

| Rang nomi | Qiymat | Ishlatilishi |
|---|---|---|
| `DarkBackground` | `#010409` | Asosiy fon |
| `DarkSurface` | `#0D1117` | Kartochkalar, bottom bar |
| `DarkPrimary` | `#1E88E5` | Aksent rang (tugmalar, linklar) |
| `DarkText` | `#E6EDF3` | Asosiy matn rangi |
| `DarkIncome` | `#238636` | ✅ Bajarilgan vazifa checkbox rangi |
| `DarkExpense` | `#DA3633` | ✅ O'chirish tugmasi rangi |
| Border | `#21262D` | Kartochka chegaralari |
| Surface Variant | `#161B22` | Ikkilamchi sirt |

### Dizayn xususiyatlari:
- GitHub Dark tema ranglariga asoslangan
- `RoundedCornerShape(16.dp)` — kartochkalar uchun
- `RoundedCornerShape(12.dp)` — input va tugmalar uchun
- `BorderStroke(1.dp, #21262D)` — nozik chegaralar
- Status bar rangi fon rangiga mos keltirilgan
- Dark mode doimiy (majburiy)

---

## 🔄 ViewModel operatsiyalari

`ProductivityViewModel` quyidagi funksiyalarni taqdim etadi:

| Funksiya | Turi | Tavsif |
|---|---|---|
| `recentNotes` | `StateFlow<List<Note>>` | Oxirgi 3 ta qayd (Dashboard uchun) |
| `allNotes` | `StateFlow<List<Note>>` | Barcha qaydlar (NotesScreen uchun) |
| `recentTasks` | `StateFlow<List<Task>>` | Oxirgi 3 ta faol vazifa |
| `allTasks` | `StateFlow<List<Task>>` | Barcha vazifalar (TasksScreen uchun) |
| `addNote(title, content)` | `suspend` | Yangi qayd qo'shish |
| `addTask(title, category)` | `suspend` | Yangi vazifa qo'shish |
| `toggleTaskCompletion(task)` | `suspend` | Vazifa holatini o'zgartirish |
| `deleteTask(task)` | `suspend` | Vazifani o'chirish |
| `deleteNote(note)` | `suspend` | Qaydni o'chirish |

**StateFlow parametrlari:** `WhileSubscribed(5000)`, boshlang'ich qiymat: `emptyList()`

---

## 📦 AndroidManifest

```xml
<application
    android:label="Productivity Assistant"
    android:icon="@mipmap/ic_launcher"
    android:roundIcon="@mipmap/ic_launcher_round"
    android:allowBackup="true"
    android:supportsRtl="true">
    <activity
        android:name="com.snow.productivity.MainActivity"
        android:exported="true"
        android:theme="@style/Theme.ProductivityAssistant"
        android:windowSoftInputMode="adjustResize">
        <!-- LAUNCHER intent-filter -->
    </activity>
</application>
```

- Yagona Activity arxitekturasi (Single Activity)
- `adjustResize` — klaviatura ochilganda UI o'zgaradi
- RTL qo'llab-quvvatlanadi
- Adaptive app icon (clipboard + checkmark)

---

## 🌐 Lokalizatsiya (Strings.kt)

Barcha UI matnlari `Strings` object ichida o'zbek tilida saqlangan:

| Kalit | Qiymat |
|---|---|
| `DASHBOARD_TITLE` | Bosh sahifa |
| `TASKS_TITLE` | Vazifalar |
| `RECENT_NOTES` | Oxirgi qaydlar |
| `QUICK_TASKS` | Tezkor vazifalar |
| `SEE_ALL` | Hammasi |
| `ADD_NEW_TASK` | Yangi vazifa qo'shish |
| `NEW_NOTE` | Yangi qayd |
| `SAVE` | Saqlash |
| `CANCEL` | Bekor qilish |
| `NO_NOTES` | Hozircha qaydlar yo'q |
| `NO_TASKS` | Hozircha vazifalar yo'q |
| `ERROR_TITLE_EMPTY` | Sarlavha kiritilishi shart |
| `NOTE_SAVED` | Qayd saqlandi |
| `TASK_ADDED` | Vazifa qo'shildi |
| `TASK_DELETED` | Vazifa o'chirildi |

---

## 📊 Fayl statistikasi

| Metriks | Qiymat |
|---|---|
| Kotlin fayllari | 14 ta |
| XML fayllari | 7 ta (Manifest + colors + themes + 4 icon) |
| JSON fayllari | 2 ta (Lottie animatsiyalar) |
| Compose ekranlar | 7 ta |
| Room entitylar | 2 ta |
| DAO interfeyslari | 2 ta |
| ViewModel'lar | 1 ta |
| Repository'lar | 1 ta |
| Jami kod qatorlari | ~1,100+ qator (Kotlin) |

---

*Oxirgi yangilangan: 2026-04-30*
