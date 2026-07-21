package com.example.tempconverter.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "api_keys")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiKey {
    @Id
    private String id;
    private String keyValue;    // The actual secret token string
    private String clientName;  // Descriptive identifier (e.g., "Frontend-Web-App")
    private boolean active;     // Quickly revoke access without deleting the document
}
