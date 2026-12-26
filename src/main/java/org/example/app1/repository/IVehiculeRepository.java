package org.example.app1.repository;

import org.example.app1.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // === ATELIER 7 : Keywords ===
    List<Vehicule> findByReservationsContratIdContrat(Long idContrat);

    List<Vehicule> findByMaintenancesIdMaintenance(Long idMaintenance);

    // === ATELIER 8 : JPQL ===
    @Query("SELECT v FROM Vehicule v JOIN v.maintenances m WHERE m.idMaintenance = :idMaintenance")
    List<Vehicule> findByMaintenanceJpql(@Param("idMaintenance") Long idMaintenance);

    // === ATELIER 8 : SQL natif ===
    @Query(value = "SELECT v.* FROM vehicule v "
            + "JOIN maintenance m ON m.vehicule_id_vehicule = v.id_vehicule "
            + "WHERE m.id_maintenance = :idMaintenance", nativeQuery = true)
    List<Vehicule> findByMaintenanceSql(@Param("idMaintenance") Long idMaintenance);
}
