package com.api.livros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Livro(
        String title,
        @JsonAlias("author_name")List<String> autores,
        @JsonAlias("first_publish_year") Integer anoPublicacao
        ) {
}
