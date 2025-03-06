Use case: Name of use case

Iteration: # 1, last modification: February 27 by Fred Dilger

Primary Actor:
Player

Goal in context:
Check if the game has met an end game condition, and end the game instance if it has

Preconditions:
None

Trigger:
The player's turn has been completed

Scenario:
1. A player plays their turn
2. The board is checked for a win condition, and one has been met
3. The game is ended
4. The game end condition is sent to the server

Post conditions:
The board has been checked for win conditions and knows whether the game has ended or not

Exceptions:
1. ILLEGAL_GAME_STATE - if the board game has resulted in an illegal game state after the players move then it cannot be
checked for a win

Priority: High.
This feature is required to reach a conclusion to the game but not required to play.

When available: Second Iteration

Frequency of use:
Often, it happens everytime a players turn has concluded

Channel to actor:
The client runs the checks for win conditions

Secondary actors:
None

Channel to secondary actors:
None

Open issues:
None


