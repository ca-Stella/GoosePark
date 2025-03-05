Use Case: Modify Profile Information 

Iteration: 1, last modification: March 5 by Firas

Primary Actor: 

User (A registered player).

Goal in context: 

Allow a registered user to update their profile information. 

Preconditions: 

- The user must be registered and have a verified account. 
- The user must be logged into their account. 
- The server must be online. 

Trigger: 

The user selects the "Edit Profile" option from the user interface. 

Scenario: 

- The user navigates to their profile page. 
- The user clicks on the "Edit Profile" button.
- The system retrieves and displays the user's current profile information.
- The user modifies the desired profile fields (eg. username, email).
- The system validates the new input.
- The user saves their changes by clicking on the "Save Changes" button.
- The system updates the profile information in the database.
- A success message is displayed. 
- The user sees the updated profile reflecting the new changes.

Postconditions: 

- The user's updated profile information is stored in the database.
- The new information is reflected in all relevant areas.

Exceptions: 

- The user enters invalid input in either of the fields. 
- The database update fails. 
- The user's session expires during the modification.
- The server is down.

Priority: High. Updating profile information is essential for user engagement and personalization. 

When available: Always. 

Frequency of use: Moderate. 

Channel to actor: User interface. 

Secondary actors: 

- Server
- Database System

Channel to secondary actors: 

- Server: API Requests 
- Database System: The server interacts with the database to store and fetch profile information.

Open Issues: 

- Should there be an approval process for username changes to prevent abuse?
- Should users receive a confirmation email after profile updates?



