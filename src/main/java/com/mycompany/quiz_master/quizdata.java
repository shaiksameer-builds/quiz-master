package com.mycompany.quiz_master;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores and provides the multiple-choice questions for the QuizMaster application.
 */
public class quizdata {

    private final List<questions> questionList;

    /**
     * Creates the quiz data object and initializes all quiz questions.
     */
    public quizdata() {
        questionList = new ArrayList<>();
        loadQuestions();
    }

    /**
     * Loads all quiz questions into the question list.
     */
    private void loadQuestions() {
        // ---------------- Java programming ----------------
        questionList.add(new questions(
                "Which keyword is used to create a new object in Java?",
                "new",
                "create",
                "object",
                "make",
                "new"));

        questionList.add(new questions(
                "Which method is the entry point of a Java application?",
                "start()",
                "main()",
                "run()",
                "init()",
                "main()"));

        // ---------------- Object-oriented programming ----------------
        questionList.add(new questions(
                "Which OOP concept allows a class to acquire the properties of another class?",
                "Encapsulation",
                "Polymorphism",
                "Inheritance",
                "Abstraction",
                "Inheritance"));

        questionList.add(new questions(
                "Which OOP principle is achieved by making fields private and providing getters and setters?",
                "Encapsulation",
                "Inheritance",
                "Overloading",
                "Compilation",
                "Encapsulation"));

        // ---------------- Computer fundamentals ----------------
        questionList.add(new questions(
                "What does CPU stand for?",
                "Central Processing Unit",
                "Computer Personal Unit",
                "Central Program Utility",
                "Control Processing Utility",
                "Central Processing Unit"));

        questionList.add(new questions(
                "How many bits are there in one byte?",
                "4",
                "8",
                "16",
                "32",
                "8"));

        // ---------------- Data structures ----------------
        questionList.add(new questions(
                "Which data structure follows the Last In, First Out (LIFO) principle?",
                "Queue",
                "Array",
                "Stack",
                "Linked List",
                "Stack"));

        questionList.add(new questions(
                "Which data structure follows the First In, First Out (FIFO) principle?",
                "Stack",
                "Queue",
                "Tree",
                "Graph",
                "Queue"));

        // ---------------- Operating systems ----------------
        questionList.add(new questions(
                "Which of the following is an example of an operating system?",
                "Linux",
                "Java",
                "MySQL",
                "Chrome",
                "Linux"));

        questionList.add(new questions(
                "What is the main function of an operating system's scheduler?",
                "Store files on disk",
                "Decide which process runs on the CPU",
                "Connect to the internet",
                "Compile source code",
                "Decide which process runs on the CPU"));

        // ---------------- Database fundamentals ----------------
        questionList.add(new questions(
                "Which SQL command is used to retrieve data from a database?",
                "INSERT",
                "UPDATE",
                "DELETE",
                "SELECT",
                "SELECT"));

        questionList.add(new questions(
                "What is a primary key in a database table?",
                "A column that uniquely identifies each row",
                "A column that stores only text",
                "A key used to encrypt the table",
                "A duplicate copy of the table",
                "A column that uniquely identifies each row"));
    }

    /**
     * Returns the complete collection of quiz questions.
     *
     * @return the list of all questions
     */
    public List<questions> getQuestions() {
        return questionList;
    }

    /**
     * Returns the total number of questions.
     *
     * @return the number of questions
     */
    public int getTotalQuestions() {
        return questionList.size();
    }

    /**
     * Returns the question at the specified index.
     *
     * @param index the zero-based index of the question
     * @return the question at the given index
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public questions getQuestion(int index) {
        if (index < 0 || index >= questionList.size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid question index: " + index
                    + ". Valid range is 0 to " + (questionList.size() - 1) + ".");
        }
        return questionList.get(index);
    }

    /**
     * Returns the question collection without allowing external modification.
     *
     * @return an unmodifiable view of the question list
     */
    public List<questions> getAllQuestions() {
        return Collections.unmodifiableList(questionList);
    }
}