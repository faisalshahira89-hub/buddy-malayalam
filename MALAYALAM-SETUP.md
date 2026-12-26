# Buddy Malayalam Edition — പൂർണ്ണ സെറ്റപ്പ് ഗൈഡ് (Full Setup Guide)

നിങ്ങളുടെ Android ഫോൺ **സ്വയം പൂർണ്ണമായി നിയന്ത്രിക്കാനുള്ള (Fully Automatic Phone Control)** Open-Source AI Assistant ആയ **Buddy (Malayalam Edition)** സെറ്റപ്പ് ചെയ്യാനുള്ള മുഴുവൻ നിർദ്ദേശങ്ങളും താഴെ നൽകിയിരിക്കുന്നു.

## ഈ കസ്റ്റം മലയാളം പതിപ്പിൽ എന്തൊക്കെ ചേർത്തിട്ടുണ്ട്?
- **100% English Interface (UI)**: ആപ്പിന്റെ എല്ലാ സ്ക്രീനുകളും ബട്ടണുകളും മെനുവും സെറ്റിംഗുകളും പൂർണ്ണമായും ഇംഗ്ലീഷിലാണ്.
- **മലയാളം AI & Manglish പിന്തുണ**: `system-prompt.md` / `lite-prompt.md` എന്നിവയിൽ മലയാളം Default ആയി ചേർത്തിട്ടുണ്ട്. മലയാളത്തിലോ Manglish-ലോ സംസാരിച്ചാലും Buddy മലയാളത്തിൽ മറുപടി നൽകും.
- **മലയാളം Voice Input & Text-to-Speech**: `ml-IN` ഡിഫോൾട്ട് വോയ്‌സ് ഭാഷയായി ചേർത്തു (`en-US` fallback സഹിതം). മലയാളം അക്ഷരങ്ങൾ തിരിച്ചറിഞ്ഞ് TTS സ്വയം `ml-IN` വോയ്‌സ് തിരഞ്ഞെടുക്കും.
- **മലയാളം Safety Guard (`Guard.java`)**: "അയക്കുക", "പണമടയ്ക്കുക", "വാങ്ങുക", "ഓർഡർ", "ഇല്ലാതാക്കുക", "വിളിക്കുക" തുടങ്ങിയ ബട്ടണുകൾ അമർത്തുന്നതിന് മുൻപ് Buddy നിർബന്ധമായും നിങ്ങളുടെ അനുമതി ചോദിക്കും.
- **Google AI Studio (Gemini) മുൻഗണന**: API Provider ലിസ്റ്റിൽ **Google AI Studio (Gemini)** ഏറ്റവും മുകളിൽ നൽകിയിരിക്കുന്നു.
- **Free-First Setup**: ആദ്യം തുറക്കുമ്പോൾ തന്നെ **OpenCode (100% Free)** Default ആയി തിരഞ്ഞെടുക്കപ്പെട്ടിരിക്കും.

## ഇത് പൂർണ്ണമായും Free ആണോ?
- **അതെ, Buddy app 100% Free & Open Source ആണ്!**
- **100% Free AI Options (പൈസ വേണ്ട):**
  1. **OpenCode** — account/API key ഒന്നുമില്ലാതെ തന്നെ ഫ്രീ മോഡലുകൾ പ്രവർത്തിക്കും.
  2. **Google AI Studio (Gemini Free API Key)** — `OpenCode` തിരഞ്ഞെടുത്ത് https://aistudio.google.com/apikey key ചേർത്താൽ മതി.
  3. **GitHub Copilot Free** / **Offline Local Models** (Gemma / Qwen ഫോണിൽ തന്നെ).
- **ശ്രദ്ധിക്കുക:** **Claude Code** ഉപയോഗിക്കാൻ Paid **Claude Pro / Max** subscription വേണം. Free Claude അക്കൗണ്ടിൽ login ചെയ്യുമ്പോൾ paste ചെയ്യാനുള്ള code വരില്ല!

---

## സ്റ്റെപ്പ് 1: APK ഇൻസ്റ്റാൾ ചെയ്യുക
1. നിങ്ങൾക്ക് ലഭിച്ച **`buddy-malayalam.apk`** ഫോണിലേക്ക് ഡൗൺലോഡ് ചെയ്യുക.
2. APK ഫയൽ ടാപ്പ് ചെയ്യുക. "Unknown apps" അനുമതി ചോദിച്ചാൽ **Allow** ചെയ്യുക.
3. Google Play Protect മുന്നറിയിപ്പ് കാണിച്ചാൽ **More details → Install anyway** ടാപ്പ് ചെയ്യുക (ഓപ്പൺ സോഴ്‌സ് custom build ആയതുകൊണ്ടാണ്).

> **Android 13/14/15/16-ൽ "Restricted setting" വന്നാൽ:**
> Settings → Apps → **Buddy** → മുകളിലെ വലതുവശത്തുള്ള **⋮** (മൂന്ന് കുത്തുകൾ) → **Allow restricted settings** ടാപ്പ് ചെയ്ത് PIN/Fingerprint നൽകുക. അതിനുശേഷം Accessibility Turn On ചെയ്യാം.

---

