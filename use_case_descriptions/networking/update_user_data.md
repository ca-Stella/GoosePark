**Use Case**: Update User Data

**Iteration**: # 2, last modification: March 7 by Dipti

**Primary actor**: Server

**Goal in context**: Server updates user profile.

**Preconditions**: The client is on an active network and has an existing user profile.

**Trigger**: The client makes a valid modification to their user profile and a request is sent to the server.

**Scenario**:
1. The server will receive and process the client’s request to change user data.
2. The server will access the database and update the necessary information in that user's profile.

**Post conditions**:
1. Success: The user profile is successfully modified and any subsequent database queries reflect the changes made.

**Exceptions**:
1. If there is an error in the server request, another request will be sent or the user will be prompted to try to update their profile at another time.
2. If there are any errors in accessing or modifying the database, 

**Priority**: Essential, must be implemented.

**When available**: Any time the user is connected to a network and not in an active game.

**Frequency of use**: Moderate to high, as it is used occasionally by all players.

**Channel to actor**:

**Secondary actor**: Client

**Channels to secondary actors**: Through the graphical user interface, on the user profile section.

**Open issues**:
1. Is sensitive data protected in transit through the network?
2. How should continuous failed attempts to access or modify the database be handled?