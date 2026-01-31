package eu.dusanprogram.tasks;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    private String username;
    private String email;
    private String password;   // obavezno čuvaj kao hash (BCrypt)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}