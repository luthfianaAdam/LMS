package Final_Exam.lms.module1;

import Final_Exam.lms.model.Submission;
import Final_Exam.lms.model.Submission.SubmissionStatus;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;


public class SubmissionEngine {

    private final Queue<Submission> submissionQueue;
    private final Deque<Submission> undoStack;
    private final Map<String, Submission> submissionIndex;

    // Constructor
    public SubmissionEngine() {
        this.submissionQueue = new ArrayDeque<>();
        this.undoStack       = new ArrayDeque<>();
        this.submissionIndex = new HashMap<>();
    }

    // Menambahkan Submission
    public void addSubmission(Submission submission) {
        if (submissionIndex.containsKey(submission.getSubmissionID())) {
            throw new IllegalArgumentException(
                "Duplicate submissionID: " + submission.getSubmissionID()
            );
        }

        // Enqueue
        submissionQueue.offer(submission);

        // Push ke stack
        undoStack.push(submission);

        // Indexing
        submissionIndex.put(submission.getSubmissionID(), submission);

        System.out.println(submission.getSubmissionID()
            + " masuk queue. Queue size: " + submissionQueue.size());
    }

    // Undo Submission dari Stack
    public Optional<Submission> undoSubmission() {
        // Pop dari stack sampai bertemu status PENDING
        while (!undoStack.isEmpty()) {
            Submission sub = undoStack.pop();

            if (sub.getStatus() == SubmissionStatus.PENDING) {
                sub.setStatus(SubmissionStatus.CANCELLED);

                System.out.println("Cancel submission: "
                    + sub.getSubmissionID()
                    + " oleh: " + sub.getStudentID());

                return Optional.of(sub);
            }
        }

        System.out.println("Stack kosong");
        return Optional.empty();
    }

    // Proses Submission, Ubah status dari PENDING ke GRADED
    public Optional<Submission> processSubmission() {
        while (!submissionQueue.isEmpty()) {
            Submission next = submissionQueue.poll(); // dequeue O(1)

            // Skip status CANCELLED
            if (next.getStatus() == SubmissionStatus.CANCELLED) {
                System.out.println("Skip cancelled submission "
                    + next.getSubmissionID());
                continue;
            }

            // Grading, ubah status menjadi GRADED
            next.setStatus(SubmissionStatus.GRADED);
            System.out.println("Submission " + next.getSubmissionID() + " Processed");

            return Optional.of(next);
        }

        System.out.println("Submission queue kosong");
        return Optional.empty();
    }

    // Proses semua submission
    public void processAllSubmissions() {
        System.out.println("Processing submission..");
        int count = 0;
        while (!submissionQueue.isEmpty()) {
            Optional<Submission> result = processSubmission();
            if (result.isPresent()) count++;
        }
        System.out.println("Processed " + count + " submission(s).\n");
    }

    // Search submission by submissionID
    public Optional<Submission> searchSubmission(String submissionID) {

        Submission sub = submissionIndex.get(submissionID); // O(1)

        if (sub != null) {
            System.out.println("Submission " + submissionID + " ditemukan\n" + sub + "\n");
            return Optional.of(sub);
        } else {
            System.out.println("Submission " + submissionID + " tidak ditemukan\n");
            return Optional.empty();
        }
    }

    // Count total object dalam queue
    public int getQueueSize() {
        return (int) submissionQueue.stream()
            .filter(s -> s.getStatus() == SubmissionStatus.PENDING)
            .count();
    }

    // Count total submission
    public int getTotalSubmissions() {
        return submissionIndex.size();
    }

    // Cetak semua isi queue
    public void printQueueState() {
        System.out.println("\nSTATUS QUEUE (" + submissionQueue.size() + " entries)");
        submissionQueue.forEach(s ->
            System.out.println(s.getSubmissionID() + " [" + s.getStatus() + "]")
        );
        System.out.println("Stack top: "
            + (undoStack.isEmpty() ? "empty" : undoStack.peek().getSubmissionID()) + "\n");
    }
}
