# 🏴 Treasure Hunt Adventure Game (Java)

A fun and interactive **console-based Treasure Hunt Adventure Game** developed using **Java**. Players explore a hidden map, collect rewards, avoid traps, and search for the hidden treasure before running out of health or energy.

This project demonstrates **Core Java**, **Object-Oriented Programming (OOP)**, **Collections**, **Randomization**, **Game Logic**, and **Console Application Development**.

---

## 📌 Features

### 🎮 Multiple Difficulty Levels

- 🟢 Easy (5 × 5 Map | 20 Energy)
- 🟡 Medium (7 × 7 Map | 25 Energy)
- 🔴 Hard (10 × 10 Map | 30 Energy)

---

### 🗺 Hidden Treasure Map

- Explore an unknown map.
- Hidden cells are displayed as `?`
- Explored cells become `.`
- Current player position is shown as `P`.

---

### 💎 Treasure Hunt

Find the hidden treasure before your health or energy reaches zero.

---

### ⚡ Energy System

- Every move consumes energy.
- Running out of energy ends the game.

---

### ❤️ Health System

Maintain your health while exploring.

Health decreases when:

- ⚠ Trap encountered
- 💀 Mystery Box penalty

Health increases when:

- ❤️ Health Pack found

---

### 🎁 Mystery Boxes

Mystery Boxes provide random rewards such as:

- ⭐ Bonus Score
- 🔋 Energy Boost
- ❤️ Health Recovery
- 💀 Trap Damage

---

### 🪙 Coins

Collect coins throughout the map to increase your score.

---

### 🔋 Energy Packs

Energy packs restore lost energy.

---

### 💡 Smart Hint System

Press **H** anytime during gameplay.

Hints include:

- Treasure Direction
- Distance from Treasure
- Nearby/Far Status

---

### 🎒 Inventory System

Tracks collected items:

- Coins
- Energy Packs

---

### 📜 Move History

Records every movement made by the player.

Example:

```
1. ➡ RIGHT
2. ⬇ DOWN
3. ⬅ LEFT
4. ⬆ UP
```

---

### 🏅 Achievement System

Unlock achievements such as:

- 💎 Treasure Hunter
- 🪙 Coin Collector
- ⚡ Speed Runner

---

### 📊 Game Statistics

Automatically tracks:

- Games Played
- Games Won
- Games Lost
- Win Percentage
- Highest Score

---

### ⏱ Game Timer

Displays the total time taken to finish each game.

Example

```
Time Taken : 34.27 seconds
```

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections (ArrayList)
- Random Class
- Scanner Class
- Console-Based UI
- Eclipse IDE / IntelliJ IDEA / VS Code

---

## 📂 Project Structure

```
TreasureHuntGame/
│
├── TreasureHuntGame.java
├── Player.java
├── GameMap.java
├── Inventory.java
├── HintSystem.java
├── Statistics.java
└── README.md
```

---

## 🚀 How to Run

### Clone Repository

```bash
git clone https://github.com/your-username/TreasureHuntGame.git
```

### Navigate to Project

```bash
cd TreasureHuntGame
```

### Compile

```bash
javac *.java
```

### Run

```bash
java TreasureHuntGame
```

---

## 🎮 Gameplay

1. Launch the game.
2. Choose a difficulty level.
3. Explore the hidden map.
4. Collect coins and energy packs.
5. Open mystery boxes.
6. Avoid traps.
7. Use hints when needed.
8. Find the hidden treasure.
9. View your statistics.
10. Play again or exit.

---

## 🏆 Scoring System

| Action | Points |
|---------|--------|
| Treasure Found | +100 |
| Coin Collected | +20 |
| Energy Pack | +10 |
| Health Pack | +15 |
| Mystery Box Reward | Random |

---

## 🗺 Map Symbols

| Symbol | Meaning |
|---------|----------|
| P | Player |
| ? | Unexplored Cell |
| . | Explored Cell |
| T | Treasure |
| C | Coin |
| E | Energy Pack |
| H | Health Pack |
| X | Trap |
| M | Mystery Box |

---

## 📸 Sample Gameplay

```
=========================================
      🏴 TREASURE HUNT ADVENTURE
=========================================

❤️ Health : 100
⚡ Energy : 20
🏆 Score : 0

 P ? ? ? ?

Move : D

🪙 Coin Collected!

Move : H

Hint:
Treasure is EAST
Treasure is SOUTH

Distance : 3 Cells

Move : S

💎 TREASURE FOUND!

Congratulations!
```

---

## 🧠 Java Concepts Used

- Classes & Objects
- Encapsulation
- Constructors
- Methods
- Loops
- Conditional Statements
- Switch Case
- Arrays (2D Arrays)
- ArrayList
- Random Class
- Scanner Class
- Object-Oriented Programming
- Input Validation
- Game Logic Design

---

## 🎯 Future Enhancements

- 💾 Save High Score using File Handling
- 🌈 Colored Console Output
- 🎵 Sound Effects
- 👥 Multiplayer Mode
- 🧟 Enemy AI
- 🏰 Boss Level
- 🌍 Online Leaderboard
- 🎨 Java Swing GUI Version
- 🖥 JavaFX Version
- 🧩 Multiple Maps
- 💾 Save & Load Game
- 🛒 Shop System
- 🏹 Weapons & Power-ups

---

## 🎓 Learning Outcomes

This project demonstrates practical implementation of:

- Core Java Programming
- Object-Oriented Programming
- Randomized Game Logic
- Data Structures
- Collections Framework
- Console Application Development
- Problem Solving
- User Interaction
- Java Project Organization

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push your branch.
5. Open a Pull Request.

---

## ⭐ Support

If you found this project helpful, please consider giving it a ⭐ on GitHub.

Your support helps improve the project and motivates future updates.

---

## 👨‍💻 Author

**Santosh Turlapati**

B.Tech - Computer Science & Engineering

Java Developer | Full Stack Developer | Open Source Enthusiast
