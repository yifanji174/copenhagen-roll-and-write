# Copenhagen Roll & Write — Desktop Board Game

A Java/JavaFX desktop implementation of the **Copenhagen Roll & Write** board
game (Queen Games, 2019), with a complete rules engine, 2–4 player support,
unit tests and a runnable JAR build.

<p align="center">
  <img src="assets/screenshot.png" width="720"/>
</p>

## Highlights

- **Full game rules** — dice rolling with a white wildcard, tile selection
  with bonuses, tile placement validation (rotation, overlap and support
  checks), window-aware row/column scoring, coat-of-arms rewards, and a
  12-point end-game condition.
- **Five colour-coded special abilities**, each implemented as its own
  action:
  - **Red** — reroll selected dice
  - **Blue** — place the next tile with a window on every square
  - **Purple** — place an extra 1×1 tile (optionally with a window when
    combined with Blue)
  - **Green** — recolour all dice of a chosen colour
  - **Yellow** — reuse a size-4 or size-5 tile that has already been spent
- **Bonus system** that lets players stack unlocked bonuses with the dice
  they rolled to unlock bigger tiles than the dice alone would allow.
- **Special 2-player rule** that halves the single-use tile pool and awards
  both players an initial ability-track advance on game start.
- **Layered architecture** that keeps the JavaFX view decoupled from the
  game engine and model, so the rules are unit-testable without a display.
- **JUnit test suite** covering dice, facade-sheet, player and utility
  classes plus integration-style tile-placement scenarios.
- **Runnable JAR build** (`out/artifacts/game/game.jar`) produced via an
  IntelliJ artifact configuration checked into the repo.

## Architecture

```
src/comp1110/ass2/
├── copenhagen/
│   ├── Main.java                 # JavaFX entry point; wires rules to GUI events
│   ├── controller/
│   │   └── GameEngine.java       # turn order, available tiles, dice state
│   ├── model/
│   │   ├── Player.java           # score, ability tracks, bonus/star usage
│   │   ├── FacadeSheet.java      # the 5x9 building grid; placement + scoring
│   │   ├── Tile.java             # tile name, rotation, window pattern
│   │   ├── Dice.java             # five dice with a white wildcard
│   │   ├── Cube.java             # a single filled square on the facade
│   │   └── Ability.java          # the five special-ability implementations
│   └── utils/
│       ├── ConstantData.java     # tile shapes, ability track layouts, palette
│       ├── GameSettings.java     # per-player-count configuration
│       └── Utils.java            # tile rotation and small helpers
└── gui/                          # JavaFX views (building, dice, library, etc.)
```

The `Main` class registers callbacks on the `GameGUI` (tile selected, tile
placed, confirm, pass, game action, etc.) and translates each event into
calls against `GameEngine` and `Player`, so that none of the game logic
has to reach into the JavaFX scene graph.

## Running

Requires **JDK 17+** and **JavaFX 17+** on the module path.

### From IntelliJ
Open the project, select the `GameTemplate` run configuration, and run.

### From a built JAR
Build the `game` artifact (Build → Build Artifacts → `game` → Build), then:

```bash
java --module-path "$PATH_TO_FX" \
     --add-modules=javafx.base,javafx.controls \
     -jar out/artifacts/game/game.jar
```

Replace `$PATH_TO_FX` with the path to your JavaFX `lib` directory
(for example `/usr/local/openjfx/lib` on Linux).

## Tests

Unit tests live under `test/` and use JUnit 5:

- `test/comp1110/ass2/copenhagen/model/DiceTest.java`
- `test/comp1110/ass2/copenhagen/model/FacadeSheetTest.java`
- `test/comp1110/ass2/copenhagen/model/PlayerTest.java`
- `test/comp1110/ass2/copenhagen/utils/UtilsTest.java`
- `test/d2c/D2CTest.java` — tile selection and placement scenarios

Run them from IntelliJ (right-click `test/` → Run 'All Tests') or with the
JUnit 5 platform console launcher.

## Credits

This project was built as a three-person group project at the Australian
National University (2024). The implementation, tests and packaging in
this repository reflect that collaborative work; the original game design
and rules belong to **Queen Games**. The rules booklet included under
`assets/copenhagen_r+w_en.pdf` is redistributed here for reference only.

## License

Released under the MIT License — see [LICENSE](LICENSE).
