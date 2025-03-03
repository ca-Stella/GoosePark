# Code Style

## Project Structure Conventions
### Naming
Refer to the table for naming style:

| Type                | Case             | example               |
|---------------------|------------------|-----------------------|
| Directory           | snake case       | `snake_case_dir`      |
| Documentation Files | snake case       | `use_case_diagram.md` |
| Code Files          | pascal case      | `ThisIsAClass.java`   |
| Methods             | camel case       | `thisIsMethod()`      |
| Instance variables  | camel case       | `numberVariable`      |
| Constant variables  | upper snake case | `THIS_DOESNT_CHANGE`  |

Packages and directories should be named such that it is clear what type of content they contain, and that they are
distinct from other directories.

Methods and variables should be descriptive and unique such that their purpose in the code is evident and are not
confused with other variables or methods.

Template files should have `_template` included in the file name for clarity.

### File Placement
Backend classes belong in /data
gui related classes belong in /app
server related classes belong in /net

All files should be placed in existing directories unless it aids in the clarity of the overall project structure.
Such that directories groups closely related files together in one place.

Use case descriptions and diagrams go in the `use_case_descriptions` directory and then into your team's subdirectory.
Class structure diagram go in the `structure_diagrams` directory and then into your team's subdirectory.

## Git Conventions
### Commits
Commits should be treated like methods, each having it's own single purpose, we want high cohesion! If there a multiple
different changes happening in a single commit then it should probably be split into their own commits.

Make sure to review your commits with `git show` before pushing to a branch, if there are any minor mistakes that have
been made use `git commit --amend` to fix them in the same commit so that there aren't multiple commits fixing trivial
issues. **DO NOT** create commits titled "*fixed typos*".
If you notice small issues in parts of the code not relating to your patch, please resist the urge to fix them
in your commit, it's better practice to notify the team working on that code.
Likewise, please fix minor issues if it is within the region of code that is affected by your patch.

### Commit Messages
Commit message should provide a detailed description on not only what was changed but the reason for the changes, this
will make it easy to understand the purpose of each commit if any merge conflicts arise.

If a commit message cannot fit into 50 characters on the first line, create a commit header
(which must be at most 50 characters) that gives a general overview, and specify further details of what the purpose of
the commit is in the commit body which must be seperated from the header by a blank line.
Lines in the body of the commit message should not be longer than 70 characters.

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

### Indentation and Tabs
Four spaces should be used for indentation.
Tabs must be set to be 8 spaces (not 4).

### Line length and wrapping
Hard wrap at 92 characters but try to keep lines shorter than 80 characters.
If a line is going to be longer than the 80 character line limit, the line should be wrapped. If the line is
Generally a line break should be after a comma and the new line should be aligned at the same level as the original
expression.
Reference the *Oracle Code Conventions* document for examples.

## Comments
### Beginning Comments
All files should begin with a comment that lists the developer(s), creation date, and short file description.
For example:
```
/**
 * Classname
 *
 * This file is an example and does something important
 *
 * @author Person1
 * @author Person2
 */
```

### Method and Class comments
Use JavaDoc for documentation of the purpose of methods and classes. A JavaDoc comment is only required for methods
or classes that are not trivial upon reading. Ideally the code should speak for itself.

### Inline Comments
Inline comments should use the `// ...` formatting, for example:\
`code here // comment goes here`


## References
This document is based off of the ideas found in the *Oracle Code Conventions* document,
as well as in the *Lustre Code Style Guidelines*.

https://www.oracle.com/technetwork/java/codeconventions-150003.pdf (*Oracle Code Conventions*)\
https://wiki.lustre.org/Lustre_Coding_Style_Guidelines (*Lustre Coding Style Guidelines*)
