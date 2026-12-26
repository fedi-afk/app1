package org.example.app1.repository;

import org.example.app1.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // === ATELIER 7 : Keyword ===
    List<Maintenance> findByVehiculeIdVehicule(Long idVehicule);

    // === ATELIER 8 : JPQL ===
    @Query("SELECT m FROM Maintenance m WHERE m.vehicule.idVehicule = :idVehicule")
    List<Maintenance> findByVehiculeJpql(@Param("idVehicule") Long idVehicule);
}
