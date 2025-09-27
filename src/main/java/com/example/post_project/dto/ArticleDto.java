package com.example.post_project.dto;

import java.time.LocalDateTime;

import lombok.*;
import org.mybatis.spring.annotation.MapperScan;

@Builder
@Getter @Setter @ToString
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDto {
    
    //field, property
    private int id;
    private String title;
    private String writer;
    private String contents;
    private LocalDateTime regDate;

    //1:1
    private UserDto user;

}
