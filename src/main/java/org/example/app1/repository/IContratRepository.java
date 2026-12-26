package org.example.app1.repository;

import org.example.app1.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    // === ATELIER 7 : Keyword ===
    List<Contrat> findByReservationVehiculeIdVehicule(Long idVehicule);
}
