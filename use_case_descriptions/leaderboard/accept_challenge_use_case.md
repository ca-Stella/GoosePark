<ins>**Use case: Accept Challenge**</ins>\
**Iteration**: 1 , last modification: March 4 by *Hayden*\
**Primary Actor**: Player\
**Goal in context**: To allow a Player to accept a challenge given to them by another player.\
**Preconditions**: Player is not in a game.\
**Trigger**:  Player Receives a challenge from another player.\
**Scenario**:
1. Server informs Player of the challenge
2. Player either accepts, declines, or lets the challenge time out.
3. If the player accepts the challenge a new game is started, else they are returned to the main menu

**Post conditions**: New game is started, or player is sent back to main menu.\
**Exceptions**: None
**Priority**: Medium high, well is use case is critical to the challenges, the feature of challenging other players isn’t as necessary to the overall software program, as the matchmaking queue, instead being more a bonus feature.\
**When available**: When a challenge is received by another player..\
**Frequency of use**: Somewhat Frequently, whenever a player makes a valid challenge.\
**Primary Actor**: Player\
**Channel to actor**: Find match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Database connection, request from server to client to server\
**Open issues**:
1. Deadline to accept challenge.