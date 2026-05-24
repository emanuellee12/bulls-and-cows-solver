# Bulls & Cows — Automatic Solver

An automatic solver for the Bulls & Cows code-guessing game, implemented in Java.

---

## How it works

The solver uses a two-phase algorithm:

- **Phase 1 — Digit identification:** Systematically determines which digits appear in the secret code
- **Phase 2 — Position probing:** Locates the exact position of each digit using targeted guesses

Tested for codes of length 2 through 6 digits. The program also computes the average number of guesses per code length to evaluate algorithm efficiency.

---

## About the game

Bulls & Cows is a code-guessing game where the player tries to guess a secret number. After each guess, the game responds with:
- **Bulls** — correct digit in the correct position
- **Cows** — correct digit in the wrong position

---

## Technologies

`Java` `OOP` `Algorithm Design`
