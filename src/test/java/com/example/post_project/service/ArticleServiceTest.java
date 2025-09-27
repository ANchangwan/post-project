package com.example.post_project.service;

import com.example.post_project.dto.ArticleDto;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ArticleServiceTest {

    @Autowired
    private ArticleService articleService;

    @Test
    void testRetrieveArticle() {
        //given
        int id =1;
        //when
        ArticleDto article = articleService.retrieveArticle(id);
        System.out.println("article = " + article.toString());

        if(article.getUser() != null) {
            System.out.println(article.getUser());
        }

        //then
        assertThat(article).isNotNull();
    }

    @Test
    void getArticle(){
        List<ArticleDto> article =  articleService.retrieveArticleList();
        assertThat(article).isNotNull();
    }

}