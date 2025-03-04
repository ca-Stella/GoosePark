Use Case: Reset Password

Iteration: 1, last modification: March 4 by Firas

Primary Actor: User

Goal in Context: 

Allow a registered user to reset their password. 

Preconditions: 

- The user must have a registered account.
- The platform must be online. 
- The player must have access to their registered email (if resetting from the login screen).
- The player must be logged in (if resetting from profile settings).

Trigger: 

- The user selects the "forgot password?" option on the login screen.
- The user selects the "reset password" option from their profile settings. 

Scenario: 

Scenario 1 (Resetting password via login page): 

- The user clicks on the "forget password" link on the login page.
- The user is prompted to enter their registered email.
- The user enters their email.
- The system sends a password reset link to the user's email.
- The user accesses the link and follows the instructions to reset their password. 
- If the password is valid, the system updates the user's password in the database. 
- The user gets a confirmation email that their password was reset. 
- The player can now login using their new password.

Scenario 2 (Resetting password via profile settings):

- The user navigates to their profile settings. 
- The user selects the "reset password" option. 
- The user enters their new password and their current password for verification.
- The system validates both passwords. 
- If valid, the system updates the user's password in the database. 
- The user gets a confirmation email that their password was reset. 
- The player can now login using their new password.

Postconditions:

- The user's password is updated. 
- The user can now use the new password to login.

Exceptions: 

- Email entered by the user is invalid.
- The user attempts to reset their password after the reset link has expired.
- New password entered by the user is weak.
- User enters incorrect current password when resetting via profile settings.
- Server is down. 

Priority: High. Ability to reset is critical for account security and user experience. 

When available: Always.

Frequency of use: Frequently. 

Channel to actor: Through the user interface. 

Secondary Actors: 

- Authentication server. 
- User database. 
- Email Service. 

Channel to Secondary Actors: 

- API requests. 
- Database queries. 
- Email API calls.

Open Issues: 

- Should additional verification such as security questions be implemented ?
- How long should the password reset link remain valid ?



