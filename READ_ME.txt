Note (Dec 15, 2025)

Library Management System (Console)

this project is one of the Final PT from my OOP Subject from my second year. I finished this project at November 25, 2024, few days 
before the project deadline. This project is just a typical normal Library Management System with Serialization for data saving after
the program end. Initialy this program was suppose to have GUI with full user interface, but due to time constrains and my knowledge
of my coding in that time, i instead focuses on it being a console output now. I'll maybe try to build a Library Management System 
with GUI in the future, but for now, this is the final output of my Library Management System (Console) for my OOP Subject.

the way you clear out all of the data in the system, just delete both LibraryInfo.ser and UserInfo.ser to completley wiped out
the data.

the one in the repo is clear, which means theres no data.

When there is no data (no .ser file) follow this steps
1. in the App.java file,  find the "app.deserialized()" line and make it comment, as it will avoid the "FileNotFound" Exception
2. After using the system and creating users, and turing off the system, you'll notice that theres a new file (LibraryInfo.ser
and UserInfo.ser) added in the system, before running the system back again, make sure to remove the comment "app.deserialized()",
so that the system can read all of the data in the .ser file (that contains all of the data).
3. If you want to clear oud the data, just delete both LibraryInfo.ser and UserInfo.ser to completley wiped out
the data. and make sure to go back at step 1 to run the system smoothly again.