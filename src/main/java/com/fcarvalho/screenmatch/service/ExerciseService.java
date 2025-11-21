package com.fcarvalho.screenmatch.service;

import java.util.*;
import java.util.stream.Collectors;

@FunctionalInterface
interface Multiplicacao {
    int multiplicacao(int a, int b);
}
@FunctionalInterface
interface Primo {
    boolean verificarPrimo(int n);
}

@FunctionalInterface
interface Transformador {
    String transformar(String s);
}

@FunctionalInterface
interface Palindromo {
    boolean verificarPalindromo(String str);
}

@FunctionalInterface
interface Divisor {
    int dividir(int a, int b) throws ArithmeticException;
}

class Produto {
    private String nome;
    private double preco;
    private String categoria;

    public Produto(String nome, double preco, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}

public class ExerciseService {
    public void exercicio03(){
        Multiplicacao mult = (a, b) -> a * b;
        System.out.println(mult.multiplicacao(5, 3));

        Primo primo = n -> {
            if (n <= 1) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        };
        System.out.println(primo.verificarPrimo(11));
        System.out.println(primo.verificarPrimo(12));

        Transformador toUpperCase = s -> s.toUpperCase();
        System.out.println(toUpperCase.transformar("java"));

        Palindromo palindromo = str -> str.equals(new StringBuilder(str).reverse().toString());
        System.out.println(palindromo.verificarPalindromo("radar"));
        System.out.println(palindromo.verificarPalindromo("java"));

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        numeros.replaceAll(n -> n * 3);
        System.out.println(numeros);

        List<String> nomes = Arrays.asList("Lucas", "Maria", "João", "Ana");
        nomes.sort((a, b) -> a.compareTo(b));
        System.out.println(nomes);

        Divisor divisor = (a, b) -> {
            if (b == 0) throw new ArithmeticException("Divisão por zero");
            return a / b;
        };

        try {
            System.out.println(divisor.dividir(10, 2));
            System.out.println(divisor.dividir(10, 0));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    public void exercises04(){
        List<Integer> numeros = Arrays.asList(10, 20, 30, 40, 50);
        numeros.stream()
                .max(Integer::compareTo)
                .ifPresent(System.out::println);

        List<String> palavras = Arrays.asList("java", "stream", "lambda", "code");
        Map<Integer, List<String>> palavrasByLength = palavras.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(palavrasByLength);

        List<String> nomes = Arrays.asList("Alice", "Bob", "Charlie");
        String concated = nomes.stream()
                .collect(Collectors.joining(", "));
        System.out.println(concated);

        List<Integer> numeros2 = Arrays.asList(1, 2, 3, 4, 5, 6);
        Integer somaParesAoQuadrado = numeros2.stream()
                .filter(p -> p % 2 == 0)
                .map(p -> p * p)
                .reduce(0, Integer::sum);
        System.out.println(somaParesAoQuadrado);

        Map<Boolean, List<Integer>> collected = numeros2.stream()
                .collect(Collectors.partitioningBy(p -> p % 2 == 0));
        System.out.println(collected);

        List<Produto> produtos = Arrays.asList(
                new Produto("Smartphone", 800.0, "Eletrônicos"),
                new Produto("Notebook", 1500.0, "Eletrônicos"),
                new Produto("Teclado", 200.0, "Eletrônicos"),
                new Produto("Cadeira", 300.0, "Móveis"),
                new Produto("Monitor", 900.0, "Eletrônicos"),
                new Produto("Mesa", 700.0, "Móveis")
        );

        Map<String, List<Produto>> produtosCategorias = produtos.stream()
                .collect(Collectors.groupingBy(Produto::getCategoria));
        System.out.println(produtosCategorias);

        Map<String, Long> countigByCategoria = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::getCategoria,
                        Collectors.counting()));
        System.out.println(countigByCategoria);

        Map<String, Optional<Produto>> categoriaMaisCaro = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::getCategoria,
                        Collectors.maxBy(Comparator.comparingDouble(Produto::getPreco))));
        System.out.println(categoriaMaisCaro);

        Map<String, Double> categoriaSomaPreco = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::getCategoria,
                        Collectors.summingDouble(Produto::getPreco)));
        System.out.println(categoriaSomaPreco);
    }

}
