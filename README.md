<!-- Run Booster README.md -->
<p align="center">
  <img src="https://github.com/user-attachments/assets/e693584d-963a-4896-b05a-fbce8ec17d76" 
       alt="Run Booster Banner" 
       width="100%" 
       style="border-radius: 15px; box-shadow: 0 0 20px rgba(0,0,0,0.2);" />
</p>

<h1 align="center">🏃‍♂️ <b>Run Booster</b></h1>
<p align="center"><i>A fast-paced, retro-inspired 2D platformer built for fun and challenge.</i></p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/a8a331d6-d34d-42e8-8de8-1496afd8c9f5" 
       alt="Run Booster Icon" 
       width="180" 
       height="180" 
       style="border-radius: 25px;" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-blue?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/Engine-Custom%20Engine-success?style=for-the-badge" />
  <img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge" />
  <img src="https://img.shields.io/github/stars/yourusername/run_booster?style=for-the-badge&color=yellow" />
</p>

---

## 🧩 About the Game

**Run Booster** is a **2D side-scrolling platformer** inspired by *Super Mario*, where you control **Booster** — a fearless runner collecting coins, dodging enemies, and boosting through challenging levels.

> Built using modern **object-oriented programming**, smooth **game physics**, and **pixel-perfect visuals**, Run Booster delivers an engaging retro experience with a modern twist.

### ✨ Highlights

- 🕹️ Classic jump, run, and boost mechanics  
- 💨 Speed boost with energy effects  
- 🪙 Scoring and level progression  
- 🎵 Retro background music and sound effects  
- 🎨 Custom pixel art and smooth animations  

---

## 🎮 Gameplay Preview

<p align="center">
  <img src="https://github.com/user-attachments/assets/e74aae74-4429-48ce-8103-da00cce643cb" width="90%" alt="Gameplay 1" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/64a4f657-3279-4b57-aa35-885a813d5e1b" width="90%" alt="Game Over Screen" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/2cf7243d-db8e-4c4a-a788-67166a589882" width="90%" alt="Level Complete" />
</p>

---

## ⚙️ Features

✅ **Responsive Controls:** Smooth motion and instant jump feedback  
✅ **Dynamic Boost:** Temporary speed multiplier with visual trail  
✅ **Custom Physics Engine:** Gravity and collision implemented manually  
✅ **Retro Soundtrack:** Pixel-era background music  
✅ **Expandable Design:** Easy to add levels, enemies, or mechanics  

---

## 🧰 Tech Stack

| Component | Technology |
|------------|-------------|
| **Language** | Java (JDK 17+) |
| **Graphics** | JavaFX / AWT / Processing |
| **IDE** | Visual Studio Code / IntelliJ IDEA |
| **Version Control** | Git & GitHub |
| **Build System** | Manual / Maven (optional) |

---

## 🕹️ How to Run

### 🧭 Step 1 — Clone the Repository

```bash
git clone https://github.com/<your-username>/run_booster.git
cd run_booster
```

### 🧱 Step 2 — Compile & Run (Java)

```bash
javac src/*.java -d out
java -cp out Main
```

### ▶️ Step 3 — Or Run via VS Code

- Open the project folder  
- Install **Java Extension Pack**  
- Open `Main.java`  
- Click **Run ▶️** at the top-right corner  

---

## 🎯 Controls

| Key | Action |
|-----|--------|
| ⬅️ / ➡️ | Move left / right |
| ⬆️ | Jump |
| Space | Boost |
| Esc | Pause / Quit |

---

## 📂 Folder Structure

```
run_booster/
│
├── assets/               # Sprites, backgrounds, sound effects
├── src/                  # Source code files
│   ├── Main.java
│   ├── Player.java
│   ├── Level.java
│   └── GameEngine.java
├── out/                  # Compiled output (generated)
├── README.md
└── LICENSE
```

---

## 🧠 Game Design Overview

### 🔄 Core Logic
- Game loop runs at **60 FPS** for smooth gameplay  
- Uses **bounding-box collision detection**  
- Implements **gravity**, **friction**, and **momentum-based jump**

### ⚡ Boost Mechanic
- Temporary speed multiplier (1.5× for 3 seconds)  
- Triggered by spacebar  
- Includes **particle trail** + **audio cue**

---

## 🔧 Requirements

| Tool | Version |
|------|----------|
| **Java JDK** | 17 or higher |
| **VS Code / IntelliJ** | Latest |
| **Git** | Installed globally |

---

## 🚧 Roadmap

- [ ] Enemy AI & Boss Fights  
- [ ] Health Bar System  
- [ ] Parallax Background Layers  
- [ ] Cloud Save + Leaderboard  
- [ ] Android Build (Mobile Support)  

---

## 🧑‍💻 Developer

**👤 Minhaj Mahmud**  
💼 Software Engineer & Game Developer  
📧 [mahmudminhaj2003@gmail.com](mailto:mahmudminhaj2003@gmail.com)  
🌐 [Portfolio](https://your-portfolio-link.com)  
🐙 [GitHub](https://github.com/<your-username>)

---

## 🤝 Contributing

1. **Fork** the repo  
2. Create a new branch  
   ```bash
   git checkout -b feature/new-feature
   ```
3. **Commit** your work  
   ```bash
   git commit -m "Add new feature"
   ```
4. **Push** and open a Pull Request  

---

## 🧾 License

This project is licensed under the **MIT License** — see [LICENSE](LICENSE) for details.

---

## ⭐ Support

If you enjoy **Run Booster**, please ⭐ the repository!  
Your support helps the game grow and inspires future updates 🚀  

> _“Run fast, jump higher, and keep boosting!”_
