package com.example.post_project.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.post_project.dto.ArticleDto;
import com.example.post_project.service.ArticleService;

import lombok.RequiredArgsConstructor;

// @ResponseBody + @Controller
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ArticleController {
    // field
    private final ArticleService articleService;

    // 게시글 수정 
    @PutMapping("/articles/{id}")
   public ResponseEntity<String> putArticle(@PathVariable(value="id") int id, @RequestBody ArticleDto article) {

        article.setId(id);

        articleService.modifyArticle(article);
        
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("");
    }


    // 게시글 상세조회
    @GetMapping("/articles/{id}")
    public ResponseEntity<ArticleDto> getArticle(@PathVariable(value = "id") int id) {

        ArticleDto article = articleService.retrieveArticle(id);

        return ResponseEntity.ok().body(article);

    }

    // 게시글 등록
    @PostMapping("/articles") 
    public ResponseEntity<Map<String, Integer>> postArticle(@RequestBody ArticleDto article) {

        int id = articleService.createArticle(article);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));

    }

    @GetMapping("/articles")
    public ResponseEntity<List<ArticleDto>> getArticles() {
        
        List<ArticleDto> articles  = articleService.retrieveArticleList();
  
        return ResponseEntity.ok().body(articles);   // builder pattern
        //return new ResponseEntity<>(articles, HttpStatus.OK);

    }
    
}
