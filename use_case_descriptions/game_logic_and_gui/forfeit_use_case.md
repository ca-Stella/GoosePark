**Use case**: Forfeit Game

**Iteration**: # 2, last modification: March 3 by Sean de Koning

**Primary Actor**:
Player

**Goal in context**:
Player surrenders the match, ending the game immediately as if they had played out the game and lost.

**Preconditions**:
Player is currently in a match.

**Trigger**:
Player selects the "Forfeit" button, indicated by a GUI button on the right side of the application. Player is then asked "Are You Sure" and Player selects "Yes".

**Scenario**:
1. Player is in a match.
2. Player decides that they want to end the match immediately and lose.
3. Player selects "Forfeit", and confirms.
4. Player loses the match.

**Post conditions**:
The match ends. System updates Player's rating and takes Player back to the home screen.

**Exceptions**:
1. *Player changes their mind* - When Player initially selects the "Forfeit" button, they are prompted to confirm their decision.

**Priority**: 
**Low**. 
The Forfeit use case is not necessary for the system to function. Without this function, matches would be played out normally and the system would experience no issues. It is simply a function to improve the quality of the games.

**When available**:
The 2nd iteration of the project. It will be very easy to implement.

**Frequency of use**:
Very infrequent. At most once a match.

**Channel to actor**:
A GUI button on the screen. The player clicks it once using their mouse. The system shows a warning, visually asking if the player is sure via pop-up. The player user their mouse to select the "Yes" button.

**Secondary actors**:
None

**Channel to secondary actors**:
None

**Open issues**:
1. How should the forfeit system be changed if we decide to allow players to increase their bets in game? Can the player forfeit in response to a raise?
2. How should the system inform the opponent when a player has forfeited?


