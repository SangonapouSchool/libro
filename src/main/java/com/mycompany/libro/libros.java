package com.mycompany.libro;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @author natha
 * @version 1.0
 * @created 17-Mar-2026 7:54:28 AM
 */
public class libros {

    private int Ano;
    private String Autor;
    private int numero_de_ejemplares;
    private String titulo;

    public libros() {
    }

    public int getAno() {
        return Ano;
    }

    public void setAno(int Ano) {
        this.Ano = Ano;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String Autor) {
        this.Autor = Autor;
    }

    public int getNumero_de_ejemplares() {
        return numero_de_ejemplares;
    }

    public void setNumero_de_ejemplares(int numero_de_ejemplares) {
        this.numero_de_ejemplares = numero_de_ejemplares;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void generar_titulo() {
        int randomNumber = ThreadLocalRandom.current().nextInt(0, 26);
        char randomLetter = (char) ('a' + randomNumber);

        int randomNumber1 = ThreadLocalRandom.current().nextInt(0, 26);
        char randomLetter1 = (char) ('a' + randomNumber1);

        String titulito = "" + randomLetter + randomLetter1;
        this.setTitulo(titulito);
    }

    public void generar_autor() {
        int randomNumber = ThreadLocalRandom.current().nextInt(0, 26);
        char randomLetter = (char) ('a' + randomNumber);

        int randomNumber1 = ThreadLocalRandom.current().nextInt(0, 26);
        char randomLetter1 = (char) ('a' + randomNumber1);

        String autor = "" + randomLetter + randomLetter1;
        this.setAutor(autor);
    }

    public void generar_ano() {
        int ano = ThreadLocalRandom.current().nextInt(1000, 2026);
        this.setAno(ano);
    }

    public void generar_exemplar() {
        int ejemplar = ThreadLocalRandom.current().nextInt(1, 101);
        this.setNumero_de_ejemplares(ejemplar);
    }

    public void imprimir() {
        System.out.println("titulo : " + this.getTitulo());
        System.out.println("autor : " + this.getAutor());
        System.out.println("ano : " + this.getAno());
        System.out.println("numero de ejemplar : " + this.getNumero_de_ejemplares());
    }

    public static int comparar(libros a, libros b, int tipo) {
        return switch (tipo) {
            case 1 -> a.getTitulo().compareTo(b.getTitulo());
            case 2 -> a.getAutor().compareTo(b.getAutor());
            case 3 -> Integer.compare(a.getAno(), b.getAno());
            case 4 -> Integer.compare(a.getNumero_de_ejemplares(), b.getNumero_de_ejemplares());
            default -> 0;
        };
    }

    public static void ordenar(List<libros> lista, int tipo) {
        for (int i = 1; i < lista.size(); i++) {
            libros actual = lista.get(i);
            int j = i - 1;

            while (j >= 0 && comparar(lista.get(j), actual, tipo) > 0) {
                lista.set(j + 1, lista.get(j));
                j--;
            }

            lista.set(j + 1, actual);
        }
    }

    public static void ordenar_burbuja(List<libros> lista, int tipo) {
        int n = lista.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (comparar(lista.get(j), lista.get(j + 1), tipo) > 0) {
                    libros temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }
}