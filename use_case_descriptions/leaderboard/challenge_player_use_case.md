<ins>**Use case: Challenge Player**</ins>\
**Iteration**: 1 , last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: To allow a Player to challenge, a specific other player to play a game.\
**Preconditions**: Player is on main menu or matchmaking gui.\
**Trigger**:  Player presses the challenge player button.\
**Scenario**:
1. Player presses the challenge player button.
2. Player enters the Name of the Player they wish to challenge.
3. Player selects the game and settings they wish to challenge the other player to.
4. Player submits Challenge to server
5. Servery notifies the recipient of the challenge, and gives them the option to accept it.

**Post conditions**: Challenge is issued.\
**Exceptions**:
1. Entered Name is of a player that doesn't exist or is offline, give error msg to play issuing the challenge.
2. Entered Name is of a player who is currently in a game currently, give error msg to play issuing the challenge.

**Priority**: Medium high, well is use case is critical to the challenges, the feature of challenging other players isn’t as necessary to the overall software program, as the matchmaking queue, instead being more a bonus feature.\
**When available**: When on main menu of math making gui.\
**Frequency of use**: Somewhat Frequently, whenever a player wants to play against a specific other player.\
**Primary Actor**: Player\
**Channel to actor**: Find Match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Database connection, request from client to server to other player\
**Open issues**:
1. Number of challenges that can be issued.