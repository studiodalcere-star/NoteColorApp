# 🚀 GUIDA RAPIDA VISUALE - 5 PASSI

## ✅ PASSO 1: Crea Account GitHub
```
https://github.com → "Sign up"
```
📧 Email  
🔑 Password  
👤 Username  

**TEMPO: 1 minuto**

---

## ✅ PASSO 2: Crea Repository
```
Dopo login → Pulsante "+" → "New repository"
```
📝 Nome: `NoteColorApp`  
🌍 Visibilità: **Public** (gratis!)  
✅ Spunta: "Add a README file"  
🟢 Clicca: "Create repository"

**TEMPO: 30 secondi**

---

## ✅ PASSO 3: Carica i File
```
Inside repository → "Add file" → "Upload files"
```
📂 **IMPORTANTE**: Estrai `NoteColorApp.zip` prima!  
📤 Seleziona **TUTTI i file** dentro la cartella estratta  
🖱️ Trascina nella finestra di GitHub  
🟢 Clicca: "Commit changes"

**TEMPO: 2 minuti**

---

## ✅ PASSO 4: Compilazione Automatica
```
Tab "Actions" (in alto) → Vedi workflow in esecuzione
```
🟡 Pallino GIALLO = compilazione in corso  
⏳ Aspetta 5-8 minuti (va da solo!)  
✅ Pallino VERDE = completato!

**TEMPO: 5-8 minuti (automatico)**

---

## ✅ PASSO 5: Scarica APK!
```
Clicca sul workflow completato → Scroll in fondo
```
📦 Sezione "Artifacts"  
⬇️ **NoteColorApp-Debug.zip** ← Clicca qui!  
📱 Estrai ZIP → trovi `app-debug.apk`  
🎉 Installa sul telefono!

**TEMPO: 1 minuto**

---

## 📱 INSTALLAZIONE SU TELEFONO

1. Trasferisci `app-debug.apk` al telefono (USB/Email/Drive)
2. Apri il file APK
3. Se chiede "Origini sconosciute":
   - Vai in **Impostazioni** → **Sicurezza**
   - Abilita installazione da origini sconosciute
4. Conferma installazione

✅ **APP INSTALLATA!**

---

## 🎯 RIEPILOGO TEMPI TOTALI

- ⏱️ Lavoro tuo: **5 minuti**
- ⏱️ GitHub compila: **5-8 minuti** (automatico)
- 🎉 **TOTALE: ~10-13 minuti**

---

## ❓ PROBLEMI COMUNI

**"Non vedo .github/workflows/build.yml"**
→ Assicurati di aver caricato TUTTI i file, comprese le cartelle nascoste

**"Workflow failed" (rosso)**
→ Controlla che `gradlew` sia presente
→ Ricarica tutti i file

**"Artifacts vuoto"**
→ Il workflow è fallito, controlla gli errori nei log

**"APK non si installa"**
→ Abilita "Origini sconosciute" sul telefono
→ Verifica Android 7.0+

---

## 💰 COSTI

✅ **GitHub Actions: GRATIS** (2000 min/mese per progetti pubblici)  
✅ **Repository pubblico: GRATIS** (spazio illimitato)  
✅ **Compilazioni: ILLIMITATE** (finché rimani sotto 2000 min/mese)

**Ogni compilazione usa ~5-8 minuti, quindi puoi fare ~250-400 build al mese GRATIS!**

---

## 🔄 RICOMPILARE

Hai modificato il codice?

1. Carica i file aggiornati su GitHub
2. La compilazione riparte automaticamente
3. Scarica il nuovo APK dagli Artifacts

**Ogni "Commit" = APK aggiornato!**

---

📖 Per la guida completa dettagliata: **[GUIDA_GITHUB.md](GUIDA_GITHUB.md)**
