package org.example.newsarticlemanagementsystemexew5d4.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.newsarticlemanagementsystemexew5d4.ApiResponse.ApiResponse;
import org.example.newsarticlemanagementsystemexew5d4.Model.NewsArticle;
import org.example.newsarticlemanagementsystemexew5d4.Service.NewsArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticles() {
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        newsArticleService.addNewsArticle(newsArticle);
        String message = "News article added successfully (ID: " + newsArticle.getId() + ").";
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/id/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (newsArticleService.updateNewsArticle(id, newsArticle)) {
            String message = "News article updated successfully (ID: " + id + ").";
            return ResponseEntity.status(200).body(new ApiResponse(message));
        }
        String message = "News article is not found (ID: " + id + ").";
        return ResponseEntity.status(404).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id) {
        if(newsArticleService.deleteNewsArticle(id)) {
            String message = "News article deleted successfully (ID: " + id + ").";
            return ResponseEntity.status(200).body(new ApiResponse(message));
        }
        String message = "News article is not found (ID: " + id + ").";
        return ResponseEntity.status(404).body(new ApiResponse(message));
    }

    @PutMapping("/update/publish")
    public ResponseEntity<?> publishNewsArticles() {
        if (!newsArticleService.publishNewsArticles()) {
            String message = "Unpublished news articles are not found (No unpublished articles).";
            return ResponseEntity.status(404).body(new ApiResponse(message));
        }
        String message = "News articles are published successfully (All articles are published).";
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/get/published")
    public ResponseEntity<?> getAllPublishedArticles() {
        return ResponseEntity.status(200).body(newsArticleService.getAllPublishedArticles());
    }

    @GetMapping("/get/category/{category}")
    public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category) {
        ArrayList<NewsArticle> articles =
                newsArticleService.getNewsArticlesByCategory(category);

        if (articles.isEmpty()) {
            String message = "News articles are not found (category: "+ category +").";
            return ResponseEntity.status(404).body(new ApiResponse(message));
        }
        return ResponseEntity.status(200).body(articles);
    }
}
