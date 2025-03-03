- Use Case: Player Log Out
- Iteration: 1, last modification: March 2 by Youssef
- Primary Actor: Player
- Goal in Context: Allow registered users to securely log out of their accounts.

- Preconditions:
    - The player must be logged into their account.
    - The platform must be online.

- Trigger:
    - The player selects the "Log Out" option on the platform.

- Scenario:
    - The player navigates to the log-out option.
    - The player selects the log-out option.
    - The system validates the log-out request.
    - The system ends the player's session.
    - The player is redirected to the login or home page.

- Postconditions:
    - The player is successfully logged out.
    - The player's session is terminated.
    - Any sensitive session data is cleared.

- Exceptions:
    - The server is down.
    - There is a network error.

- Priority:
    - High. Ensures account security.

- When available:
    - Always.

- Frequency of use:
    - Frequently.

- Channel to actor:
    - Through the user interface.

- Secondary actors: None

- Channel to secondary actors: NA

- Open Issues:
    - Should users be notified of log-outs from other devices?
    - Should automatic log-out be implemented after inactivity?

