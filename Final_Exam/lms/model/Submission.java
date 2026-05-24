package Final_Exam.lms.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Submission {

    private final String submissionID;
    private final String studentID;
    private final String assignmentID;
    private final LocalDateTime timestamp;
    private final String file;

    // Status tracking
    private SubmissionStatus status;

    public enum SubmissionStatus {
        PENDING,       // In queue, not yet processed
        GRADED,        // Evaluation complete
        CANCELLED      // Undone by student
    }

    // Constructor
    public Submission(String submissionID, String studentID, String assignmentID, String file) {
        // Validasi null
        if (submissionID == null || submissionID.isBlank())
            throw new IllegalArgumentException("submissionID kosong");
        if (studentID == null || studentID.isBlank())
            throw new IllegalArgumentException("studentID kosong");
        if (assignmentID == null || assignmentID.isBlank())
            throw new IllegalArgumentException("assignmentID kosong");

        this.submissionID = submissionID;
        this.studentID    = studentID;
        this.assignmentID = assignmentID;
        this.file = (file != null) ? file : "";
        this.timestamp    = LocalDateTime.now();
        this.status       = SubmissionStatus.PENDING;
    }

    // Getter
    public String getSubmissionID() { return submissionID; }
    public String getStudentID()    { return studentID;    }
    public String getAssignmentID() { return assignmentID; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getFileOrAnswer() { return file; }
    public SubmissionStatus getStatus() { return status;  }

    // Setter
    public void setStatus(SubmissionStatus status) {
        this.status = status;
    }

    // Display
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
            "Submission { ID='%s', Student='%s', Assignment='%s', " +
            "Time='%s', Status=%s, Answer='%s' }",
            submissionID, studentID, assignmentID,
            timestamp.format(fmt), status,
            file.length() > 40
                ? file.substring(0, 40) + "..."
                : file
        );
    }
}