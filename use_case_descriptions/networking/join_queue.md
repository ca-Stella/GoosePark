**Use case**: Join queue

**Iteration**: 01, last modification: February 28 by Adekorede Odebode.

**Primary Actor**: A player who wants to join the queue for an ongoing game after it is done.

**Goal in context**: a player who wants join an ongoing game would successfully join the waiting line/queue for the game.

**Preconditions**:
1. The player must have an account.
2. The game they want to join the queue for must already be in play and have maximum capacity of players.

**Trigger**: Pressing the "Join queue" button.

**Scenario**:
1. The player logs into their account.
2. The player navigates to the game they want to play.
3. The game is currently full,so they press the "Join Queue" button.
4. The game system adds the player to the queue for the game.
5. When a spot becomes available they get notified and decide if they want to join or not.

**Post conditions**:
1. If a spot opens up the player accepts,they successfully enter the game.
2. If the player does not respond on time they are removed from the queue.
3. If the player declines they are removed from the queue.
4. The queue would change the positions of other players on the list and allow other people to be added to the queue.

**Exceptions**:
1. if the queue capacity has been filled.
2. if the game is no longer exists (if the game ends before a player gets a chance to play).

**Priority**: High - This is a very important feature in the game system that allows people to join a full game once a spot becomes available.

**When available**: Available when there is a game that has full capacity.

**Frequency of use**: A lot of players would use this especially in a high demand game.

**Channel to actor**: A button would be made available to the user/players.

**Secondary actors**: Server : This allows for smooth player transitions and the queue.

**Channel to secondary actors**: The server would process queue requests and update player status (Active | Inactive | still on queue).

**Open issues**:
1. How long should a player be allowed before they are considered to be ignoring the alert to join the game?
2. What if the player joins queues for multiple games?
3. How many players can be on a queue, should the queue be infinite?