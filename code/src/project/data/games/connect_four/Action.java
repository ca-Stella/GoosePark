package project.data.games.connect_four;

/***
 * This enums are used to describe the action taken by a player:
 * None: initial state of the board
 * Default: played a piece
 * Gravity_Change: instead of playing a piece, the player changed gravity of the board.
 * Others: any other action that requires tailored information for the server must be listed here. (for example,
 * gravity chip requires exact coordinates for row and col while a normal chip only requires col)
 */
public enum Action {
    DEFAULT,GRAVITY_CHANGE,GRAVITY_CHIP,NONE,BOMB
}
