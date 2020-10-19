# User Guide

## Quick Start

1. Ensure you have Java 11 or above installed in your Computer.
2. Download the App
3. Run `java -jar Duke.jar` to run the app.
4. After the app is lauching, you will see the greeting from Duke:

```
Hello from
 ____        _        
|  _ \ _   _| | _____ 
| | | | | | | |/ / _ \
| |_| | |_| |   <  __/
|____/ \__,_|_|\_\___|

____________________________________________________________
Hello! I'm Duke
What can I do for you?
____________________________________________________________
```

5. Type the command and enjoy the app!

---

Notes:

+ All commands are case-insensitive
+ Duke supports date function, ensure the date is the format of `yyyy-MM-dd`, e.g. `2020-10-01`; otherwise the date will be treated as string only. 

**Types of tasks support**

+ todo`[T]`: tasks without any date/time attached to it
+ deadline `[D]`: tasks that need to be done before a specific date/time
+ event `[E]`: tasks that start at a specific time and ends at a specific time

## Add todo: `todo DESCRIPTION`

```
todo DESCRIPTION
```

Example input:

```
todo RETURN BOOK
```

Example output:

```
____________________________________________________________
Got it. I've added this task: 
[T][✘]return book
Now you have 8 tasks in the list.
____________________________________________________________
```

## Add deadline: `deadline DESCRIPTION /by DUE_DATE`

```
deadline DESCRIPTION /by DUE_DATE
```

Note: only date-time in `yyyy-MM-dd` format will be parsed as datetime; otherwise, it will be treated as a string only. 

Example input:

```
deadline assignment 2 /by 2020-10-06
```

Example output:

```
____________________________________________________________
Got it. I've added this task: 
[D][✘]assignment 2 (by: Oct 6 2020)
Now you have 9 tasks in the list.
____________________________________________________________
```

## Add event: `event DESCRITPION /at OCCURRING_DATE`

```
event DESCRITPION /at OCCURRING_DATE
```

Example input:

```
event Quiz /at 2020-10-10
```

Example output:

```
____________________________________________________________
Got it. I've added this task: 
[E][✘]Quiz (at: Oct-10-2020)
Now you have 10 tasks in the list.
____________________________________________________________
```

## Mark the Task as Done: `done INDEX_OF_TASK`

```java
done INDEX_OF_TASK
```

Note: 

+ `INDEX_OF_TASK` corresponds to the output of `list` command, e.g. it starts from 1. 

Example input:

```
done 1
```

Example output:

```
____________________________________________________________
Nice! I've marked this task as done: 
[✓] read book
____________________________________________________________
```

## Delete Task: `delete TASK_INDEX`

```
delete TASK_INDEX
```

Note: Index starts from 1 

Example input:

```
delete 3
```

Example output:

```
____________________________________________________________
Noted. I've removed this task: 
[E][✓]project meeting (at: wednesday, 11:30)
Now you have 9 tasks in the list.
____________________________________________________________
```

## Print `Task` lists: `list`

```java
list
```

Note: all arguments provided with `list` will be ignored. 

Example output:

```
____________________________________________________________
Here are the tasks in your list:
1.[T][✘]read book
2.[D][✘]return book     (by: tmr)
3.[E][✓]project meeting (at: wednesday, 11:30)
4.[T][✓]join club
____________________________________________________________

```

## Find Task Containing Keyword: `find KEYWORD`

```
find KEYWORD
```

Note: the command only accepts 1 keyword; extra keywords will be ignored. 

Example input:

```
find assignment
```

Example output:

```
____________________________________________________________
Here are the matching tasks in your list:
8.[D][✘]assignment 2    (by: Oct 6 2020)
____________________________________________________________
```

## Find Task based on Date: `date yyyy-mm-dd`

```
date yyyy-mm-dd
```

Note: `2020-10-6` is invalid, and it should be written as `2020-10-06`

Example input:

```
date 2020-10-23
```

Example output:

```
____________________________________________________________
Tasks on Oct 23 2020: 
3.[E][✘]lecture (at: Oct-23-2020)
____________________________________________________________
```

## Storage Function

The storage file containing all tasks in task list will be updated each time the user gives the input.

The user can specify **the storage path (relative to the current working-path)**  in the command-line argument:

```
java -jar ip.jar TEXT_FILE_PATH
```

e.g. `java -jar ip.jar data1/test.txt`

If the file does not exist before, a new storage file will be created in the path; otherwise, the file's task information will be loaded into the program. 

Note: If you doesn't find the directory created in the location, please changing your current directory to be the same as the jar file's.

## Exit Program: `bye`

```java
bye
```

Expected output:

```
____________________________________________________________
Bye. Hope to see you again soon!
____________________________________________________________
```

# Command Summary 

+ Add todo: `todo DESCRIPTION`
+ Add deadline: `deadline DESCRIPTION /by DUE_DATE`
+ Add event: `event DESCRITPION /at OCCURRING_DATE`
+ Mark the Task as Done: `done INDEX_OF_TASK`
+ Delete Task: `delete TASK_INDEX`
+ Print `Task` lists: `list`
+ Find Task Containing Keyword: `find KEYWORD`
+ Find Task based on Date: `date yyyy-mm-dd`
+ Exit Program: `bye`