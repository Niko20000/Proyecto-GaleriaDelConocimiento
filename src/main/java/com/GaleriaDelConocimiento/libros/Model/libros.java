package com.GaleriaDelConocimiento.libros.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "libros")

public class libros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int idvlibro;

    @Column(nullable = false, length = 50)
    String nombreLibro;

    @Column(nullable = false, length = 50)
    String autor;

    @Column(nullable = false)
    int anioPublicacion;

    @Column(nullable = false, length = 30)
    String genero;

    @Column(nullable = false, length = 50)
    String editorial;

    public libros(String nombreLibro, String autor, int anioPublicacion, String genero, String editorial) {
        this.nombreLibro = nombreLibro;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.genero = genero;
        this.editorial = editorial;
    }

}