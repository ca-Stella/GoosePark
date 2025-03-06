<ins>**Use case: Leave Queue**</ins>\
**Iteration**: 1, last modification: March 4 by *Hayden*\
**Primary Actor**: Player\
**Goal in context**: Remove player from queue with and returns player to main menu.\
**Preconditions**: The player is in the matchmaking queue for a given game.\
**Trigger**:  The player presses the leave queue button.\
**Scenario**:
1. Player is in the queue.
2. The player presses the leave queue button.
3. System tells the server that the player wants to leave the queue.
4. Player is removed from the queue.
5. Player is returned to the main menu.

**Post conditions**: Player is returned to main menu.\
**Exceptions**:
1. LEAVE_CONFLICT- A match is found by the server, before the player is notified but after the leave queue request has been made, force the player into the newly found match.

**Priority**: medium, while not necessary for matchmaking to function this is a fairly notable quality of life feature.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**:somewhat rarely.\
**Channel to actor**: Find Match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request to queue on server from client\
**Open issues**: None