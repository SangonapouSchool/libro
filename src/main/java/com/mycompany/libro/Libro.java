/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.libro;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 *
 * @author natha
 */
public class Libro {

    public static void main(String[] args) {
       
        List<libros> librito = new ArrayList<>();
        for(int i = 0; i <= 100; i++){
            libros l = new libros();
            l.generar_ano();
            l.generar_autor();
            l.generar_titulo();
            l.generar_exemplar();
            librito.add(l);
            
        }
        for (libros l : librito) {
            l.imprimir();
            System.out.println("------"); // optional separator
        }
        List<libros> copiaInsercion = new ArrayList<>(librito);
        List<libros> copiaBurbuja = new ArrayList<>(librito);
       
        libros.ordenar(copiaInsercion, 1); // 1 = titulo

        System.out.println("\n=== ORDENADO POR INSERCION (titulo) ===");
        for (libros l : copiaInsercion) {
            l.imprimir();
            System.out.println("------");
        }

        // 🔹 BUBBLE SORT
        libros.ordenar_burbuja(copiaBurbuja, 1); // 1 = titulo

        System.out.println("\n=== ORDENADO POR BURBUJA (titulo) ===");
        for (libros l : copiaBurbuja) {
            l.imprimir();
            System.out.println("------");
        }

    }
}

