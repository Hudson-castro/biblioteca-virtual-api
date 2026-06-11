# Biblioteca Virtual - Consumo de API com Java

## Sobre o Projeto

Aplicação desenvolvida em Java com o objetivo de praticar o consumo de APIs REST, manipulação de JSON e modelagem de dados utilizando Records.

O sistema permite pesquisar livros através da API Open Library e exibir informações como título, autores e ano de publicação.

---

## Objetivos de Aprendizagem

Este projeto foi desenvolvido para praticar:

- Consumo de APIs REST
- Requisições HTTP com HttpClient
- Conversão de JSON para Objetos Java
- Utilização de Records
- Collections (List)
- Generics
- Interfaces
- Programação Orientada a Objetos
- Streams
- Tratamento de Exceções

---

## Tecnologias Utilizadas

- Java 21
- Maven
- Jackson Databind
- HttpClient
- Open Library API

---

## Como Funciona

O usuário informa o nome de um livro.

Exemplo:

```text
Digite o livro:
clean code
```

A aplicação realiza uma requisição para a API Open Library:

```http
GET https://openlibrary.org/search.json?q=clean+code
```

A resposta é recebida em formato JSON e convertida para objetos Java utilizando o Jackson.

---

## Estrutura do Projeto

### ConsumoApi

Responsável por realizar as requisições HTTP e retornar os dados recebidos pela API.

```java
public String obterDados(String endereco)
```

---

### IConverteDados

Interface responsável por definir o contrato para conversão de JSON em objetos Java.

```java
public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe);

}
```

---

### ConverteDados

Classe que implementa a interface utilizando o ObjectMapper da biblioteca Jackson.

```java
mapper.readValue(json, classe);
```

---

### Livro

Representa os dados de um livro retornados pela API.

```java
public record Livro(
        String title,
        List<String> autores,
        Integer anoPublicacao
) {
}
```

---

### ResultadoBusca

Representa a resposta principal da API.

```java
public record ResultadoBusca(
        Integer numFound,
        List<Livro> docs
) {
}
```

---

### Principal

Responsável pela interação com o usuário e execução do fluxo da aplicação.

---

## Fluxo da Aplicação

```text
Usuário
   ↓
Digita o nome do livro
   ↓
Principal
   ↓
ConsumoApi
   ↓
Open Library API
   ↓
JSON
   ↓
ConverteDados
   ↓
ResultadoBusca
   ↓
Livro
   ↓
Exibição dos resultados
```

---

## Exemplo de Resposta da API

```json
{
  "numFound": 2,
  "docs": [
    {
      "title": "Effective Java",
      "author_name": [
        "Joshua Bloch"
      ],
      "first_publish_year": 2008
    }
  ]
}
```

---

## Exemplo de Saída

```text
Título: Effective Java
Autores: [Joshua Bloch]
Ano: 2008

Título: Head First Java
Autores: [Kathy Sierra, Bert Bates]
Ano: 2005
```

---

## Conceitos Importantes

### JsonAlias

Utilizado para mapear nomes diferentes entre o JSON e os atributos Java.

```java
@JsonAlias("author_name")
List<String> autores
```

---

### JsonIgnoreProperties

Ignora propriedades retornadas pela API que não foram modeladas.

```java
@JsonIgnoreProperties(ignoreUnknown = true)
```

---

### Generics

Permite que o método de conversão funcione para qualquer classe.

```java
<T> T obterDados(String json, Class<T> classe)
```

---

### Records

Utilizados para representar dados de forma simples e imutável.

```java
public record Livro(...)
```

---

## Aprendizados

Com este projeto foi possível compreender:

- Como consumir APIs públicas.
- Como interpretar respostas JSON.
- Como modelar dados utilizando Records.
- Como utilizar Jackson para desserialização.
- Como trabalhar com listas retornadas por APIs.
- Como reutilizar código através de Interfaces e Generics.

---

## Possíveis Melhorias

- Permitir que o usuário selecione um livro específico.
- Exibir mais informações sobre os autores.
- Criar filtros por ano de publicação.
- Ordenar resultados por título.
- Persistir livros favoritos em banco de dados.
- Transformar o projeto em uma API utilizando Spring Boot.

---

## API Utilizada

Open Library

https://openlibrary.org/developers/api

Exemplo de consulta:

```http
GET https://openlibrary.org/search.json?q=java
```

---

## Autor

Projeto desenvolvido para estudos de Java, consumo de APIs REST e preparação para desenvolvimento Backend.