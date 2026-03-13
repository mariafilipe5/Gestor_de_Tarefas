import java.time.LocalDate;

public class Task {
    public enum Status { PENDING, IN_PROGRESS, COMPLETED }

    private String title;
    private String description;
    private LocalDate deadline;
    private User responsible;
    private Status status;
    private java.util.List<String> comments = new java.util.ArrayList<>();
    private int priority; // 1=Alta, 2=Média, 3=Baixa

    public Task(String title, String description, LocalDate deadline, User responsible) {
        this(title, description, deadline, responsible, 2);
    }

    public Task(String title, String description, LocalDate deadline, User responsible, int priority) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.responsible = responsible;
        this.status = Status.PENDING;
        this.priority = priority;
    }
    public java.util.List<String> getComments() { return comments; }
    public void addComment(String comment) { comments.add(comment); }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public User getResponsible() { return responsible; }
    public void setResponsible(User responsible) { this.responsible = responsible; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
