<ins>**Use case: View leaderboard**</ins>\
**Iteration**: 1\
**Primary Actor**: Player\
**Goal in context**: display the leaderboard of the selected game to the player.\
**Preconditions**: The player is in the leaderboard gui.\
**Trigger**: The player selects a game to view.\
**Scenario**:
1. Player selects a game to view the data of.
2. System queries server to get said data.
3. Player selects how they wish to sort the data.
4. System sort data as requested.
5. System displays said data to player.

**Post conditions**: The player can look at the leaderboard data.\
**Exceptions**:
1. There is no leaderboard data, display an error msg.

**Priority**: Low to medium, primary goal of the system can still function without.\
**When available**: When player is on main menu or in the leaderboard gui.\
**Frequency of use**: Rarely\
**Channel to actor**: Player’s computer\
**Secondary actors**: Server\
**Channel to secondary actors**: Player’s Wi-Fi network\
**Open issues**: I guess on how and when the player would select the game.

<ins>**Use case: Start Matchmaking**</ins>\
**Iteration**: 1 \
**Primary Actor**: Player \
**Goal in context**: Enters player into the matchmaking queue for there secreted game.\
**Preconditions**: The player is in the matchmaking gui.\
**Trigger**: The player presses the start matchmaking button.\
**Scenario**:
1. Player selects a game to they want to enter matchmaking for.
2. Player presses the start matchmaking button.
3. Player is added to the matchmaking queue for their selected game.

**Post conditions**: The player is in the matchmaking queue for their selected game.\
**Exceptions**: None
**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is on main menu or in the matchmaking gui.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Player’s computer\
**Secondary actors**: None\
**Channel to secondary actors**: N/A\
**Open issues**: I guessed on how and when the player would select the game.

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

**Post conditions**: A new match is started.\
**Exceptions**:
1. There are no other people playing the selected game, after an amount of time kick the player form the queue and give error msg.

**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Player’s computer\
**Secondary actors**: Server\
**Channel to secondary actors**: Player’s Wi-Fi network\
**Open issues**: I guessed on how and when the player would select the game.

<ins>**Use case: Leave Queue**</ins>\
**Iteration**: 1 \
**Primary Actor**: Player \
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
1. A match is found by the server, before the player is notified but after the leave queue request has been made, force the player into the newly found match.

**Priority**: medium, while not necessary for matchmaking to function this is a fairly notable quality of life feature.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**:somewhat rarely.\
**Channel to actor**: Player’s computer\
**Secondary actors**: Server\
**Channel to secondary actors**: Player’s Wi-Fi network\
**Open issues**: I am guessing on how the system is supposed to work.

<ins>**Use case: Update Player Ranking**</ins>\
**Iteration**: 1 \
**Primary Actor**: server\
**Goal in context**: AAfter a game is completed update that database with these results.\
**Preconditions**: A game has been completed.\
**Trigger**:  A game has been completed.\
**Scenario**:
1. A game has been completed
2. Server takes results for that game and updates the database to include it.

**Post conditions**: Database is updated.\
**Exceptions**:
1.Match data is corrupted in some way, ignore that game.

**Priority**: High, leaderboard can’t build a database without this feature.\
**When available**: Whenever a game compleats.\
**Frequency of use**:Frequently, after every game.\
**Primary Actor**: Server\
**Channel to actor**: idk\
**Secondary actors**: None\
**Channel to secondary actors**: N/A\
**Open issues**: I am guessing on how the system is supposed to work.
