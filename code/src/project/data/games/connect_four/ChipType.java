package project.data.games.connect_four;

/**
 * Chips used in the connect 4 game:
 * 1. RED: Opponent piece.
 * 2. GREEN: Player piece.
 * 3. NONE: empty tile.
 * 4. BOMB: explosive piece.
 * 5. GRAVITY: antigravity.
 * 6. RAINBOW: can be used by either player for win condition.
 * 7. HOLLOW: used for UI to indicate possible move.
 */
public enum ChipType {

    RED, GREEN, NONE, BOMB, NOPE, GRAVITY, RAINBOW, HOLLOW;

    //Helper method to check if it is a special chip
    public boolean isSpecial(){
        return (this == BOMB) || (this == GRAVITY) || (this == RAINBOW) || (this == NOPE);
    }

    //Helper method to check if its a regular/player chip
    //TODO: once we decide on final colour remove extra ones
    public boolean isRegular(){
        return (this == RED) || (this == GREEN);
    }

    //Helper method to check if it's an empty tile
    public boolean isEmpty(){
        return (this == NONE);
    }
}
