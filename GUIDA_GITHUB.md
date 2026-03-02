# 🚀 GUIDA COMPLETA: Compilare l'APK con GitHub (GRATIS)

## 📋 COSA TI SERVE
- ✅ Un account GitHub (gratis, ci vogliono 30 secondi)
- ✅ Il file `NoteColorApp.zip` che hai scaricato
- ✅ 5-10 minuti di tempo
- ✅ Nessuna installazione sul tuo PC!

---

## 🎯 PASSO 1: Crea Account GitHub

1. Vai su **https://github.com**
2. Clicca su **"Sign up"** (in alto a destra)
3. Inserisci:
   - Email
   - Password (minimo 8 caratteri)
   - Username (scegli quello che vuoi)
4. Risolvi il captcha
5. Clicca **"Create account"**
6. Verifica l'email (controlla la tua casella di posta)

✅ **Account creato!**

---

## 🎯 PASSO 2: Crea un Nuovo Repository

1. **Dopo il login**, clicca sul **pulsante verde "+"** in alto a destra
2. Seleziona **"New repository"**
3. Compila il form:
   - **Repository name**: `NoteColorApp` (o il nome che preferisci)
   - **Description**: (lascia vuoto o scrivi "App per note colorate")
   - **Visibilità**: Seleziona **"Public"** (è gratis, Private richiede limiti)
   - ✅ Spunta **"Add a README file"**
4. Clicca **"Create repository"** (pulsante verde in fondo)

✅ **Repository creato!**

---

## 🎯 PASSO 3: Carica il Progetto

### METODO A: Upload tramite Web (PIÙ SEMPLICE)

1. Sei dentro il tuo repository appena creato
2. Clicca su **"Add file"** → **"Upload files"**
3. **IMPORTANTE**: 
   - Estrai il file `NoteColorApp.zip` sul tuo computer
   - Apri la cartella estratta `NoteColorApp`
   - Seleziona **TUTTI i file e cartelle** dentro `NoteColorApp`
4. **Trascina tutto** nella finestra di GitHub (oppure clicca "choose your files")
5. Scrolla in fondo e clicca **"Commit changes"** (pulsante verde)
6. ⏳ Attendi il caricamento (1-2 minuti)

✅ **File caricati!**

### METODO B: Upload con GitHub Desktop (alternativo)

Se preferisci un'app:
1. Scarica **GitHub Desktop** da: https://desktop.github.com
2. Installa e fai login
3. Clicca **"Clone repository"** e scegli `NoteColorApp`
4. Copia tutti i file estratti nella cartella locale
5. Clicca **"Commit to main"** → **"Push origin"**

---

## 🎯 PASSO 4: Verifica la Struttura

Dopo il caricamento, dovresti vedere nel repository:

```
NoteColorApp/
├── .github/
│   └── workflows/
│       └── build.yml          ← File IMPORTANTE per la compilazione automatica
├── app/
│   ├── src/
│   └── build.gradle
├── gradle/
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

🔍 **Controlla che ci sia la cartella `.github/workflows/build.yml`** - è fondamentale!

---

## 🎯 PASSO 5: Avvia la Compilazione Automatica

### Opzione 1: Compilazione Automatica (si avvia da sola)

Appena carichi i file, GitHub Actions parte automaticamente! 

1. Clicca sulla tab **"Actions"** (in alto, vicino a "Code")
2. Vedrai un workflow chiamato **"Build Android APK"** in esecuzione (pallino giallo 🟡)
3. ⏳ Attendi 5-8 minuti (GitHub sta compilando l'APK sui loro server!)

### Opzione 2: Avvia Manualmente

Se non parte automaticamente:

1. Vai su **"Actions"** → **"Build Android APK"**
2. Clicca **"Run workflow"** (pulsante a destra)
3. Seleziona **"Branch: main"**
4. Clicca **"Run workflow"** (verde)

---

## 🎯 PASSO 6: Scarica l'APK Compilato! 🎉

1. Quando il pallino diventa verde ✅ (compilazione completata)
2. Clicca sul workflow completato
3. Scrolla in fondo alla pagina
4. Sotto **"Artifacts"** troverai:
   - 📦 **NoteColorApp-Debug** ← Scarica questo!
5. Clicca per scaricare (è un file ZIP)
6. Estrai lo ZIP → troverai `app-debug.apk`

✅ **APK PRONTO!**

---

## 📱 PASSO 7: Installa l'APK sul Telefono

### Su Android:

1. **Trasferisci** `app-debug.apk` sul telefono (via USB, email, Drive, ecc.)
2. **Apri** il file APK sul telefono
3. Se appare "Installazione bloccata":
   - Vai in **Impostazioni** → **Sicurezza**
   - Abilita **"Origini sconosciute"** o **"Installa app sconosciute"**
4. Conferma l'installazione
5. 🎉 **App installata!**

---

## 🔧 RISOLUZIONE PROBLEMI

### ❌ "Workflow failed" (pallino rosso)

1. Clicca sul workflow fallito
2. Clicca su **"build"**
3. Espandi i vari step per vedere l'errore
4. **Cause comuni**:
   - File mancanti: Assicurati di aver caricato TUTTI i file
   - Controlla che `gradlew` e `gradlew.bat` siano presenti

### ❌ "No artifacts produced"

- Il workflow è fallito, vedi sopra

### ❌ "APK won't install on phone"

- Abilita "Origini sconosciute" nelle impostazioni
- Verifica che il telefono sia Android 7.0+

---

## 🔄 RICOMPILARE DOPO MODIFICHE

Hai modificato il codice e vuoi ricompilare?

1. Carica i file modificati su GitHub (Upload files)
2. La compilazione riparte automaticamente
3. Scarica il nuovo APK dagli Artifacts

---

## 💡 SUGGERIMENTI

✅ **Mantieni il repository Public** = compilazioni illimitate gratis  
✅ **GitHub Actions è gratuito** per progetti pubblici (2000 minuti/mese)  
✅ Puoi **modificare il codice direttamente su GitHub** (clicca sul file → icona matita)  
✅ Ogni volta che fai "Commit", l'APK si ricompila automaticamente!  

---

## 📞 SERVE AIUTO?

Se hai problemi in uno di questi passaggi, fammi sapere a quale punto sei bloccato e ti aiuto! 😊

**Buona compilazione! 🚀**
