package project.net;

/**
 * Enum for types of requests that can be sent to the Server and back to the Client.
 *
 * If there is a type of request you believe is missing for your purposes, you can
 * add one.
 */
public enum RequestType {
    LOGIN,
    LOGOUT,
    SEND_MOVE,
    RECEIVE_MOVE,
    JOIN_QUEUE,
    LEAVE_QUEUE,
    SEND_CHAT_MESSAGE,
    RECEIVE_CHAT_MESSAGE
}
