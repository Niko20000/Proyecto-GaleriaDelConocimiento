package com.GaleriaDelConocimiento.vstrom;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.GaleriaDelConocimiento.vstrom.Model.Vstrom;
import com.GaleriaDelConocimiento.vstrom.Repository.VstromRepository;

@SpringBootApplication
public class VstromApplication implements CommandLineRunner {

	@Autowired
	private VstromRepository vstromRepository;

	public static void main(String[] args) {
		SpringApplication.run(VstromApplication.class, args);
	}

Scanner leer =new Scanner(System.in);

System.out.println("Ingrese el nombre del Vstrom:");
 String nombreVstrom = leer.next();
 System.out.println("Ingrese el autor del Vstrom:");
 String autorVstrom = leer.next();
 System.out.println("Ingrese el género del Vstrom:");
 String generoVstrom = leer.next();
 System.out.println("Ingrese la editorial del Vstrom:");
 String editorialVstrom = leer.next();
 System.out.println("Ingrese el año de publicación del Vstrom:");
 int anioPublicacionVstrom = leer.nextInt();



	@Override
	public void run(String... args) throws Exception {
		System.out.println("Aplicación iniciada correctamente.");

		System.out.println("creando y guardando ua vstrom inicial");
		Vstrom VstromInicial = new Vstrom( nombreVstrom, autorVstrom, anioPublicacionVstrom, generoVstrom, editorialVstrom);
		vstromRepository.save(VstromInicial);
		System.out.println("Vstrom inicial guardado: " + VstromInicial.getNombreLibro());
		System.out.println("leyendo todos los libros:");
		vstromRepository.findAll().forEach(p -> System.out.println("->" + p.getNombreLibro()));

		 leer.close();
	}



}