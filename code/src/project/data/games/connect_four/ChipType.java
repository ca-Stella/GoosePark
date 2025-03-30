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
    NONE,       //Represents an empty tile
    BOMB,       //Represents special bomb chip
    NOPE,       //Represents special nope chip TODO does this block anotehr player from playing a special chip??
    GRAVITY,    //Represents special gravity chip
    EXPANSION;  //Represents special expasion chip
    // TODO I am still confused as what expansion does exactly so I have yet to design a chip for it (ᵕ—ᴗ—)


    //Helper method to check if it is a special chip
    public boolean isSpecial(){
        return (this == BOMB) || (this == GRAVITY) || (this == EXPANSION) || (this == NOPE);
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
