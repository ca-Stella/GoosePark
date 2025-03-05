Use Case: Verify Login Information

Iteration: 1, last modification: March 5 by Firas

Primary Actor: 

Server (responsible for validating login credentials).

Goal in Context: 

Ensure that a user’s login credentials (username/email and password) are correct before granting access to their account.

Preconditions: 

- The user must be registered and have a verified account.
- The user must provide valid input for the required fields (username, email)
- The server must be online. 

Trigger: 

The user submits their login credentials in the login form through the user interface.

Scenario: 

- The user enters and submits their username/email and password in the login form.
- The system receives the credentials and sends them to the server for validation.
- The server queries the database to check if the provided username/email exists.
- If the username/email exists, the server then retrieves the stored password.
- The server compares the provided password with the stored password.
- If the passwords match, the system generates a session token and grants the user access. 
- The system logs the successful login attempt.
- If the passwords do not match, the system logs the failed attempt. The user is prompted to enter their credentials again. If the user has 5 consecutive failed log in attempts, the system denies further attempts.


Postconditions:

- The user is authenticated and is granted access to their account. 
- A session token is issued. 
- The login attempt (successful or failed) is logged.

Exceptions:

- The user enters invalid username/email credentials. 
- The user enters an incorrect password. 
- The user has 5 consecutive failed login attempts.
- The server is down.

Priority: Essential. This is a core security feature required to prevent unauthorized access. 

When available: Always.

Frequency of use: Frequent. 

Channel to actor: API Request from user interface.

Secondary Actors: 

- Database System.

Channel to Secondary Actors: 

Database queries. 

Open Issues: 

- Should multi-factor authentication be implemented ?
- How many failed login attempts should trigger an account lockout?