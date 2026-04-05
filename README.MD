# Forge Mod Base Template (1.20.1)

This project is a minecraft mod made following this [Tutorial](https://www.youtube.com/watch?v=55qUIf3GMss&list=PLKGarocXCE1H9Y21-pxjt5Pt8bW14twa-)
made by [Kaupenjoe](https://solo.to/kaupenjoe)
---

## 📦 Project Info

- **Minecraft Version:** 1.20.1
- **Mod Loader:** Forge
- **Mappings Channel:** Parchment
- **Java Version:** 17 (recommended for 1.20.1)

---

## 🌱 Branch mod-template Purpose
The branch called **mod-template** is intended to serve as a reusable **base configuration** for future mods.

This branch contains:

- Preconfigured Forge environment
- Parchment mappings setup
- Gradle configuration ready to build
- Basic mod structure

When creating a new mod:

1. Clone or fork this repository
2. Create a new branch for your mod
3. Update the required properties

⚙️ Required Changes for New Mods

in ```gradle.properties```

Change these values:

```
mod_id=your_mod_id
mod_name=Your Mod Name
mod_authors=YourName
mod_description=Short description of the mod
```
---

## 🛠 Build the Mod

Build the project using Gradle:

```bash
./gradlew build
```

The generated mod `.jar` will be located in:

```
build/libs/
```

---

## ▶️ Run Client in Development

To run Minecraft with the mod in development:

```bash
./gradlew runClient
```

---

## 📂 Project Structure

```
src/
 ├── main/
 │   ├── java/
 │   │  └── net/
 │   │      └── your/package/modid/
 │   └── resources/
 │       ├── META-INF/mods.toml
 │       └── assets/modid/
```

---