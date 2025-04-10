package project.net;

import java.io.Serializable;

/**
 * Enum for types of message that can be sent to the Server and back to the Client.
 * <p>
 * If there is a type of message you believe is missing for your purposes, you can
 * add one.
 */
public enum MessageType implements Serializable {
    LOGIN,
    LOGOUT,
    SEND_MOVE,
    RECEIVE_MOVE,
    END_GAME,
    JOIN_QUEUE,
    LEAVE_QUEUE,
    MATCH_CREATED,
    SEND_CHAT_MESSAGE,
    RECEIVE_CHAT_MESSAGE,
    SEND_FRIEND_REQUEST,
    RECEIVE_FRIEND_REQUEST,
    SYNCHRONOUS_RESPONSE,
    ACKNOWLEDGEMENT,
    USER_INFORMATION_UPDATED,
    GET_ONLINE_USERS,
    CHALLENGE_PLAYER,
    MATCH_REQUEST,
    SEND_REVOKE_FRIEND_REQUEST,
    RECEIVE_REVOKE_FRIEND_REQUEST,
    CANCEL_CHALLENGE_REQUEST
}
