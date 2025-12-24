# dsaa-lab02-linked-list-and-doc-parser

This repository contains the solution for **DSAA Lab 02**.  
The project is a **command-line Java application** that implements a custom singly linked list and processes documents with link identifiers.

---

## Features

### 1. Custom Singly Linked List
- Own implementation of a **one-way (singly) linked list**
- List behavior defined via an interface
- Supports basic list operations

---

### 2. Document Reading & Link Parsing
- Reads a document line by line from **standard input**
- Document reading ends when the line `eod` is entered
- Extracts and prints **valid link identifiers** that start with `link=`

---

## Project Structure

```text
dsaa.lab02
├── Main.java
├── Document.java
├── Link.java
├── IList.java
└── OneWayLinkedList.java
```