package org.example.newsarticlemanagementsystemexew5d4.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "ID cannot be empty")
    @Pattern(regexp = "^[0-9]+$", message = "ID must only contain numbers")
    private String id;

    @NotEmpty(message = "title cannot be empty")
    @Size(max = 100, message = "title cannot be more than '100' characters")
    private String title;

    @NotEmpty(message = "author cannot be empty")
    @Size(min = 5, max = 20, message = "Must be minimum of '5' characters and maximum of '200' ")
    private String author;

    @NotEmpty(message = "content cannot be empty")
    @Size(min = 200, message = "must be at least 200 characters long")
    private String content;

    @NotEmpty(message = "category cannot be empty")
    @Pattern(regexp = "^(politics|sports|technology)$")
    private String category;

    @NotEmpty(message = "imageUrl cannot be empty")
    @URL
    private String imageUrl;

    @NotNull(message = "isPublished cannot be empty")
    @AssertFalse(message = "isPublished must be false")
    private Boolean isPublished;

    @PastOrPresent(message = "publishDate cannot be in the future")
    private LocalDate publishDate;
}
