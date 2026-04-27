# 🎮 War Card Game (Java GUI Project)

## 📌 Overview

This project is a **desktop-based War Card Game** developed in **Java**, combining **Object-Oriented Programming (OOP)** principles with a **Graphical User Interface (GUI)** built using Java Swing.

The application simulates the classic _War card game_, focusing on clean architecture, separation of concerns, and interactive user experience.

---

## ✨ Key Highlights

- 🧠 Strong use of **OOP design principles**
- 🎨 Interactive and user-friendly **GUI**
- 🔄 Clear separation between **frontend and backend logic**
- 💾 Persistent **save/load game system**
- 🃏 Realistic card mechanics with full deck implementation

---

## 🚀 Features

- 🃏 Standard 52-card deck system
- 👥 Player vs Player gameplay
- ⚔️ WAR mechanic implementation
- 💾 Save and resume game functionality
- 📖 "How to Play" and "About" sections
- 🎨 Visual card rendering and UI components

---

## 🏗️ Architecture

The project is structured using a **modular design approach**:

- **Frontend Layer (GUI)**  
  Handles user interaction, rendering, and event handling

- **Backend Layer (Game Logic)**  
  Handles game rules, card distribution, and game state

This separation improves **readability, scalability, and maintainability**.

---

## 🛠️ Technologies

- **Java**
- **Java Swing (GUI Framework)**
- **OOP Concepts**
  - Encapsulation
  - Inheritance
  - Abstraction
  - Modularity

---

## 📂 Project Structure

GameFinal/
│
├── src/
│ ├── frontEnd/ # GUI components (MainGUI, About, HowToPlay)
│ ├── modelBackendPart/ # Game logic (Deck, Player, Game, etc.)
│ ├── Cards/ # Card images
│ ├── Images/ # UI assets
│
├── bin/ # Compiled files
├── saved-game.txt # Saved game state

---

## ▶️ Getting Started

### 🔹 Run Executable

WarGameFinal.exe

### 🔹 Run from Source

1. Open project in IntelliJ IDEA / Eclipse
2. Navigate to:
   src/frontEnd/MainGUI.java
3. Run the application

---

## 🎮 Gameplay Logic

- Each player draws one card per round
- The higher card wins and collects both cards
- If both cards are equal → **WAR is triggered**
- The game continues until one player owns all cards

---

## 💾 Data Persistence

The game state is stored locally in:
saved-game.txt
This allows players to resume the game from where they left off.

---

## 📈 Learning Outcomes

Through this project, I gained experience in:

- Designing **interactive GUI applications**
- Applying **OOP principles in practice**
- Structuring projects with **clean architecture**
- Managing **state and file operations**
- Debugging and improving **user interaction flow**

---

## 👨‍💻 Author

Elif Nehir Özer

---

## 📬 Contact

You can reach me via:

- LinkedIn: https://www.linkedin.com/in/elif-nehir-özer-53207b405/?lipi=urn%3Ali%3Apage%3Ad_flagship3_profile_view_base_contact_details%3B9%2FHV9BxjQ4qnAR43IKxtaw%3D%3D
- Email: riverozrrr@gmail.com

---

## ⚠️ Disclaimer

This project was developed for educational purposes to demonstrate programming and software design concepts.
