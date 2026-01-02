
Legacy Java Inventory & Sales System
====================================

Description
-----------
A deliberately "legacy" Java project (~2000 LOC) intended for practice in software re-engineering.
- Java 8 compatible
- No external dependencies
- File-based persistence using CSV and simple text files
- Old-style design choices (singletons, static helpers, manual parsing, minimal error handling)

Contents
--------
- src/com/legacy/inventory/*.java : Java source files
- data/ : sample data files created on first run

How to compile & run
--------------------
1. Compile:
   mkdir -p bin
   javac -d bin src/com/legacy/inventory/*.java
2. Run:
   java -cp bin com.legacy.inventory.Main

Notes for re-engineering practice
---------------------------------
- Try adding unit tests, refactoring singletons, replacing file-based persistence with JDBC,
  modularizing responsibilities, and improving error handling and logging.
