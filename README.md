# CSC272 — Simplified Microwave

A Java class that simulates a microwave control panel with four buttons, each
implemented as a method.

## Problem

Design and implement a class that simulates a microwave control panel with four
buttons:

1. Increase the time by 30 seconds.
2. Switch between power levels 1 and 2.
3. A start button — prints `Cooking for ... seconds at level ...`.
4. A reset button.

Each button is implemented as a method, and `main` tests all four buttons in
meaningful combinations with clear messages describing each operation.

## Buttons (methods)

| Button | Method | What it does |
|--------|--------|--------------|
| +30 seconds | `addThirtySeconds()` | Adds 30 seconds to the timer |
| Power | `togglePowerLevel()` | Switches power level between 1 and 2 |
| Start | `start()` | Prints `Cooking for N seconds at level L` |
| Reset | `reset()` | Clears the timer and returns power to level 1 |

## Project layout

```
CSC272-Microwave/
├── .project        # Eclipse project metadata
├── .classpath      # Eclipse build path (src -> bin, default JRE)
├── README.md
└── src/
    └── Microwave.java
```

## How to compile and run (command line)

From inside the project folder:

```bash
javac src/Microwave.java -d bin
java -cp bin Microwave
```

## How to open in Eclipse

**File → Import → Git → Projects from Git → Clone URI**, paste this repo's URL,
and Eclipse will detect the `.project` file and import it as a ready-to-run Java
project. Then right-click `Microwave.java` → **Run As → Java Application**.

## Example output

```
--- Test 1: heat something quickly on low power ---
[+30s button] Time is now 30 seconds.
[+30s button] Time is now 60 seconds.
[Start button] Cooking for 60 seconds at level 1.

--- Test 2: reset, then cook longer on high power ---
[Reset button] Cleared. Time: 0 seconds, Power level: 1.
[+30s button] Time is now 30 seconds.
[+30s button] Time is now 60 seconds.
[+30s button] Time is now 90 seconds.
[Power button] Power level switched to level 2.
[Start button] Cooking for 90 seconds at level 2.

--- Test 3: toggling power back to level 1 ---
[Power button] Power level switched to level 1.
[Start button] Cooking for 90 seconds at level 1.

--- Test 4: pressing start with no time set ---
[Reset button] Cleared. Time: 0 seconds, Power level: 1.
[Start button] No time set - nothing to cook.
```
