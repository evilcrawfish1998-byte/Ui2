# GlassUI — Transparent Widgets & Glass Icon Pack (Samsung Galaxy S24 Ultra)

## What's Inside
1. **4 Smooth Transparent iOS-Style Widgets**:
   - **Glass Clock & Date**
   - **Glass Battery Meter** (S24 Ultra live percentage & charging status)
   - **Glass Focus Note** (editable right from the app)
   - **Glass Calendar Strip**
   - Switch all widgets instantly between **Ultra Clear**, **Frosted iOS**, and **Smoked Dark** glass!
2. **Transparent iPhone-Style Icon Pack (Good Lock Theme Park Ready)**:
   - 20 custom high-res (`192x192`) frosted-glass app icons + universal transparent glass squircle mask (`iconback`, `iconmask`, `iconupon`) so **every app** on your phone gets the transparent glass look.
   - Works directly inside **Samsung Good Lock → Theme Park → Icon → Create New → Iconpack → GlassUI**, plus Nova, Lawnchair, Niagara, and Smart Launcher.
3. **100% Google Play Protect & Play Store Compliant**:
   - Targets **Android 15 (API 35)**, **zero permissions** (no internet, no storage, no overlay, no accessibility, no `QUERY_ALL_PACKAGES`), R8 code shrinking enabled, and includes `PRIVACY_POLICY.md` + `play_store_assets/play_store_icon_512.png`.

---

## How to Get Your Direct-Install `.apk` & Play Store `.aab` (No Android Studio Needed!)
Because compiling Android binaries requires the Android SDK, this project includes an automatic **GitHub Actions cloud builder** (works right from your S24 Ultra browser or PC):

1. Unzip `GlassUI_S24Ultra_Android_Project.zip`.
2. Create a new repository on [GitHub](https://github.com/new) and upload all files from the `GlassUI_S24Ultra` folder (keep the `.github/workflows/build-release.yml` file).
3. Open the **Actions** tab in your GitHub repo and wait ~2 minutes for **"Build GlassUI APK & Play Store AAB"** to finish.
4. Click the completed run → download **`GlassUI-S24Ultra-Install-and-PlayStore`**.
5. Inside that download you'll get:
   - **`GlassUI-S24Ultra-Install.apk`** → Tap directly on your S24 Ultra to install!
   - **`GlassUI-S24Ultra-PlayStore.aab`** → Upload directly to Google Play Console!

> **Note on Google Play Protect:** When you sideload *any* brand-new APK before it is published on Google Play, Android shows a standard "Unrecognized app" prompt. Once you upload `GlassUI-S24Ultra-PlayStore.aab` to Google Play Console (with Play App Signing enabled and your own permanent keystore), Google Play Protect automatically verifies and trusts it.

---

## How to Apply the Transparent Icon Pack in Samsung Good Lock
1. Open **GlassUI** → tap the **Glass Icons** tab → tap **Open Good Lock Theme Park** (or open **Good Lock → Theme Park** manually).
2. Tap **Icon** (bottom bar) → **Create New**.
3. Tap **Iconpack** at the top → select **GlassUI**.
4. Tap the **Save** icon (top right), name it `GlassUI`, and tap **Apply**!
