package com.GaleriaDelConocimiento.libros.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.GaleriaDelConocimiento.libros.Model.libros;



@Repository
public interface librosRepository extends JpaRepository<libros, Integer> {
    
}



