package org.example.newsarticlemanagementsystemexew5d4.Service;

import org.example.newsarticlemanagementsystemexew5d4.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles() {
        return newsArticles;
    }

    public void addNewsArticle(NewsArticle newsArticle) {
        newsArticles.add(newsArticle);
    }

    public boolean updateNewsArticle(String id, NewsArticle newsArticle) {
        for (NewsArticle n: newsArticles)
            if (id.equals(n.getId())){
                newsArticles.set(newsArticles.indexOf(n),newsArticle);
                return true;
            }
        return false;
    }

    public boolean deleteNewsArticle(String id) {
        for (NewsArticle n: newsArticles)
            if (id.equals(n.getId())) {
                newsArticles.remove(n);
                return true;
            }
        return false;
    }

    public void publishNewsArticle(NewsArticle newsArticle) {
        newsArticle.setIsPublished(true);
        newsArticle.setPublishDate(LocalDate.now());
    }

    public boolean publishNewsArticles() {
        ArrayList<NewsArticle> articles = new ArrayList<>(newsArticles);
        articles.removeIf(a -> a.getIsPublished());
        if (articles.isEmpty())
            return false;

        for (NewsArticle a: articles)
            publishNewsArticle(a);
        return true;
    }

    public ArrayList<NewsArticle> getAllPublishedArticles() {
        ArrayList<NewsArticle> articles = new ArrayList<>(newsArticles);
        articles.removeIf(a -> !a.getIsPublished());
        return articles;
    }

    public ArrayList<NewsArticle> getNewsArticlesByCategory(String category) {
        ArrayList<NewsArticle> articles = new ArrayList<>(newsArticles);
        articles.removeIf(a -> !category.equals(a.getCategory()));
        return articles;
    }

}
