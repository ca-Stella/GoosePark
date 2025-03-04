Use Case: Player Log in

Iteration: 1, last modification: March 2 by Firas

Primary Actor: Player

Goal in Context: Allow registered users to log into and access their player accounts.

Preconditions:

- The player must have a registered and verified account.
- The platform must be online.

Trigger: The player selects the "Log in" option on the platform.

Scenario:

- The player navigates to the login page.
- The player is prompted to enter their email/user and password.
- The player enters and submits their credentials.
- The system validates the entered credentials.
- If the credentials are correct, the system grants the player access to their account and the player is redirected to the main dashboard.
- The system records the login.
- If the entered credentials are incorrect, the player is prompted to enter them again.

Postconditions:

- The player is logged in.
- The player's session is started.

Exceptions:

- The player's email/username are invalid.
- The player's password is incorrect.
- Multiple failed attempts.
- The server is down.
- There is a network error.

Priority: High. Essential for user access.

When available: Always.

Frequency of use: Frequently.

Channel to actor: Through the user interface.

Secondary actors: 

- Authentication Server
- User Database
- Session Management System
- Logging/Monitoring System

Channel to secondary actors: 

- API requests. 
- Database query. 
- Session management service.

Open Issues:

- Should multi-factor authentication be implemented ?
- Should users be notified of failed/successful login attempts.
