package com.api.livros.principal;

import com.api.livros.model.ResultadoBusca;
import com.api.livros.service.ConsumoApi;
import com.api.livros.service.ConverteDados;

import java.util.Scanner;

public class Principal {
    private Scanner sc = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();

    private final String URL_BASE = "https://openlibrary.org/search.json?q=";

    String livro = " ";
    public void exibirDados() {

        System.out.println("Digite o livro: ");
         livro = sc.nextLine();

        String endereco = URL_BASE +  livro.replace(" ", "+");

        var json = consumo.obterDados(endereco);
        System.out.println(json);

        ResultadoBusca resultado = conversor.obterDados(json, ResultadoBusca.class);

        resultado.docs()
                .stream()
                .limit(10)
                .forEach(livro -> {

                    System.out.println("\nTítulo: "
                            + livro.title());

                    System.out.println("Autores: "
                            + livro.autores());

                    System.out.println("Ano: "
                            + livro.anoPublicacao());

                });
    }
}
