# IS24_LB02: Codex Naturalis

![language](https://img.shields.io/badge/language-Java%2021-007396?style=flat-square&logo=openjdk&logoColor=white)
![Politecnico di Milano](https://img.shields.io/badge/Politecnico%20di%20Milano-Ingegneria%20del%20Software-lightgrey?style=flat-square)

Multiplayer implementation of the board game Codex Naturalis. Textual and graphical clients connect
to one server over the network, and matches are saved. The code follows the MVC architecture.

![Codex Naturalis logo](./src/main/resources/images/CodexNaturalisLogo.png)

- Course: Ingegneria del Software (Software Engineering)
- Academic year: 2023/2024
- Language: Java 21
- Final grade: 30/30 cum laude

## Authors

- Alessandro Marina (alessandro.marina@mail.polimi.it)
- Ashvinder Singh (ashvinder.singh@mail.polimi.it)
- Marco Palese (marco.palese@mail.polimi.it)
- Tommaso Tosca (tommaso.tosca@mail.polimi.it)

## Implementation status

Legend:

- 🟢: Implemented
- 🟡: Work in progress
- 🔴: Not implemented

Required features:

| Feature                | Status |
|------------------------|--------|
| UML diagrams           | 🟢     |
| Network layer          | 🟢     |
| Model (complete rules) | 🟢     |
| Controller             | 🟢     |
| TUI                    | 🟢     |
| GUI                    | 🟢     |
| Tests                  | 🟢     |

Advanced features:

| Feature                      | Status |
|------------------------------|--------|
| Persistence                  | 🟢     |
| Multiple games               | 🔴     |
| Resilience to disconnections | 🔴     |
| Chat                         | 🔴     |

## Grade table

Official rubric of the course. `AF` stands for advanced feature.

| Requirements                                     | Grade  | Status |
|--------------------------------------------------|--------|--------|
| Simplified rules + communication + TUI           | 18     | 🟢     |
| Complete rules + communication + TUI             | 21     | 🟢     |
| Complete rules + communication + GUI             | 24     | 🟢     |
| Complete rules + communication + GUI + 1 AF      | 27     | 🟢     |
| Complete rules + communication + TUI + GUI + 1 AF | 30/30L | 🟢    |

## Overview

The project is a software version of the Codex Naturalis tabletop game, playable over the network.
The deliverable includes:

- High-level UML diagrams of the structure of the application.
- Detailed UML diagrams, generated from the source code.
- A complete implementation of the game, with the official rules.
- Documentation of the client-server communication protocol.
- Source code of the implementation.
- Javadoc generated from the code.
- Unit tests.

## Game rules

Codex Naturalis is a card game published by Cranio Creations, about reassembling a secret manuscript
that catalogues the species of a forest kingdom. Players place cards to gather resources and
complete objectives, and the most valuable manuscript wins.

Components:

- 40 resource cards
- 40 gold cards
- 6 initial (terrain) cards
- 16 objective cards
- 9 markers
- 1 score track

## How to run

The deliverable is a single executable jar,
[IS24_LB02_CodexNaturalis.jar](deliveries/final/game/IS24_LB02_CodexNaturalis.jar), started from the
command line. A match needs one running server and at least two clients. If the IP address is
omitted, the client connects to `localhost`.

| Command                                          | Role                                                        |
|--------------------------------------------------|-------------------------------------------------------------|
| `java -jar IS24_LB02_CodexNaturalis.jar`         | Server, guarded by a try-catch so it starts only if none is already running |
| `java -jar IS24_LB02_CodexNaturalis.jar server`  | Server, without the try-catch guard                         |
| `java -jar IS24_LB02_CodexNaturalis.jar [ip]`    | Client in GUI mode                                          |
| `java -jar IS24_LB02_CodexNaturalis.jar gui [ip]` | Client in GUI mode                                         |
| `java -jar IS24_LB02_CodexNaturalis.jar cli [ip]` | Client in TUI mode                                         |

## Repository layout

| Path                        | Content                                                        |
| --------------------------- | -------------------------------------------------------------- |
| `src/main/`                 | Source code and resources of the server and of the two clients |
| `src/test/`                 | Unit tests                                                     |
| `deliveries/final/game/`    | Executable jar                                                 |
| `deliveries/final/uml/`     | UML diagrams                                                   |
| `deliveries/final/JavaDoc/` | Javadoc                                                        |
| `saves/`                    | Saved matches, in JSON                                         |
| `pom.xml`                   | Maven build                                                    |

## Screenshots

Test coverage:

![Test coverage report](./src/main/resources/images/TestCoverage.png)

GUI:

![GUI start screen](./src/main/resources/images/gameplay/gui/guistart.png)
![GUI waiting room](./src/main/resources/images/gameplay/gui/guiwaiting.png)
![GUI match in progress](./src/main/resources/images/gameplay/gui/guigame.png)
![GUI end of match](./src/main/resources/images/gameplay/gui/guiendgame.png)

TUI:

![TUI start screen](./src/main/resources/images/gameplay/tui/tuistart.png)
![TUI waiting room](./src/main/resources/images/gameplay/tui/tuiwaiting.png)
![TUI match in progress](./src/main/resources/images/gameplay/tui/tuigame.png)
![TUI end of match](./src/main/resources/images/gameplay/tui/tuiendgame.png)
