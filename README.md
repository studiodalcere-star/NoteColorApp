# 📝 NoteColor - App Android per Note

Un'app moderna per gestire note colorate con funzionalità di esportazione in formato testo.

## ✨ Funzionalità

- ✅ Creazione, modifica ed eliminazione note
- 🎨 16 colori personalizzabili per ogni nota
- 🔍 Ricerca full-text nelle note
- 📊 Ordinamento per: data (recenti/vecchie), alfabetico, colore
- 📱 Layout griglia o lista
- 📤 Esportazione singola nota o tutte le note in formato .txt
- 💾 Salvataggio automatico locale (SharedPreferences)
- 🌙 Dark theme moderno

## 🛠️ Come Compilare l'APK

### 🌐 METODO 1: GitHub Actions (CONSIGLIATO - ONLINE E GRATIS!)

**✅ Non serve installare nulla sul PC!**

📖 **[Leggi la guida completa passo-passo: GUIDA_GITHUB.md](GUIDA_GITHUB.md)**

**In breve:**
1. Crea account gratuito su GitHub
2. Carica questo progetto
3. GitHub compila automaticamente l'APK
4. Scarica l'APK già pronto in 5-10 minuti!

---

### 💻 METODO 2: Android Studio (Locale)

### Requisiti
- **Android Studio** (Hedgehog 2023.1.1 o superiore) - [Scarica qui](https://developer.android.com/studio)
- **Java JDK 8+** (già incluso in Android Studio)
- **Android SDK API 34** (si installa automaticamente)

### Passaggi

1. **Apri il progetto in Android Studio**
   - Avvia Android Studio
   - Clicca su `File` → `Open`
   - Seleziona la cartella `NoteColorApp`
   - Attendi che Gradle sincronizzi le dipendenze (può richiedere 2-5 minuti la prima volta)

2. **Compila l'APK**
   
   **Metodo 1: Debug APK (per test)**
   - Clicca su `Build` → `Build Bundle(s) / APK(s)` → `Build APK(s)`
   - Al termine apparirà una notifica, clicca su `locate` per trovare l'APK
   - L'APK sarà in: `app/build/outputs/apk/debug/app-debug.apk`

   **Metodo 2: Release APK (per distribuzione)**
   - Clicca su `Build` → `Generate Signed Bundle / APK`
   - Seleziona `APK` → `Next`
   - Crea un nuovo keystore o usa uno esistente:
     - Clicca `Create new...`
     - Scegli posizione e password
     - Compila i campi (nome, organizzazione, ecc.)
   - Clicca `Next` → seleziona `release` → `Finish`
   - L'APK sarà in: `app/release/app-release.apk`

3. **Installa l'APK sul dispositivo**
   - Collega il telefono via USB (con debug USB abilitato)
   - Trascina l'APK sul dispositivo
   - Oppure usa: `adb install app-debug.apk`

### Compilazione da Terminale (opzionale)

```bash
# Da dentro la cartella NoteColorApp/

# Linux/Mac
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug

# L'APK sarà in: app/build/outputs/apk/debug/app-debug.apk
```

## 📱 Requisiti dell'App

- **Android 7.0** (API 24) o superiore
- **~10 MB** di spazio
- **Permessi**: Archiviazione (solo per esportazione file)

## 🔧 Risoluzione Problemi

**Gradle sync failed:**
- Verifica connessione internet
- Clicca su `File` → `Invalidate Caches / Restart`

**SDK non trovato:**
- Apri `Tools` → `SDK Manager`
- Installa Android SDK API 34

**Keystore error (release build):**
- Usa il metodo debug per test
- Per release, assicurati di ricordare la password del keystore

## 🎨 Personalizzazione

Puoi modificare colori e temi in:
- `app/src/main/res/values/colors.xml` - Colori dell'interfaccia
- `app/src/main/res/values/themes.xml` - Tema generale
- `EditorActivity.kt` (linea 27) - Palette colori note

## 📄 Licenza

Progetto open source - Libero per uso personale e commerciale.

## 🤝 Contributi

Sentiti libero di aprire issue o pull request per miglioramenti!

---

**Fatto con ❤️ da Claude**
