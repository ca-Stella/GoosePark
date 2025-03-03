**Use case**: Check for Check  

**Iteration**: #1, last modification: March 2nd by Eric Moore  

**Primary Actor**: Player  

**Goal in context**: Detect if the opponent’s king is under attack after a move.  

**Preconditions**:  
1. A valid move has been executed.  
2. The game is in progress.  

**Trigger**: Completion of a player’s move.  

**Scenario**:  
1. System evaluates all pieces’ potential moves.  
2. System checks if any piece can attack the opponents king.  

**Post conditions**:  
- Check status is updated (e.g., king highlighted).  

**Exceptions**:  
N/A 

**Priority**: **Essential**. Core to game rules.  

**When available**: By end of demo 2  

**Frequency of use**: After every move.  

**Channel to actor**: GUI (visual/audio alert).  

**Secondary actors**: None.  

**Channel to secondary actors**: N/A  

**Open issues**:  
N/A