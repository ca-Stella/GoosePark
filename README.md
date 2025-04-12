# SENG300 W25 Project (Group P-19)

## ABOUT GOOSE PARK
![main menu](code/resources/assets/readme/title.png)

Welcome to **Goose Park**! Goose Park is an Online Multiplayer Board Game Platform (OmG). Join us with your friends and play engaging and fun games with one another! Chat while playing with other geese, who you can either challenge or meet in the park by joining the queue. Compare your stats with other geese using the leaderboard, and personalize your avatar and your profile!

Keep reading to find out how to run the project and the general project structure!

## Games

## Game Objective
Our OmG platform currently supports three games: Tic-tac-toe, Connect 4, and Chess. This platform is designed to bring players together, so they can enjoy gaming with one another.

### Tic-tac-toe
![ttt](code/resources/assets/readme/tictactoe.png)

Made up of nine tic-tac-toe boards in a 3 x 3 grid, take turns placing pieces onto the smaller tic-tac-toe boards.

Make a move on a board in the 9x9 board to make the opponent play on the tic-tac-toe board at that position.

Win on one board to swap the board with a random board, and the player who marks a horizontal, vertical, or diagonal line with their respective symbol wins!

The game may end in a tie if all 9 boards have been marked and no player has met the win condition.

### Connect 4
![c4](code/resources/assets/readme/c4.png)


Take turns dropping pieces from the top of the board, and have the pieces fall vertically down until it reaches its lowest available space in its column.

Play Connect-4 with a twist, where you can play special turns, like placing a bomb piece or a gravity piece or choose the spin option to rotate the board!

The first player to form a horizontal, vertical, or diagonal line with four of their own pieces wins!

The game may end in a tie if the board is completely full and no player has met the win condition.

### Chess
![ttt](code/resources/assets/readme/chess.png)

Like the classic game of chess, take turns moving your respective pieces on a board. Each player has 16 pieces, 1 king, 1 queen, 2 rooks, 2 bishops, 2 knights, and 8 pawns, with each type of piece possessing its own pattern of movement. An enemy piece can be captured (removed from the game) by moving one's own piece onto the space that it occupies.

As well, keep playing for a chance to gamble a pawn for a chance to promote! The player to checkmate the enemy king - preventing it from escaping capture - wins!

The game may end in a tie if no player is able to checkmate the other.



## Building the Project

- First, clone this repo to your device.
- Then, in IntelliJ, make a new project from existing sources, select the repository, and use Maven as the build system.

## Running the Program
The O.M.G. platform utilizes a fully functional server that exists locally on the player's device. As such, the server must run alongside the main application.

This program requires Java Development Kit version 17 to run (JDK 17). Please ensure that the correct version of JDK is installed before attempting to run the program.

To run the program:
- Navigate to `code/src/project/net/Server.java`. Run `Server.java`.
- Navigate to `code/src/project/app/MainApplication.java`. Run `MainApplication.java` and do not close `Server.java`.

To run two instances of the game locally, make sure you edit the Run Configuration for `MainApplication.java`, navigate to Build and run and select Allow multiple instances under the Modify options dropdown.

The platform has successfully connected to the server when clicking the "Login" button causes an invalid email message to return to the screen

If a different message appears, try to mark the following directories:
- `code/resources` -> Mark as `Resources Root`
- `code/src` -> Mark as `Sources Root`

Perform the same steps above and the platform will be connected to the server.

We at Goose Park hope you enjoy your time using the O.M.G. platform!


## Project Structure Overview
At the highest level, the project is split into two directories: `code` (where the code that allows this platform to function live in) and `documentation` (where project-related files, that are not Java code, live in)

### The Code Project Structure
![](documentation/read-me-image1.png)

This consists of three directories: `src`, `test` and`resources`.

- `src` contains all non-test-related Java files. These files have been placed into additional directories for organizational purposes.
  - `src/project/app` contains code files specifically used to display, and allow the player to interact with, the GUI.
  - `src/project/data` contains code files used to manage the back-end of the GUI code.
  - `src/project/net` contains code files relating to the server. 
- `test` contains all test files that were used to error-proof this project. This has been divided further into test files specific to the sub-teams that made them.
- `resources` contains all files used to style the GUI. These files have been placed into additional directories for organizational purposes.
  - `resources/assets` contains non-fxml files. These files range from images (avatars, icons, etc.), to font formatting.
  - `resources/project/app` contains all fxml files used in creating the GUIs players see. These files are divided further for organizational purposes.

### The Documentation Project Structure 
![](documentation/read-me-image2.png)

This consists of five directories: `contracts`, `gui_design`, `planning_documents`, `structure_diagrams`, and `use_case_descriptions`.

- `contracts` contains files that outline expected behaviors all group members must adhere to.
- `gui_design` contains preliminary GUI-related designs made in the planning iteration of the project.
- `planning_documents` contains planning files relating to team organization.
- `structure_diagrams` contains the class structure diagrams made in both the planning iteration and the final iteration of the project (where changes made are highlighted). These files are divided further into structure diagrams specific to the sub-teams that made them.
- `use_case_decriptions` contains the use case descriptions made in the planning iteration of the project.

## External Libraries
The following external libraries are used in O.M.G. platform:

- `Firebase Admin SDK 9.2.0` is used to interact with the Firestore database and manage stored users.
- `Google Cloud 2.20.0` is used to access Google Cloud libraries.
- `Google Cloud Firestore 3.14.0` is used to directly access the Firestore database.
- `Google Authentication Library Credentials 1.19.0` and `Google Authentication Library OAuth2 1.19.0` are authentication services used for interacting with Google's services.
- `JavaFX 21` - specifically `JavaFX Controls 21`, `JavaFX FXML 21`, `JavaFX Media 21`, and `JavaFX Graphics 21` - are all libraries used for building the platform's GUI applications.
- `FXGL 17.3` is used alongside JavaFX to incorporate physics and provide additional scene management with the platform's GUI applications.
- `Maven` is used to manage, build, and run the program.
- `jBCrypt 0.4` is used to hash player passwords using the bcrypt algorithm. 
- `Angus Mail 2.0.3` and `Jakarta Mail API 2.1.3` are used to implement the platform's email service.
- `JUnit Jupiter API 5.10.2` and `JUnit Jupiter Engine 5.10.2` are used to write unit tests that ensure this platform is robust and error-free.
- `TestFX` is used for testing JavaFX controllers.