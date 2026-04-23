# slotmachine-new

A tiny Java Swing slot machine game. Click **SPIN** to play, **RESET** to start over.

## Classes

| Class | Responsibility |
| --- | --- |
| `SlotMachine` | Entry point; launches the Swing UI on the EDT. |
| `SlotMachineFrame` | `JFrame` with three reel labels, status/balance labels, and Spin/Reset buttons. |
| `Reel` | A single reel with a fixed symbol set and a `spin()` method. |
| `GameLogic` | Tracks balance and computes payouts (3-of-a-kind: 10x bet, pair: 2x bet). |

## Requirements

- JDK 11+ (tested on OpenJDK 17)

## Build & Run

```bash
javac -d out src/*.java
java -cp out SlotMachine
```

The window starts with a balance of 100 and a bet of 10 per spin.
