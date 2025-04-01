package project.data.games.connect_four;

/**
 * Chips used in the connect 4 game, potentially more than 2 kinds.
 */
public enum ChipType {
    //TODO we need to discuss tile colours as the bomb one cant be yellow due to the design (,,>﹏<,,)
    RED,
    YELLOW,
    BLUE,
    GREEN,
    NONE,       //Represents an empty tile: empty tile
    BOMB,       //Represents special bomb chip: chip that destroys all chips around bomb.
    NOPE,       //Represents special nope chip: chip that undo the other player last move
    GRAVITY,    //Represents special gravity chip: chip that doesn't need a chip below to be at a particular spot
    RAINBOW,    //Represents special rainbow chip: chip that can be used by either player

    HOLLOW;     //Represents highlight around a tile.

    //Helper method to check if it is a special chip
    public boolean isSpecial(){
        return (this == BOMB) || (this == GRAVITY) || (this == RAINBOW) || (this == NOPE);
    }

    //Helper method to check if its a regular/player chip
    //TODO: once we decide on final colour remove extra ones
    public boolean isRegular(){
        return (this == RED) || (this == YELLOW) || (this == BLUE) || (this == GREEN);
    }

    //Helper method to check if it's an empty tile
    public boolean isEmpty(){
        return (this == NONE);
    }
}
