# Prova finale Ingegneria del Software 2024

![image](./src/main/resources/images/CodexNaturalisLogo.png)

# IS24-LB02

- Voto finale: 30 e LODE

Members of the group:

- Alessandro Marina (alessandro.marina@mail.polimi.it)
- Ashvinder Singh (ashvinder.singh@mail.polimi.it)
- Marco Palese (marco.palese@mail.polimi.it)
- Tommaso Tosca (tommaso.tosca@mail.polimi.it)


## Implemented features
Legend:

- 🟢: Implemented
- 🟡: Work in Progress
- 🔴: Not Implemented

| Feature                        | Status |
|--------------------------------|--------|
| UML                            | 🟢     |
| Network                        | 🟢     |
| Model (Complete Rules)         | 🟢     |
| Controller                     | 🟢     |
| Test                           | 🟢     |
| CLI (TUI)                      | 🟢     |
| GUI                            | 🟢     |
| Persistence                    | 🟢     |

## Advanced features
| Feature                         | Status |
|---------------------------------|--------|
| Persistence                     | 🟢    |
| Multiple Games                  | 🔴     |
| Resilience to Disconnections    | 🔴     |
| Chat                            | 🔴     |

## Grade table
| Requirements                                     | Grade  | Implementation |
|--------------------------------------------------|--------|----------------|
| Simplified rules + communication + TUI           | 18     |       🟢       | 
| Complete rules + communication + TUI             | 21     |       🟢       |  
| Complete rules + communication + GUI             | 24     |       🟢       |  
| Complete rules + communication + GUI + 1AF       | 27     |       🟢       |
| Complete rules + communication + TUI + GUI + 1AF | 30/30L |       🟢       |

AF = Advanced Features

## About the Project
The project entails developing a software version of the Codex Naturalis tabletop game.
The final project will include:

- High-level UML diagrams depicting the application's overall structure with all relevant details.
- Detailed UML diagrams showcasing all aspects of the application, possibly generated from the project's source code using automated tools.
- A functional implementation of the game adhering to the game rules and specifications outlined in this document.
- Documentation of the communication protocol between client and server.
- Source code of the implementation.
- Javadoc documentation of the implementation (generated from the code).
- Source code of unit tests.


## About Codex Naturalis
Embark on a quest to reunite the Codex Naturalis, a secret manuscript listing forest kingdom species. Strategically place cards to gather resources, achieve goals, and create a complex manuscript. In this tabletop game, players strategically use cards to gather resources, wealth, and complete objectives. Compete to craft the most elaborate manuscript while facing forest kingdom challenges. 

Game Elements:
- 40 Resource cards
- 40 Gold cards
- 6 Initial (Terrain) cards
- 16 Objective cards
- 9 Markers (Pions)
- 1 Score Track (Plateau Score)

Published by Cranio Creations.

### How to play
The game consists in a jar file named [IS24_LB02_CodexNaturalis.jar](deliveries/final/game/IS24_LB02_CodexNaturalis.jar) that can be started by command line. In order to start playing you'll need to start the Server and at least two Clients.
#### Server
```shell 
      > java -jar .\IS24_LB02_CodexNaturalis.jar
```
The command above is used to start a server if no server has been started yet via the usage of a try-catch statement.
```shell 
      > java -jar .\IS24_LB02_CodexNaturalis.jar server
```
The command above is used to start a server without the use of try-catch statements.
#### Client
```shell 
      > java -jar .\IS24_LB02_CodexNaturalis.jar [ipParameter]
```
```shell 
      > java -jar .\IS24_LB02_CodexNaturalis.jar gui [ipParameter]
```
The commands above are used to start a Client in GUI mode.
```shell 
      > java -jar .\IS24_LB02_CodexNaturalis.jar cli [ipParameter]
```
The command above is used to start the Client in TUI mode.

(If ipParameter is not given localhost is used instead)

### Test Coverage
![image](./src/main/resources/images/TestCoverage.png)

### GUI Gameplay
![image](./src/main/resources/images/gameplay/gui/guistart.png)

![image](./src/main/resources/images/gameplay/gui/guiwaiting.png)

![image](./src/main/resources/images/gameplay/gui/guigame.png)

![image](./src/main/resources/images/gameplay/gui/guiendgame.png)
### TUI Gameplay
![image](./src/main/resources/images/gameplay/tui/tuistart.png)

![image](./src/main/resources/images/gameplay/tui/tuiwaiting.png)

![image](./src/main/resources/images/gameplay/tui/tuigame.png)

![image](./src/main/resources/images/gameplay/tui/tuiendgame.png)
