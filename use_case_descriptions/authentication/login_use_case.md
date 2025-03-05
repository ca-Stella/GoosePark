Use Case: Player Log in

Iteration: 1, last modification: March 5 by Firas

Primary Actor: 

User (a registered player)

Goal in Context: 

Allow a registered user to log into the platform. 

Preconditions:

- The player must have a registered and verified account.
- The server must be online.

Trigger: 

The user selects the "Log in" option from the user interface. 

Scenario:

- The user navigates to the login page.
- The user enters their login credentials and submits the form.
- The system validates the user's input. 
- If the user's credentials are valid, the system grants the user access and starts a session.
- If the user's credentials are invalid, the user is prompted to re-enter their login details. The user is reprompted up to 5 times before login is denied.
- Upon successful authentication, the user is redirected to the main dashboard of the game. 
- The system records the login attempt(s).

Postconditions:

- The user is logged in.
- The user's session is started.
- The user's login attempt(s) is recorded.

Exceptions:

- The user enters invalid/incorrect credentials.
- The user exceeds the 5 consecutive failed login attempts. 
- The server is down.
- There is a network issue from the user's end.
- Session timeout. 

Priority: High. Essential for user access.

When available: Always.

Frequency of use: Frequently.

Channel to actor: User interface.

Secondary actors: 

- Authentication Server
- Database System

Channel to secondary actors: 

- Authentication Server: API requests. 
- Database System: Authentication Server queries the database for credential verification.. 

Open Issues:

- Should multi-factor authentication be implemented ?
- Should users be notified of failed/successful login attempts.
- How should the platform handle brute-force attack prevention beyond account lockout?
