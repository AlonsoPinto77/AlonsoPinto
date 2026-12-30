# Sergio Alonso Pinto Calderon — Compose Multiplatform Web Portfolio

Minimalist, responsive portfolio built 100% in **Kotlin** using **Compose Multiplatform (`wasmJs`)** and styled with a **Samsung One UI 8** inspired OLED Dark Mode + Cobalt Blue palette (including a Light Mode toggle).

## Features
- **One UI 8 Design Language:** High-curvature rounded cards (`26.dp`), OLED black background, cobalt blue accents, and comfortable dark/light mode toggle.
- **Interactive Project Cards:** Click any project card to smoothly expand its technical challenge and key contributions.
- **Filterable Tech Stack:** Filter skills by category (`UI & Architecture`, `Languages & Core`, `Async, DI & Data`, `Hardware & Enterprise`, `Leadership & AI`).
- **Clickable Contact Table & Education Card:** Direct links to email, phone, LinkedIn, and university website.
- **Responsive Layout:** Adapts automatically between desktop 2-column grids and mobile single-column views.

## Requirements
- **JDK 17 or 21**
- **IntelliJ IDEA** or **Android Studio** (recommended) or Gradle 8.11+

## Run Locally
1. Open this folder in **IntelliJ IDEA** or **Android Studio** and let Gradle sync (this automatically sets up the Gradle wrapper if needed).
2. Run the development server:
   ```bash
   ./gradlew :composeApp:wasmJsBrowserDevelopmentRun
   ```
   *(If you don't have `./gradlew` yet, run `gradle wrapper` once or run `gradle :composeApp:wasmJsBrowserDevelopmentRun` directly.)*
3. Your browser will open automatically at `http://localhost:8080`.

## Build Static Output for Hosting (Vercel / Netlify / Cloudflare / GitHub Pages)
```bash
./gradlew :composeApp:wasmJsBrowserDistribution
```
The static production files (`index.html`, `composeApp.js`, `.wasm` files) will be generated in:
```
composeApp/build/dist/wasmJs/productionExecutable/
```
Upload that folder to any static hosting provider.

## Automatic Deployment with GitHub Pages
This project includes `.github/workflows/deploy.yml`:
1. Push this project to a GitHub repository on the `main` branch.
2. Go to **Repository Settings → Pages → Build and deployment → Source** and select **GitHub Actions**.
3. Every push to `main` will automatically compile the Wasm bundle and publish your portfolio.
