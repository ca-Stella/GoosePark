# Code Style

## Project Structure Conventions
### Naming
Refer to the table for naming style:

| Type                | Case       | example               |
|---------------------|------------|-----------------------|
| Directory           | snake case | `snake_case_dir`      |
| Documentation Files | snake case | `use_case_diagram.md` |
| Code Files          |            | ``                     |

### File Placement
Backend classes belong in /data
gui related classes belong in /app
server related classes belong in /net

## Git Conventions
### Commit Messages
If a commit message cannot fit into 50 characters on the first line, create a commit header
(which must be at most 50 characters) that gives a general overview, and specify further details of what the purpose of
the commit is in the commit body which must be seperated from the header by a blank line.

### Branch Naming
Branches should be named according to the feature of the code that they are focused on. Going from broad subjects to
specific topics. For example:\
`dev -> game_logic -> chess -> add_capture_functionality`

## Code Conventions
### Ordering
The class fields should with static variables first then instance variables second. Within these sections they should
appear in the following order:
1. `public`
2. `protected`
3. `private`

Methods should be grouped by functionality, such that methods that are related to each other should be adjacent.

Accessors (Getters and Setters) should be placed at the bottom of the class.

### Beginning Comments
All files should begin with a comment that lists the developer(s), creation date, and short file description.
For example:
```
/*
 * Classname
 *
 * This file is an example and does something important
 *
 * Author: Person1
 * Author: Person2
 */
```

### Indentation and Tabs
Four spaces should be used for indentation.
Tabs must be set to be 8 spaces (not 4).

### Line length
Hard wrap at 92 characters but try to keep lines shorter than 80 characters.

### Line wrapping
If a line is going to be more than 4 characters longer than the 80 character line limit, the line should be wrapped.
Generally a line break should be after a comma and the new line should be aligned at the same level as the original
expression.
Reference the *Oracle Code Conventions* document for examples.

## References
This document is based off of the ideas found in the *Oracle Code Conventions* document,
as well as in the *Lustre Code Style Guidelines*.

https://www.oracle.com/technetwork/java/codeconventions-150003.pdf (*Oracle Code Conventions*)\
https://wiki.lustre.org/Lustre_Coding_Style_Guidelines (*Lustre Coding Style Guidelines*)
