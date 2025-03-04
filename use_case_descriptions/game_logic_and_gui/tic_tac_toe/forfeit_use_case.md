**Use case**: Forfeit

**Iteration**: 1, last modification: March 4 by Dhruv

**Primary Actor**:
Player

**Goal in context**:
If the player wishes to forfeit, they can do so to end the game quickly.

**Preconditions**:
The player must be in a game that is ongoing during the time of forfeit.

**Trigger**:
The player presses on the *Forfeit* Button.

**Scenario**:
1. The player feels as if they made a blunder.
2. The player knows their opponent will surely win and they accepted defeat.
3. The player gives up on the game and forfeits to start another game which they can win.

**Post conditions**:
The game ends and the player loses and the opponent wins.

**Exceptions**:
1. *GAME_ALREADY_ENDED* - The game already ended.

**Priority**: Moderate. Only for the quality of life of the player, not essential but better to have.

**When available**:
From the start of a game till the end of the game.

**Frequency of use**:
Not common. 

**Channel to actor**:
GUI of the game.

**Secondary actors**:
Server

**Channel to secondary actors**:
Client

**Open issues**:
None.