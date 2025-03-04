Use Case: Verify Login Information

Iteration: 1, last modification: March 3 by Firas

Primary Actor: Server

Goal in Context: 

Ensure that a user’s login credentials (username/email and password) are correct before granting access to their account.

Preconditions: 

- The user must have a registered account.
- The user must provide a valid input for username/email and password.
- The server must be online. 

Trigger: 

The user submits their login credentials in the login form.

Scenario: 

- The user enters their username/email and password in the login form.
- The system receives the credentials and sends them to the server for validation.
- The server checks if the username/email exists in the database.
- If the username/email exists, the server retrieves the stored password.
- The server compares the provided password with the stored password.
- If the passwords match, the system generates a session token and grants access to the user.
- The system logs the login attempt.

Postconditions:

- The user is authenticated and is granted access. 
- A session token is issued. 
- The system logs the login attempt.

Exceptions:

- User entered invalid username/email.
- User entered incorrect password.
- User has multiple failed login attempts.
- Server is offline.

Priority: Essential. This is a core security feature required to prevent unauthorized access. 

When available: Anytime a user attempts to log in.

Frequency of use: Frequent. Occurs everytime a user attempts to log in.

Channel to actor: API request from the client to the server.

Secondary Actors: Authentication Database.

Channel to Secondary Actors: SQL queries. 

Open Issues: 

- Should multi-factor authentication be implemented ?
- How many failed login attempts should trigger an account lockout?