**Use case**: Send response to client

**Iteration**: #1, last modification: March 7 by Erica

**Primary Actor**: Server

**Goal in context**: Send a response containing the information requested by the client

**Preconditions**:
1. The server must be on
2. The client must be connected to the server

**Trigger**: The server has received a request from a client

**Scenario**:
1. The server receives the request sent by the client
2. The server ensures that the request is valid and extracts the request type 
3. If the client requests information from the database, the server will query the database
4. The server generates a response using a valid protocol
5. The server sends the response back to the client who requested it

**Post conditions**:
1. The server will receive an acknowledgement from the client

**Exceptions**:
1. If the client disconnects before the server sends the response, the response will not be sent
2. If the request is of an invalid format or corrupted, the server will notify the client that the request should be resent

**Priority**: High, this is essential in facilitating information exchange between the client and server

**When available**: When a server receives a request from the client 

**Frequency of use**: Regularly used.

**Channel to actor**: Through the network the client and server are connected to

**Secondary actors**: Client

**Channel to secondary actors**: Network connection.

**Open issues**:
1. How should repeatedly corrupted requests be dealt with?
2. How should the server deal with multiple requests at once?



