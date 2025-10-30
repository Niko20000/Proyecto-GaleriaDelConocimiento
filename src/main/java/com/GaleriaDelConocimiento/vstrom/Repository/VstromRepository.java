package com.GaleriaDelConocimiento.vstrom.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.GaleriaDelConocimiento.vstrom.Model.Vstrom;



@Repository
public interface VstromRepository extends JpaRepository<Vstrom, Integer> {
    
}
