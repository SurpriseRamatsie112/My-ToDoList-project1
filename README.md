SimpleGUI To-Do List

A simple desktop To-Do List application built in Java using Swing.

Features

- Add tasks to the list by typing into a text field and clicking the "Save!" button.
- Display tasks with checkboxes for marking completion.
- When a task is checked, the task text gets a strikethrough style to indicate completion.
- Scrollable task list to accommodate many tasks.
- Simple, clean UI built with Java Swing components.

How to Run

1. Ensure you have Java JDK installed (version 8 or higher).
2. Compile the program:
   ```bash
   javac -d . SimpleGUI.java

Project Structure 

za/
└── co/
    └── projects/
        └── SimpleGUI.java


Code Highlights

Uses JFrame, JPanel, JScrollPane, and JCheckBox for UI.

Tasks are added dynamically to a vertically stacked panel (BoxLayout).

Strikethrough effect is applied via TextAttribute.STRIKETHROUGH when tasks are checked.

Uses absolute positioning for main components.


Future Improvements

Persist tasks between sessions (save/load from a file).

Allow task deletion.

Add task editing functionality.

Improve UI layout responsiveness.

Add categories or priorities.
