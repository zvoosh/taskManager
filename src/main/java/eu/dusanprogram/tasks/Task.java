package eu.dusanprogram.tasks;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "tasks")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        ARCHIVED
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH
    }

    @Id
    private String id;
    private String title;
    private String description;
    private Status status;
    private Priority priority;
    private LocalDateTime due_date;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private String userId;

    public void setDueDate(LocalDateTime due_date) {
        this.due_date = due_date;
    }

    public LocalDateTime getDueDate() {
        return due_date;
    }

    public void setUpdatedAt(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    public void setCreatedAt(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}
