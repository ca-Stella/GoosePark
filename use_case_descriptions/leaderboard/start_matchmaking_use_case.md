<ins>**Use case: Start Matchmaking**</ins>\
**Iteration**: 1, last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: Enters player into the matchmaking queue for there secreted game.\
**Preconditions**: The player is in the matchmaking gui.\
**Trigger**: The player presses the start matchmaking button.\
**Scenario**:
1. Player selects a game to they want to enter matchmaking for.
2. Player presses the start matchmaking button.
3. Player is added to the matchmaking queue for their selected game.

**Post conditions**: The player is in the matchmaking queue for their selected game.\
**Exceptions**: None\
**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is on main menu or in the matchmaking gui.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Through the user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request from client to server\
**Open issues**:
1. Is there a timer for the gueue?
2. How do we arrange the queue for best matches?