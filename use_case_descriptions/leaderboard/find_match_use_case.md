<ins>**Use case: Find Match**</ins>\
**Iteration**: 1, last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: Find an opponent for the Player to play against and start the match between them.\
**Preconditions**: The player is in the matchmaking queue for a given game.\
**Trigger**:  The player is in the matchmaking queue for a given game.\
**Scenario**:
1. Player waits in the queue.
2. Query the server in an attempt to find a match.
3. If a match is found, notify both players and start the match.
4. Else broaden matchmaking criteria.

**Post conditions**: A new match is started.\
**Exceptions**:
1. TIME_OUT- There are no other people playing the selected game, after an amount of time kick the player form the queue and give error msg.

**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Find match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request from client to server\
**Open issues**: None