# 🎯 Online Quiz App

## 🎯 Outcome Achieved
✅ **Apply control flow and logic** - Successfully implemented through:
- **Loops**: for loops, while loops, enhanced for-loops
- **Logic**: if-else statements, input validation, scoring logic
- **Collections**: ArrayList, HashMap, Iterator usage

## 🚀 Features Implemented

### 1. **Interactive Quiz System**
- 10 engaging, scenario-based questions covering Java fundamentals
- Real-world contexts (pizza delivery, music playlists, card games, etc.)
- Multiple choice format with instant feedback
- Score tracking and percentage calculation

### 2. **Control Flow Demonstrations**
- **For Loops**: Question iteration and option display
- **While Loops**: Input validation and menu system
- **If-Else Logic**: Grade calculation and performance feedback
- **Enhanced For-Loop**: Used in collections demonstration

### 3. **Collections Framework Usage**
- **ArrayList**: Dynamic question storage and topic management
- **HashMap**: Key-value pair demonstrations
- **Iterator**: Safe collection traversal examples
- **Collections.sort()**: Alphabetical sorting demonstration
- **Collections.shuffle()**: Random ordering demonstration

### 4. **User Input Handling**
- Scanner class implementation for multiple input types
- Input validation with error handling
- User-friendly prompts and clear instructions

## 📝 Quiz Topics Covered

| Question | Topic | Real-World Scenario |
|----------|-------|-------------------|
| 1 | Java Loops | 🍕 Pizza delivery route |
| 2 | Enhanced For-Loop | 🛒 Shopping list iteration |
| 3 | Multiple User Inputs | 🎮 Gaming app input system |
| 4 | Switch-Case vs If-Else | 🍔 Restaurant menu selection |
| 5 | Java Collections | 📱 Social media data storage |
| 6 | ArrayList | 🎵 Dynamic music playlist |
| 7 | Iterators | 📧 Safe email processing |
| 8 | Map Interface | 🎓 Student grade storage |
| 9 | List Sorting | 🏆 Game leaderboard ranking |
| 10 | Element Shuffling | 🃏 Card deck randomization |

## 🛠️ Technical Implementation

### **Classes & Structure**
```java
OnlineQuizApp
├── Question (Inner Class)
│   ├── questionText: String
│   ├── options: String[]
│   └── correctOption: int
└── Quiz (Inner Class)
    ├── allQuestions: List<Question>
    ├── playerScore: int
    ├── input: Scanner
    └── Methods for quiz management
```

### **Key Methods**
- `createQuestions()`: Initializes all quiz questions
- `runQuiz()`: Main quiz execution flow
- `askQuestion()`: Displays individual questions
- `getUserInput()`: Handles user input with validation
- `showResults()`: Displays final score and grade
- `showCollectionsDemo()`: Demonstrates Java Collections

## 🎮 How to Run

### **Prerequisites**
- Java JDK 8 or higher
- Command line/terminal access

### **Compilation & Execution**
```bash
# Compile the Java file
javac OnlineQuizApp.java

# Run the application
java OnlineQuizApp
```

### **Menu Options**
1. **Take the Quiz** - Start the interactive quiz
2. **See Collections Demo** - View ArrayList, Map, sorting examples
3. **Exit Program** - Close the application

## 📊 Scoring System

| Score Range | Grade | Performance Level |
|-------------|-------|------------------|
| 90-100% | A+ | Excellent! |
| 80-89% | A | Very Good! |
| 70-79% | B+ | Good! |
| 60-69% | B | Above Average |
| 50-59% | C | Average |
| Below 50% | D | Needs Improvement |

## 🎯 Learning Outcomes Achieved

### **1. Loops Implementation**
- **For Loops**: Question iteration, option display
- **While Loops**: Menu system, input validation
- **Enhanced For-Loops**: Collection traversal

### **2. Logic & Control Flow**
- **If-Else Chains**: Grade calculation, menu selection
- **Boolean Logic**: Answer validation, score tracking
- **Input Validation**: Error handling with appropriate feedback

### **3. Collections Framework**
- **ArrayList**: Dynamic storage of questions and demo data
- **HashMap**: Key-value pair storage for definitions
- **Iterator Concept**: Explained through email processing scenario
- **Collections Utility**: sort() and shuffle() methods
