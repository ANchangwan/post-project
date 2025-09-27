package com.example.post_project.mapper;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import com.example.post_project.dto.ArticleDto;
import lombok.extern.slf4j.Slf4j;
import static org.assertj.core.api.Assertions.*;


@Slf4j
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@MybatisTest
public class ArticleMapperTest {

    @Autowired
    private ArticleMapper articleMapper;

    @Test
    void testRemoveArticle() {
        //given

        //when

        //then    
    }


    @Test
    void testUpdateArticle() {
        
        // given

        ArticleDto articleDto =ArticleDto.builder()
            .title("제목")
            .writer("작성자")
            .contents("내용")
            .build();

        articleMapper.insertArticle(articleDto);   
        
        ArticleDto articleDto1 =ArticleDto.builder()
            .id(articleDto.getId())
            .title("제목 수정")
            .writer("작성자 수정")
            .contents("내용 수정")
            .build();

        // when
        articleMapper.updateArticle(articleDto1);

        // then
        assertThat(articleDto1.getTitle()).isEqualTo("제목 수정");
        assertThat(articleDto1.getWriter()).isEqualTo("작성자 수정");
        assertThat(articleDto1.getContents()).isEqualTo("내용 수정");
      
    }


    @Test
    void testSelectArticleById() {

        //given
        ArticleDto articleDto =ArticleDto.builder()
            .title("제목 테스트1")
            .writer("작성자 테스트1")
            .contents("내용 테스트1")
            .build();
        articleMapper.insertArticle(articleDto);
        
        int id = articleDto.getId();
        //int id = 100;

        //when
        ArticleDto article = articleMapper.selectArticleById(id);

        //then
        assertThat(article).isNotNull();

    }



    @Test
    void testInsertArtice() {
        //given
        ArticleDto articleDto =ArticleDto.builder()
            .title("제목 테스트")
            .writer("작성자 테스트")
            .contents("내용 테스트")
            .build();

        //when
        articleMapper.insertArticle(articleDto);

        //thenS
        assertThat(articleDto.getId()).isEqualTo(19);
        
        log.info("id : {}", articleDto.getId());
    }


    @Test
    void testSelectArticleList() {
        // given

        // when
        List<ArticleDto> articles = articleMapper.selectArticleList();

        // then
        assertThat(articles).hasSize(9);

        assertThat(articles.size()).isEqualTo(9);

    }
}
