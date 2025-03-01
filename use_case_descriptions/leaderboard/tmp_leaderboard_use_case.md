<ins>**Use case: View leaderboard**</ins>\
**Iteration**: 1 \
**Primary Actor**: player \
**Goal in context**: display the leaderboard of the selected game to the player.\
**Preconditions**: the player is in the leaderboard gui\
**Trigger**: the player selects a game to view\
**Scenario**:
1. Player selects a game to view the data of
2. System queries server to get said data
3. System sorts da**ta
4. System displays said data to player

**Post conditions**: the player can look at the leaderboard data\
**Exceptions**:
1. there is no leaderboard data, display an error msg

**Priority**: low to medium, primary goal of the system can still function without.\
**When available**: when player is on main menu or in the leaderboard gui\
**Frequency of use**: rarely\
**Channel to actor**: player’s computer\
**Secondary actors**: server\
**Channel to secondary actors**: player’s wifi network\
**Open issues**: I guess on how and when the play would select the game.\**
