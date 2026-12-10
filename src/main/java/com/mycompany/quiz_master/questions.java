package com.mycompany.quiz_master;

/**
 * Represents a single multiple-choice quiz question for QuizMaster.
 */
public class questions {

    private final String questionText;
    private final String option1;
    private final String option2;
    private final String option3;
    private final String option4;
    private final String correctAnswer;

    /**
     * Creates a new multiple-choice question.
     *
     * @param questionText  the text of the question
     * @param option1       the first answer option
     * @param option2       the second answer option
     * @param option3       the third answer option
     * @param option4       the fourth answer option
     * @param correctAnswer the correct answer; must match one of the four options
     * @throws IllegalArgumentException if any value is null or empty, or if the
     *                                  correct answer does not match any option
     */
    public questions(String questionText, String option1, String option2,
                     String option3, String option4, String correctAnswer) {

        validateText(questionText, "Question text");
        validateText(option1, "Option 1");
        validateText(option2, "Option 2");
        validateText(option3, "Option 3");
        validateText(option4, "Option 4");
        validateText(correctAnswer, "Correct answer");

        this.questionText = questionText.trim();
        this.option1 = option1.trim();
        this.option2 = option2.trim();
        this.option3 = option3.trim();
        this.option4 = option4.trim();
        this.correctAnswer = correctAnswer.trim();

        if (!matchesAnyOption(this.correctAnswer)) {
            throw new IllegalArgumentException(
                    "Correct answer must match one of the four options.");
        }
    }

    // ----------------------------------------------------------------
    // Getter methods
    // ----------------------------------------------------------------

    public String getQuestionText() {
        return questionText;
    }

    public String getOption1() {
        return option1;
    }

    public String getOption2() {
        return option2;
    }

    public String getOption3() {
        return option3;
    }

    public String getOption4() {
        return option4;
    }

    /**
     * Returns all four options as an array, in order (option 1 to option 4).
     */
    public String[] getOptions() {
        return new String[] { option1, option2, option3, option4 };
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    // ----------------------------------------------------------------
    // Answer checking
    // ----------------------------------------------------------------

    /**
     * Checks whether the selected answer is the correct one.
     *
     * @param selectedAnswer the answer chosen by the user
     * @return true if the selected answer matches the correct answer, false otherwise
     */
    public boolean isCorrect(String selectedAnswer) {
        if (selectedAnswer == null) {
            return false;
        }
        return correctAnswer.equals(selectedAnswer.trim());
    }

    // ----------------------------------------------------------------
    // Helper methods
    // ----------------------------------------------------------------

    private static void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or empty.");
        }
    }

    private boolean matchesAnyOption(String answer) {
        return answer.equals(option1)
                || answer.equals(option2)
                || answer.equals(option3)
                || answer.equals(option4);
    }

    @Override
    public String toString() {
        return "questions{"
                + "questionText='" + questionText + '\''
                + ", option1='" + option1 + '\''
                + ", option2='" + option2 + '\''
                + ", option3='" + option3 + '\''
                + ", option4='" + option4 + '\''
                + ", correctAnswer='" + correctAnswer + '\''
                + '}';
    }
}