package Final_Exam.lms.main;

import Final_Exam.lms.model.Submission;
import Final_Exam.lms.module1.SubmissionEngine;
import Final_Exam.lms.module2.ExpressionHandler;

public class LMSDemo {

    private static final String line1 =
        "═══════════════════════════════════════════════════════════";
    private static final String line2 =
        "-----------------------------------------------------------";

    public static void main(String[] args) {

        System.out.println("LMS DEMO");

        demoModule1();
        demoModule2();
    }

    // Demo Modul 1
    private static void demoModule1() {
        System.out.println("MODULE 1 - ASSIGNMENT SUBMISSION ENGINE");
        System.out.println(line1);

        SubmissionEngine engine = new SubmissionEngine();

        // Mahasiswa Submit Assignment
        System.out.println("\nSUBMIT ASSIGNMENT");
        System.out.println(line2);

        Submission s1 = new Submission("S001", "2499101001", "A001", "2499101001_answer.pdf");
        Submission s2 = new Submission("S002", "2499101002", "A002", "2499101002_answer.pdf");
        Submission s3 = new Submission("S003", "2499101003", "A003", "2499101003_answer.pdf");
        Submission s4 = new Submission("S004", "2499101004", "A004", "2499101004_answer.pdf");
        Submission s5 = new Submission("S005", "2499101005", "A005", "2499101005_answer.pdf");

        engine.addSubmission(s1);
        engine.addSubmission(s2);
        engine.addSubmission(s3);
        engine.addSubmission(s4);
        engine.addSubmission(s5);

        engine.printQueueState();

        // Undo Submission
        System.out.println("\nUNDO SUBMISSION");
        System.out.println(line2);

        engine.undoSubmission();

        // Resubmit Submission
        Submission s5v2 = new Submission("S006", "2499101005", "A005", "2499101005_answer_v2.pdf");
        engine.addSubmission(s5v2);

        engine.printQueueState();

        // Search by submissionID
        System.out.println("\nSEARCH BY SUBMISSIONID");
        System.out.println(line2);

        engine.searchSubmission("S003");
        engine.searchSubmission("S010"); // Not found

        // Proses Antrian Submission
        System.out.println("\nPROSES ANTRIAN SUBMISSIONn");
        System.out.println(line2);

        engine.processAllSubmissions();

        // Search by submissionID setelah grading
        System.out.println("\nCHECK STATUS SETELAH GRADING");
        System.out.println(line2);
        System.out.println("\nTotal submissions tracked: " + engine.getTotalSubmissions());
        engine.searchSubmission("S003");

    }

    // Demo Modul 2
    private static void demoModule2() {
        System.out.println("\n\nMODULE 2 - AUTO-GRADING EXPRESSION EVALUATOR");
        System.out.println(line1);

        ExpressionHandler handler = new ExpressionHandler();

        // ----- Test Case 3: Numeric evaluation with full pipeline ------------
        System.out.println("\nTest 1");
        System.out.println(line2);
        handler.evaluateInfix("5 + 3 * 2");

        // ----- Test Case 4: Parentheses change result ------------------------
        System.out.println("Test 2");
        System.out.println(line2);
        handler.evaluateInfix("(3 + 4) * 5");

        // ----- Test Case 5: Exponentiation (right-associative) ---------------
        System.out.println("Test 3");
        System.out.println(line2);
        // Right-assoc: 2 ^ (3^2) = 2^9 = 512
        handler.evaluateInfix("2 ^ 2 ^ 3");

        // ----- Test Case 6: Complex nested expression -------------------------
        System.out.println("Test 4 - Complex Expression");
        System.out.println(line2);
        handler.evaluateInfix("(18 + 5) * 10 / 5 - 7");

        // ----- Test Case 7: Division by zero (error handling) ----------------
        System.out.println("Test 5 - Error Handling");
        System.out.println(line2);
        try {
            handler.evaluateInfix("7 / 0");
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage() + "\n");
        }
    }
}
