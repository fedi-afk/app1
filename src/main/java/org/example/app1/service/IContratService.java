package org.example.app1.service;

import org.example.app1.domain.Contrat;
import java.util.List;

public interface IContratService {
    Contrat create(Contrat contrat);
    Contrat findById(Long id);
    List<Contrat> findAll();
    Contrat update(Long id, Contrat contrat);
    void deleteById(Long id);

    // === ATELIER 7 : Keywords ===
    List<Contrat> findByVehicule(Long idVehicule);
}
