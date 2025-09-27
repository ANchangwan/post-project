package com.example.post_project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.post_project.dto.ArticleDto;
import com.example.post_project.exception.ArticleNotFoundException;
import com.example.post_project.mapper.ArticleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ArticleService {
    //field // DI
    private final ArticleMapper articleMapper;

    // 게시글 삭제
    public void removeArticle(int id) {
        ArticleDto article = articleMapper.selectArticleById(id);
        if (article == null) {
            throw new ArticleNotFoundException(id + "에 해당하는 게시글 정보가 존재하지 않습니다.");
        }
        articleMapper.deleteArticle(id);
    }

    // 게시글 수정
    public void modifyArticle(ArticleDto article) {
        articleMapper.updateArticle(article);
    }

    // 게시글 상세 조회 
    public ArticleDto retrieveArticle(int id) {
        ArticleDto article = articleMapper.selectArticleById(id);
        if (article == null) {
            throw new ArticleNotFoundException(id + "에 해당하는 게시글이 존재하지 않습니다.");
        }
        return article;
    }


    // 게시글 목록 조회
    public List<ArticleDto> retrieveArticleList() {
        return articleMapper.selectArticleList();        
    }

    // 게시글 등록
    @Transactional(readOnly = false)
    public int createArticle(ArticleDto article) {
        articleMapper.insertArticle(article);
        int id = article.getId();

        return article.getId();
    }
    
    
}
