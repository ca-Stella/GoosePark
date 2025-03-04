**Use case**: Send friend request

**Iteration**: # 1, last modification: March 3 by Katie

**Primary Actor**:
Player who wants to send a friend request to another player.

**Goal in context**:
Allow a user to send a friend request to another user, enabling them to connect and interact within the network.

**Preconditions**:
- The device must be powered on
- The sender must be logged into their account.
- The recipient must have an active account.

**Trigger**:
The user initiates the friend request manually by searching for the recipient or selecting them from a suggested list.

**Scenario**:
1. The user navigates to the recipient's profile or a friend suggestion list.
2. The user clicks the "Send Friend Request" button.
3. The system sends a friend request notification to the recipient.
4. The recipient sees the request and can choose to accept, reject, or ignore it.
5. The sender receives a notification when the request is accepted or rejected.

**Post conditions**:
1. Success: The request is successfully sent, and the recipient is notified.

**Exceptions**:
1. Request Already Sent – If a friend request has already been sent, the system prevents duplicate requests and informs the sender.
2. Recipient Account Inactive – If the recipient's account is deactivated, the system notifies the sender that the request cannot be sent.

**Priority**: Essential – Important for social engagement within the platform.

**When available**:
Available anytime the sender is logged in and has access to the friend request feature.

**Frequency of use**:
Regularly used, especially when discovering new users or building connections.

**Channel to actor**:
Graphical User Interface (GUI) – Through user profile pages, search results, or friend suggestions.

**Secondary actors**:
- Recipient (Friend Request Receiver) – Can accept, reject, or ignore the request.
- System Notification Service – Handles request notifications for both sender and recipient.

**Channel to secondary actors**:
- In-app notifications

**Open issues**:
1. Adding an option to customize friend request messages.