<ins>**Use case: View leaderboard**</ins>\
**Iteration**: 1 \
**Primary Actor**: player \
**Goal in context**: display the leaderboard of the selected game to the player.\
**Preconditions**: the player is in the leaderboard gui\
**Trigger**: the player selects a game to view\
**Scenario**:
1. Player selects a game to view the data of
2. System queries server to get said data
3. Player selects how they wish to sort the data
4. System sort data as requested
5. System displays said data to player

**Post conditions**: the player can look at the leaderboard data\
**Exceptions**:
1. there is no leaderboard data, display an error msg

**Priority**: low to medium, primary goal of the system can still function without.\
**When available**: when player is on main menu or in the leaderboard gui\
**Frequency of use**: rarely\
**Channel to actor**: player’s computer\
**Secondary actors**: server\
**Channel to secondary actors**: player’s Wi-Fi network\
**Open issues**: I guess on how and when the player would select the game.

<ins>**Use case: Start Matchmaking**</ins>\
**Iteration**: 1 \
**Primary Actor**: player \
**Goal in context**: enters player into the matchmaking queue for there secreted game.\
**Preconditions**: the player is in the matchmaking gui\
**Trigger**: the player presses the start matchmaking button \
**Scenario**:
1. Player selects a game to they want to enter matchmaking for
2. Player presses the start matchmaking button
3. Player is added to the matchmaking queue for their selected game

**Post conditions**: the player is in the matchmaking queue for their selected game\
**Exceptions**: none
**Priority**: high, matchmaking can’t function without this ability.\
**When available**: when player is on main menu or in the matchmaking gui\
**Frequency of use**: frequently, whenever a player wants to play an online game using match making\
**Channel to actor**: player’s computer\
**Secondary actors**: none\
**Channel to secondary actors**: N/A\
**Open issues**: I guess on how and when the player would select the game.

<ins>**Use case: Find Match**</ins>\
**Iteration**: 1 \
**Primary Actor**: Player \
**Goal in context**: Find an opponent for the Player to play against and start the match between them.\
**Preconditions**: The player is in the matchmaking queue for a given game.\
**Trigger**:  The player is in the matchmaking queue for a given game.\
**Scenario**:
1. Player waits in the queue.
2. Query the server in an attempt to find a match.
3. If a match is found, notify both players and start the match.
4. Else broaden matchmaking criteria.

**Post conditions**: a new match is started\
**Exceptions**:
1. there are no other people playing the selected game, after an amount of time kick the player form the queue and give error msg.

**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Player’s computer\
**Secondary actors**: Server\
**Channel to secondary actors**: Player’s Wi-Fi network\
**Open issues**: I guess on how and when the player would select the game.
