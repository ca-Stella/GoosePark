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
Backend classes belong in `/data`
gui related classes belong in `/app`
server related classes belong in `/net`

The `/test` directory will should be a direct copy of the file structure in `/src`. This means that every test will will
have the same file path as the one that they are test with the exception that the root folder will be `/test`.
Additionally, test file must be prefixed with `Test` to provide clarity as to which one contains the tests.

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
To avoid overly long branch names, each team will use a short prefix in their branches.

| Team                                    | Prefix |
|-----------------------------------------|--------|
| **G**ame **L**ogic and **G**UI          | `glg`  |
| **Net**working                          | `net`  |
| **A**u**th**entication and Profiles     | `ath`  |
| **L**ea**d**er**b**oard and Matchmaking | `ldb`  |

Development branch should be prefixed with `dev`. To allow for smooth integration please create a separate branch for
stubs, tests, and then the code implementation, in the following sequence.\
`dev -> dev_ldb -> dev_ldb_stubs -> dev_ldb_tests -> dev_ldb_[FEATURE]`\
where `dev_ldb` is based off of `dev_ldb` etc.
If you cannot complete an entire test or feature within a single commit, it is best practice to create your own local
branch and only push once the test/feature is finished entirely. Use a `-` to separate the main branch name from the
sub-branch name. For example, if a test relating to leaderboard sorting was too large to finish in a single commit, a
branch would be made named `dev_ldb_tests-sort_by_elo` or something similar.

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

## Development Process
### Test Driven Development
For any given feature of a the code, whether it's a single method or specific sequences of actions, before the code is
developed, a test should be created that goes through what you want the method to achieve, how it achieves that goal is
up to you as the developer.

This workflow will ensure that our code is built with solid foundations, meaning that once a unit test passes then the
goal of that method has been achieved. Once the methods have passed their unit tests, in order to ensure that there is
regression in the code, before pushing any commits, you must first run all of the tests that relate to
the part of the code that you have changed.

### Documentation First
When creating new methods or classes, the first step after creating stubs should be to document them. If a method name
does not immediately make it clear what will be achieved, then it requires documentation. These JavaDoc comments do not
need to explain how the inner logic of the method works, rather it should clearly communicate to others what they should
expect to happen when a certain method is called or what the main functionality that a class provides.

This workflow should allow any developer to read the comment above a stub and know which the intended goal of that
method is and achieve it. Ideally the documentation will go hand in hand with writing the tests, as they both
describe the desired end goal of a given method.

### Test Cohesion and Readability
When writing tests, try to consider what it will look like to another developer, you want the tests to be specific
enough that they know what issue is occurring when a test has failed, however you still need it to be easily readable so
that reading the test name makes sense. There will be some judgement that needs to be made, but as a guide line try to
avoid the following scenarios:
1. **Overly Specific** - Consider seeing the test `testEvaluateStringOpenBrackTwoPlusOneCloseBracketTimesThree()`. Not
   only horrifically long but it's also very unreadable, while it does test one thing and one thing only, it's really
   losing out on clarity and code readability.
2. **Insufficiently Specific** - Consider seeing the test `testCalculator()`. If this test were to begin failing after
   your changes, you aren't able to know what the actual issue is, how should you know what part of the calculator is no
   longer working let alone know what the test itself is even testing.

### Example
Let say you wanted to make a calculator program that could take an expression and evaluate it: `(3+4)*6/2=21`. To
accomplish this you want a method called `float evaluateString(String expression)` that does what you think it does.
Before attempting to create the logic within this method, you would instead create a test that will pass when your
method is functioning correctly.
```Java
// this is what the stub would look like
public float evaluateString(String expression) {
	return 0.0;
}

// these tests would be in the appropriate testCalculator file
@Test
public void testEvaluateStringAddition() {
	assertEquals(3, evaluateString("2+1"));
	assertEquals(15, evaluateString("5+(10)"));
	assertEquals(15, evaluateString("(7+8)"));
	assertThrows(IllegalArgumentException.class, evaluateString("7+"));
	assertEquals(IllegalArgumentException.class, evaluateString("2++2"));
	assertEquals(IllegalArgumentException.class, evaluateString("()+2"));
}

// ...

@Test
public void testEvaluateStringParenthesesAndOrdering() {
	// ...
}
```

## References
This document is based off of the ideas found in the *Oracle Code Conventions* document,
as well as in the *Lustre Code Style Guidelines*.

https://www.oracle.com/technetwork/java/codeconventions-150003.pdf (*Oracle Code Conventions*)\
https://wiki.lustre.org/Lustre_Coding_Style_Guidelines (*Lustre Coding Style Guidelines*)
