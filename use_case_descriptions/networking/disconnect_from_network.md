**Use case**: Disconnect from network

**Iteration**: 02, last modification: March 07, 2025, by Nathan Weiss.

**Primary Actor**:
The client.

**Goal in context**:
The goal is to successfully exit the server.

**Preconditions**:
1. The client must have an account.
2. The client must be logged into their account.
3. The client must be connected to the server.

**Trigger**:
The client presses the "Log out" button.

**Scenario**:
1. The client starts the scenario by pressing the "Log out" button.
2. A logout request is sent to the game server.
3. The client's status is changed to offline.
4. The client is redirected to the login screen.

**Post conditions**:
The client is successfully logged out of the server.

**Exceptions**:
1. The server doesn't respond.


**Priority**: **High**, users must be able to log out of their accounts and disconnect from the server.

**When available**:
The feature would be available with the release of the multi-game system.
**Frequency of use**:
Every time a client decides to disconnect from the multi-game system.
**Channel to actor**:
The client interacts with the use case through the GUI.

**Secondary actors**:
1. Server - Processes the logout.

**Channel to secondary actors**:
Through packages and APIs.

**Open issues**:
1. Should the game notify other players when someone disconnects?
2. Disconnecting during an ongoing game - Would the game server save progress, or declare that the player is aborting or resigning from the game?
3. Disconnecting inactive players - How much time would a player stay inactive from a game before they are disconnected from the server?