## സ്റ്റെപ്പ് 2: Accessibility Service (Phone Control) ഓൺ ചെയ്യുക
1. Buddy തുറന്ന് Setup Guide പിന്തുടരുക.
2. **Accessibility Service** ഓൺ ചെയ്യാനുള്ള ബട്ടൺ ടാപ്പ് ചെയ്യുക.
3. **Installed apps / Downloaded apps** → **Buddy** → **Use Buddy** ഓൺ ചെയ്യുക.
4. ഇപ്പോൾ Root ഇല്ലാതെ, കമ്പ്യൂട്ടർ ഇല്ലാതെ തന്നെ Buddy-ക്ക് നിങ്ങളുടെ ഫോൺ സ്ക്രീൻ വായിക്കാനും ടാപ്പ് ചെയ്യാനും ടൈപ്പ് ചെയ്യാനും സാധിക്കും.

*(ഐച്ഛികം: **Background Mode** വേണമെങ്കിൽ Settings → Background mode → Wireless debugging വഴി ഒരിക്കൽ pair ചെയ്താൽ, നിങ്ങൾ ഫോൺ ഉപയോഗിക്കുമ്പോൾ തന്നെ Buddy പിന്നിൽ ഒരു രഹസ്യ സ്ക്രീനിൽ ആപ്പുകൾ പ്രവർത്തിപ്പിക്കും.)*

---

## സ്റ്റെപ്പ് 3: Google Gemini Free API Key ചേർക്കുക
1. ബ്രൗസറിൽ [Google AI Studio](https://aistudio.google.com/apikey) തുറന്ന് നിങ്ങളുടെ Google അക്കൗണ്ട് ഉപയോഗിച്ച് **Sign in** ചെയ്യുക.
2. **Create API key** ടാപ്പ് ചെയ്ത് കിട്ടുന്ന API Key കോപ്പി ചെയ്യുക (Free Tier ലഭ്യമാണ്).
3. **Buddy** തുറന്ന് **Settings → Agents and models → Add a connection** പോകുക.
4. ഏറ്റവും മുകളിൽ കാണുന്ന **Google AI Studio** തിരഞ്ഞെടുക്കുക.
5. കോപ്പി ചെയ്ത Gemini API Key പേസ്റ്റ് ചെയ്ത് **Save** ചെയ്യുക.
6. ചാറ്റ് തുടങ്ങുമ്പോൾ **OpenCode / Pi / Hermes** ഏജന്റ് തിരഞ്ഞെടുത്ത് നിങ്ങളുടെ Gemini മോഡൽ (ഉദാഹരണത്തിന് Gemini Flash) സെലക്ട് ചെയ്യുക.

> **API Key ഇല്ലാതെ സൗജന്യമായി ഉപയോഗിക്കണോ?**
> - **OpenCode** ഫ്രീ മോഡലുകൾ അക്കൗണ്ട് ഒന്നുമില്ലാതെ തന്നെ ഉപയോഗിക്കാം.
> - അല്ലെങ്കിൽ **Add a connection → This phone** വഴി Gemma / Qwen ഓഫ്‌ലൈൻ മോഡൽ ഡൗൺലോഡ് ചെയ്യാം.

---

## സ്റ്റെപ്പ് 4: മലയാളം വോയ്‌സ് ശരിയാക്കുക
1. ഫോണിന്റെ **Settings → System / General management → Language & input → Text-to-speech output** തുറക്കുക.
2. **Google Speech Services** തിരഞ്ഞെടുത്ത് Malayalam (India) വോയ്‌സ് ഡൗൺലോഡ് ചെയ്തിട്ടുണ്ടെന്ന് ഉറപ്പാക്കുക.
3. Buddy-ക്കുള്ളിൽ **Settings → Voice** വഴി `മലയാളം (ml-IN)` തിരഞ്ഞെടുക്കുക.

---

## ഉപയോഗിക്കാവുന്ന ഉദാഹരണ കമാൻഡുകൾ (മലയാളത്തിലും Manglish-ലും)
- `"ബാറ്ററി എത്ര ശതമാനമുണ്ട്?"`
- `"രാഹുലിന് WhatsApp-ൽ ഞാൻ 10 മിനിറ്റിനുള്ളിൽ എത്തും എന്ന് മെസ്സേജ് അയക്ക്"`
- `"രാവിലെ 7 മണിക്ക് ഒരു അലാറം വെക്ക്"`
- `"YouTube തുറന്ന് പുതിയ മലയാളം പാട്ടുകൾ പ്ലേ ചെയ്യ്"`
- `"Amazon-ൽ 2000 രൂപയിൽ താഴെയുള്ള നല്ല earbuds തിരഞ്ഞ് കാർട്ടിൽ ചേർക്ക്"`
- `"Dark mode എങ്ങനെ ഓൺ ചെയ്യാം എന്ന് എനിക്ക് കാണിച്ചു തരൂ"`
- `"WhatsApp-ൽ അമ്മയുടെ മെസ്സേജ് വന്നാൽ 'ഞാൻ ഡ്രൈവിംഗിലാണ്, പിന്നെ വിളിക്കാം' എന്ന് മറുപടി അയക്ക്"`

> **സുരക്ഷാ കുറിപ്പ്:** മെസ്സേജ് അയക്കുന്നതിനോ, പണമടയ്ക്കുന്നതിനോ, ഡിലീറ്റ് ചെയ്യുന്നതിനോ, പോസ്റ്റ് ചെയ്യുന്നതിനോ മുൻപ് Buddy എപ്പോഴും നിങ്ങളുടെ **അനുമതി (Approve / Deny)** ചോദിക്കും.
