# AP CSA Final Project — Boss Rush Platformer

A 2D run-and-gun boss-fight game built in Java with Swing/AWT for the AP Computer
Science A final project. Each of the five stages is a self-contained arena — with
its own platforms, enemies, and hazards — built around a single themed boss.
Defeat the boss to clear the stage.

![Gameplay demo: beating the Tree Boss in Stage 2, then losing to the UFO in Stage 5](demo.gif)

*Demo: defeating the Tree Boss (Stage 2), then a loss against the UFO (Stage 5).*

## Gameplay

- **Five stages**, each with its own art, music, hazards, and boss:
  | Stage | Theme | Boss |
  |-------|-------------|------------|
  | 1 | Ice / Snow | Snowman |
  | 2 | Forest | Tree Boss |
  | 3 | Desert | Snake Boss |
  | 4 | Japanese | Ninja Boss |
  | 5 | Alien / UFO | UFO |
- The title screen has a **Start** button (begins at Stage 1) and a **Demo**
  button; both lead to a **level-select** screen where you can pick any stage.
- Health and shield power-ups spawn periodically during a fight. The shield
  grants brief invincibility.
- Boss and enemy attacks include meteors, lasers, shurikens, tractor beams,
  sweeping ground waves, falling hazards, spiky platforms, and more
  (see [`src/attacks/`](src/attacks)).
- Losing all health shows a death screen (retry from there); beating the boss
  shows a win screen.

## Controls

In-game controls are keyboard only. Menus, level select, and the death/win
screens are navigated with the **mouse** (click the buttons).

| Action | Keys |
|----------------------------|------------------------|
| Move left / right | `A` / `D` or `←` / `→` |
| Look / aim up | `W` or `↑` |
| Crouch | `S` or `↓` |
| Drop through a platform | `S` / `↓` while standing on it |
| Jump | `Space` |
| Fast-fall | release `Space` while airborne |
| Shoot | hold `Enter` (fires a laser roughly twice per second) |
| Shoot upward | hold `Enter` + `W` / `↑` |

The laser fires in the direction the player is facing (or straight up when
looking up). There is no mouse aiming during gameplay.

## Running the game

Requires a **JDK 14 or newer**.

### From Eclipse
Import the folder as an existing project (it ships with `.project` / `.classpath`)
and run `main.Driver`. The `src` and `graphic_elements` folders are both on the
build path — `graphic_elements` holds all image and sound assets.

### From the command line
```bash
# compile
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt

# run (assets must be on the classpath)
java -cp "out:graphic_elements" main.Driver
```

On Windows, use `;` instead of `:` as the classpath separator:
`java -cp "out;graphic_elements" main.Driver`

## Project structure

```
src/
  main/      Driver, GamePanel game loop, input, sound, menu/UI screens
  entity/    Player, Enemy, Platform, projectiles, power-ups, base classes
  stages/    Stage1–Stage5 — layout, background, and enemy/boss setup per level
  bosses/    Snowman, TreeBoss, SnakeBoss, NinjaBoss, UFO + Boss base class
  attacks/   Individual attack behaviors used by bosses and enemies
graphic_elements/
  UI, Buttons, levels, player, stage1–5, Sound   image (.png/.jpg) and audio (.wav) assets
```

The window runs at 1280×720 (16:9) targeting 60 FPS via a dedicated game thread.

## Credits

Per [`src/main/CITATIONS`](src/main/CITATIONS): the setup/engine code in the
`main` package (game window, thread timing, key handling, entity scaffolding) was
learned from — and in places closely follows — this YouTube series:
<https://www.youtube.com/watch?v=om59cwR7psI&list=PL_QPQmz5C6WUF-pOQDsbsKbaBZqXj4qSq>

The stages, bosses, attacks, and the art and audio assets were built on top of
that foundation for this project.
