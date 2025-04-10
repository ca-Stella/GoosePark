# SENG300 W25 Project (Group P-19)

## Running the Program
The O.M.G. platform utilizes a fully functional server that exists locally on the player's device. As such, the server must run alongside the main application.

To run the program:
- Navigate to `code/src/project/net/Server.java`. Run `Server.java`.
- Navigate to `code/src/project/app/MainApplication.java`. Run `MainApplication.java` and do not close `Server.java`.

The platform has successfully connected to the server when clicking the "Login" button causes an invalid email message to return to the screen

If a different message appears, try to mark the following directories:
- `code/resources` -> Mark as `Resources Root`
- `code/src` -> Mark as `Sources Root`

Perform the same steps above and the platform will be connected to the server.

We at Goose Park hope you enjoy your time using the O.M.G. platform!

## Game Objective
The O.M.G. platform currently supports three games: Tic-tac-toe, Connect 4, and Chess. This platform is designed to bring players together, so they can enjoy gaming with one another.

### Tic-tac-toe
Two players take turns marking a 3x3 board which are the normal tic-tac-toe boards.

Making a move on a board in the 9x9 board takes you to the tic-tac-toe board at that position.

Win on one board swaps the board with a random board.

The player who marks a horizontal, vertical, or diagonal line with their respective symbol wins!

The game may end in a tie if all 9 boards have been marked and no player has met the win condition.

### Connect 4
Two players take turns dropping their piece from the top of the board. The pieces fall vertically down until it reaches its lowest available space in its column.

The first player to form a horizontal, vertical, or diagonal line with four of their own pieces wins!

The game may end in a tie if the board is completely full and no player has met the win condition.

### Chess
Two players take turns moving their respective pieces on a board. Each player has 16 pieces, 1 king, 1 queen, 2 rooks, 2 bishops, 2 knights, and 8 pawns, with each type of piece possessing its own pattern of movement. An enemy piece can be captured (removed from the game) by moving one's own piece onto the space that it occupies.

The player to checkmate the enemy king - preventing it from escaping capture - wins!

The game may end in a tie if no player is able to checkmate the other.

## Project Structure Overview
At the highest level, the project is split into two directories: `code` (where the code that allows this platform to function live in) and `documentation` (where project-related files, that are not Java code, live in)

### The Code Project Structure
![](documentation/read-me-image1.png)

This consists of four directories: `src`, `test`, `resources`, and `captcha`.

- `src` contains all non-test-related Java files. These files have been placed into additional directories for organizational purposes.
  - `src/project/app` contains code files specifically used to display, and allow the player to interact with, the GUI.
  - `src/project/data` contains code files used to manage the back-end of the GUI code.
  - `src/project/net` contains code files relating to the server. 
- `test` contains all test files that were used to error-proof this project. This has been divided further into test files specific to the sub-teams that made them.
- `resources` contains all files used to style the GUI. These files have been placed into additional directories for organizational purposes.
  - `resources/assets` contains non-fxml files. These files range from images (avatars, icons, etc.), to font formatting.
  - `resources/project/app` contains all fxml files used in creating the GUIs players see. These files are divided further for organizational purposes.
- `captcha` contains all used captcha assets.

### The Documentation Project Structure 
![](documentation/read-me-image2.png)

This consists of five directories: `contracts`, `gui_design`, `planning_documents`, `structure_diagrams`, and `use_case_descriptions`.

- `contracts` contains files that outline expected behaviors all group members must adhere to.
- `gui_design` contains preliminary GUI-related designs made in the planning iteration of the project.
- `planning_documents` contains planning files relating to team organization.
- `structure_diagrams` contains the class structure diagrams made in the planning iteration of the project.
- `use_case_decriptions` contains the use case descriptions made in the planning iteration of the project.

