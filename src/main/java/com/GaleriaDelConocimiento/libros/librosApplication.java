package com.GaleriaDelConocimiento.libros;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.GaleriaDelConocimiento.libros.Model.libros;
import com.GaleriaDelConocimiento.libros.Repository.librosRepository;

@SpringBootApplication
public class librosApplication implements CommandLineRunner {

    @Autowired
    private librosRepository libRepository;

    public static void main(String[] args) {
        // Inicializa la aplicación Spring Boot
        SpringApplication.run(librosApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Aplicación iniciada correctamente.");

        Scanner leer = new Scanner(System.in);

        System.out.println("--- INGRESO DE NUEVO LIBRO ---");
        
        System.out.print("Ingrese el nombre del Libro : ");
        // Usar nextLine() para leer nombres con espacios
        String nombrelib = leer.nextLine(); 
        
        System.out.print("Ingrese el autor del Libro: ");
        String autorlib = leer.nextLine();
        
        System.out.print("Ingrese el género del Libro: ");
        String generolib = leer.nextLine();
        
        System.out.print("Ingrese la editorial del Libro: ");
        String editoriallib = leer.nextLine();
        
        System.out.print("Ingrese el año de publicación del Libro (número): ");

        int anioPublicacionlib = leer.nextInt(); 

        System.out.println("creando y guardando un libro (Vstrom) con los datos ingresados...");
        

        libros libInicial = new libros(nombrelib, autorlib, anioPublicacionlib, generolib, editoriallib);
        
        libRepository.save(libInicial);
        System.out.println(" Libro guardado: " + libInicial.getNombreLibro());
        
        System.out.println("--- Listado de todos los libros ---");
        libRepository.findAll().forEach(p -> System.out.println("-> " + p.getNombreLibro() + " (Autor: " + p.getAutor() + ")"));


        leer.close();
        

    }
}