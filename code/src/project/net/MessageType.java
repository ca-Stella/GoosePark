package project.net;

import java.io.Serializable;

/**
 * Enum for types of message that can be sent to the Server and back to the Client.
 *
 * If there is a type of message you believe is missing for your purposes, you can
 * add one.
 */
public enum MessageType implements Serializable {
    LOGIN,
    LOGOUT,
    SEND_MOVE,
    RECEIVE_MOVE,
    JOIN_QUEUE,
    LEAVE_QUEUE,
    SEND_CHAT_MESSAGE,
    RECEIVE_CHAT_MESSAGE
}
