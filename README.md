# 🌻 Plants vs. Zombies — Garden Deluxe Edition

**Group 35 | Object-Oriented Programming — Java**

![Java](https://img.shields.io/badge/Java-21-orange)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-green)
![Tests](https://img.shields.io/badge/Tests-29%2F29%20Passed-brightgreen)
![Version](https://img.shields.io/badge/Edition-Garden%20Deluxe-blue)

## 1. Project Overview

Plants vs. Zombies — Garden Deluxe Edition is an educational
tower defense game developed by Group 35 using Java.

The project demonstrates Object-Oriented Programming concepts
through plant systems, zombie systems, combat mechanics,
graphical interfaces and animation effects.

The game uses Java Swing and Java 2D without external
game engines or additional libraries.

## 2. Main Features

- 5 × 9 garden battlefield.
- Sunflower and Peashooter.
- Normal Zombie and Conehead Zombie.
- Sun resource management.
- Projectile movement and collision detection.
- Zombie movement and plant attacks.
- Plant and zombie animations.
- Projectile trails and collision particles.
- Floating damage numbers.
- Sun production effects.
- Plant placement preview.
- Cell highlighting.
- Battle progress bar.
- Start, Pause, Resume and Restart.
- Keyboard shortcuts.
- Victory and Game Over screens.

## 3. Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Java Swing | Graphical user interface |
| Java 2D | Graphics and animation |
| ArrayList | Object management |
| Git | Version control |
| GitHub | Team collaboration |
| Visual Studio Code | Development environment |

## 4. Installation and Execution

### Requirements

- JDK 21
- Git
- Visual Studio Code
- Extension Pack for Java

### Clone the repository

```powershell
git clone https://github.com/bizos526/PlantsVsZombies-OOP-Group35.git
cd PlantsVsZombies-OOP-Group35
git switch main
```

### Compile and run

```powershell
javac --release 21 -encoding UTF-8 -d out (Get-ChildItem src/*.java).FullName

if ($LASTEXITCODE -eq 0) {
    java -cp out GameFrame
}
```

Alternatively, open GameFrame.java and run its main method
using Visual Studio Code.

Make sure VS Code and the terminal use compatible Java versions.

## 5. How to Play

1. The player starts with 50 Sun.
2. Place a Sunflower and press Start.
3. Collect Sun automatically from Sunflowers.
4. Purchase Peashooters to defend the garden.
5. Protect all five lanes from zombies.
6. Defeat all eight zombies to win.

### Controls

| Input | Action |
|---|---|
| Mouse click | Select or place a plant |
| 1 | Select Sunflower |
| 2 | Select Peashooter |
| P | Pause / Resume |
| Start | Start the game |
| Pause / Resume | Pause or continue |
| Restart | Reset the game |

### Plant Information

| Plant | Cost | Health | Ability |
|---|---:|---:|---|
| Sunflower | 50 | 100 | Produces 25 Sun |
| Peashooter | 100 | 100 | Shoots projectiles |

### Zombie Information

| Zombie | Total Health | Ability |
|---|---:|---|
| Normal Zombie | 200 | Walks and attacks plants |
| Conehead Zombie | 570 | Cone absorbs damage first |

### Game Rules

- Sunflower produces 25 Sun every 100 ticks.
- Peashooter shoots every 50 ticks.
- Each projectile deals 20 damage.
- The game updates every 30 milliseconds.
- Six Normal Zombies and two Conehead Zombies appear.
- Victory: defeat all eight zombies.
- Defeat: a zombie reaches the left edge.
- Players cannot plant on occupied cells.
- Players cannot plant without sufficient Sun.
- Players cannot plant while the game is paused.

Actual timing may vary depending on Swing Timer scheduling.

## 6. Project Structure

```text
PlantsVsZombies-OOP-Group35/
│
├── src/
│   ├── Damageable.java
│   ├── Plant.java
│   ├── Sunflower.java
│   ├── Peashooter.java
│   ├── Zombie.java
│   ├── NormalZombie.java
│   ├── ConeheadZombie.java
│   ├── Projectile.java
│   ├── GameController.java
│   ├── GamePanel.java
│   ├── GameFrame.java
│   ├── GardenArt.java
│   ├── GardenBackdrop.java
│   ├── HitEffect.java
│   └── SunEffect.java
│
├── tests/
│   └── GameSmokeTest.java
│
├── docs/
├── .vscode/
├── .gitignore
└── README.md
```

## 7. Class Responsibilities

| Class / Interface | Responsibility |
|---|---|
| Damageable | Defines damage-related behavior |
| Plant | Abstract parent class for plants |
| Sunflower | Produces Sun |
| Peashooter | Creates projectiles |
| Zombie | Abstract parent class for zombies |
| NormalZombie | Standard zombie behavior |
| ConeheadZombie | Armor and damage absorption |
| Projectile | Movement and collision detection |
| GameController | Game state and simulation |
| GamePanel | Rendering and user interaction |
| GameFrame | Main window and control buttons |
| GardenArt | Character and projectile graphics |
| GardenBackdrop | Garden background graphics |
| HitEffect | Collision and floating damage effects |
| SunEffect | Sun production animation |

## 8. OOP Concepts

### Encapsulation

Private attributes protect object state.
Getter methods provide controlled access to data.

Examples: health, position, cost, speed and game state.

### Inheritance

```text
Plant
├── Sunflower
└── Peashooter

Zombie
├── NormalZombie
└── ConeheadZombie
```

Child classes reuse common attributes and methods
from their parent classes.

### Abstraction

Plant and Zombie are abstract classes that define
common state and behavior for their subclasses.

### Polymorphism

Different plant objects can be stored in List<Plant>.

Calling update() executes the implementation belonging
to the actual object.

ConeheadZombie overrides takeDamage() to implement
armor absorption.

### Interface

Damageable defines:

```java
void takeDamage(int dmg);
boolean isDead();
```

Both Plant and Zombie implement Damageable.

Projectile can deal damage through the Damageable interface.

### Generics and Collections

The project uses:

- List<Plant>
- List<Zombie>
- List<Projectile>
- List<HitEffect>
- List<SunEffect>

### Exception Handling

Invalid plant placement is handled using
exceptions and try-catch statements.

### SOLID Principles

The project applies the idea of Single Responsibility
by separating game management, rendering, character graphics
and visual effects.

The design does not claim complete SOLID compliance.
Some instanceof checks and dependencies remain
to keep the educational implementation simple.

## 9. Game Execution Flow

```mermaid
flowchart TD
    A[GameFrame.main] --> B[Create GameController]
    B --> C[Create GamePanel]
    C --> D[Player presses Start]
    D --> E[Swing Timer]
    E --> F[GameController.updateGame]
    F --> G[Update effects]
    G --> H[Spawn zombies]
    H --> I[Update plants]
    I --> J[Produce Sun or shoot]
    J --> K[Move projectiles and check collisions]
    K --> L[Move zombies or attack plants]
    L --> M[Remove dead objects]
    M --> N[Check win or lose]
    N --> O[Repaint game]
    O --> P{Game running?}
    P -->|Yes| E
    P -->|No| Q[Stop Timer]
```

## 10. Team Responsibilities

| Member | Main Responsibility |
|---|---|
| Hải Đăng - bizos526 | Plant system, integration and Deluxe graphics |
| ThanhNgo111 | GUI and GameController |
| Phat1102 | Zombie and combat system |

### Member 1 — Plant System and Integration

Original files:

- Plant.java
- Sunflower.java
- Peashooter.java

Additional Garden Deluxe files:

- GardenArt.java
- GardenBackdrop.java
- HitEffect.java
- SunEffect.java

### Member 2 — GUI and Game Controller

Files:

- GameFrame.java
- GamePanel.java
- GameController.java

Major changes during integration and upgrade:

- Game loop and zombie spawning.
- Combat coordination and game state.
- Plant placement validation.
- Improved graphical interface.
- Animation and effect management.
- Pause and Resume.
- Keyboard input.
- Victory and Game Over screens.

### Member 3 — Zombie and Combat System

Files:

- Damageable.java
- Zombie.java
- NormalZombie.java
- ConeheadZombie.java
- Projectile.java

Major changes during integration:

- Added zombie attack behavior.
- Added attack damage and attack interval.
- Simplified armor damage handling.
- Improved projectile target selection.

The combat classes were not modified during
the Garden Deluxe graphics upgrade.

Responsibilities are based on the original feature
branches and subsequent integration work.

## 11. Garden Deluxe Upgrade

### New files

- GardenArt.java
- GardenBackdrop.java
- HitEffect.java
- SunEffect.java

### Modified files

- GameController.java
- GamePanel.java
- GameFrame.java

### Upgrade Summary

| Feature | Original | Garden Deluxe |
|---|---|---|
| Basic graphics | Yes | Yes |
| Character animations | No | Yes |
| Decorative garden | No | Yes |
| Projectile trails | No | Yes |
| Collision effects | No | Yes |
| Floating damage | No | Yes |
| Sun effects | No | Yes |
| Plant preview | No | Yes |
| Battle progress bar | No | Yes |
| Pause / Resume | No | Yes |
| Keyboard shortcuts | No | Yes |
| Enhanced result screens | No | Yes |

The original integrated gameplay mechanics,
plant prices and combat statistics are preserved.

## 12. Testing

Compile and execute the automated tests:

```powershell
javac --release 21 -encoding UTF-8 -d out (Get-ChildItem src/*.java).FullName (Get-ChildItem tests/*.java).FullName

if ($LASTEXITCODE -eq 0) {
    java -Djava.awt.headless=true -cp out GameSmokeTest
}
```

Recorded result after the Garden Deluxe upgrade:

```text
All 29 checks passed.
```

The original automated tests cover core game logic.
Additional manual testing is required for graphical effects,
keyboard shortcuts and Pause / Resume.

## 13. Debugging Guide

| Action | Entry Point |
|---|---|
| Start application | GameFrame.main() |
| Start game | GamePanel.startGame() |
| Plant a plant | GameController.plantAt() |
| Update game | GameController.updateGame() |
| Produce Sun | Sunflower.produceSun() |
| Shoot projectile | Peashooter.shoot() |
| Check collision | Projectile.checkHit() |
| Zombie attack | Zombie.attack() |
| Render graphics | GamePanel.paintComponent() |
| Pause / Resume | GamePanel.togglePause() |
| Restart | GamePanel.restartGame() |

VS Code debugging shortcuts:

- F5: Start debugging / Continue.
- F10: Step Over.
- F11: Step Into.
- Shift + F11: Step Out.

## 14. Git Branches

| Branch | Purpose |
|---|---|
| main | Official integrated version |
| feature/plants | Original plant system |
| feature/zombies | Original combat system |
| feature/gui | Original graphical interface |
| integration/game | Integrated game |
| feature/garden-ui | Garden Deluxe upgrade |

## 15. Limitations

- Fixed garden size and zombie spawn order.
- Two plant types and two zombie types.
- No external game engine.
- No sound effects or save system.
- No multiple difficulty levels.
- Floating damage represents nominal projectile damage.
- Pause is managed through the Swing Timer.
- Visual effects stop when the game ends.
- Existing images and UML in docs may describe
  the earlier integrated version.

## 16. Project Information

- Course: Object-Oriented Programming
- Programming Language: Java
- Group: 35
- Edition: Garden Deluxe
- Repository: https://github.com/bizos526/PlantsVsZombies-OOP-Group35

Developed by Group 35 for educational purposes.