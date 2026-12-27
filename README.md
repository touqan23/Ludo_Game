# Ludo — Expectiminimax AI Project

A stochastic two-player **Ludo** game implementation featuring an **Expectiminimax** AI agent with configurable search depth and optional search-tree diagnostics, developed for the **Intelligent Search Algorithms** practical course at the Faculty of Information Technology Engineering, Damascus University[cite: 7, 8, 9, 10].

## Overview
Unlike deterministic two-player board games solved by standard Minimax, Ludo introduces chance nodes through dice rolls—including bonus turns on rolling a `6` (up to three consecutive times) and extra turns upon capturing an opponent piece[cite: 9, 10]. This project models Ludo as a state-space search problem where the computer alternates turns against a human player (with an optional extension note in the spec for 4-player AI simulation)[cite: 9, 10, 11].

## Game Rules & Mechanics
- **Players & Goal:** Two-player mode moving all four pieces per player from base to the central home/goal slots first[cite: 9].
- **Entering Play:** Requires rolling a `6` to move a piece from base to the starting square[cite: 9].
- **Movement & Blockades:** Pieces advance `1–6` steps along their track; single pieces can be jumped, while two or more opponent pieces on the same square form a blockade (wall) unless captured/displaced by a landing rule as specified[cite: 9].
- **Safe Squares & Captures:** Colored safe squares protect pieces from capture; landing on an opponent sends that piece back to base and grants an extra turn[cite: 9].
- **Home Entry:** Pieces enter the deepest available slot in their own finish lane[cite: 9].
- **Action & Chance Modeling:** Sequences of dice rolls (e.g., `6 -> 6 -> 2`) form compound stochastic outcomes whose probability distribution must be computed accurately rather than assumed uniform[cite: 10, 11].

## Search Formulation & AI
- **State Space:** Defines state representation, transition function, cost, initial state, and terminal/goal condition[cite: 10].
- **Board Rendering:** Readable text/grid board output (GUI is not required by the course specification)[cite: 10, 11].
- **Expectiminimax Agent:** Evaluates candidate moves at a user-selected `depth` using `MAX`, `MIN`, and `CHANCE` nodes, always calling the heuristic from the computer's perspective[cite: 10].
- **Heuristic:** Balances advancing pieces toward home, preserving pieces on safe squares, avoiding risk near the finish, and capturing opponent pieces[cite: 10, 11].
- **Diagnostics Mode:** Optional startup flag to print visited node counts, selected heuristic value, and per-node operations during search[cite: 10].

## Project Structure & Deliverables
- Source code and game/search modules (organized by team responsibilities)[cite: 10, 12].
- `README.md` (this file).
- Course submission artifacts (as required by the lab instructions):
  - Printed non-colored PDF report (architecture sketch/division photo, formulation, algorithm explanation, results & comparison, individual contributions)[cite: 11, 12].
  - Sequential plain-text code file with comments (named in Arabic with student names and section, unarchived)[cite: 12].

## Academic Integrity Note
This repository documents coursework prepared in accordance with the course honor code and lab guidelines[cite: 12].
