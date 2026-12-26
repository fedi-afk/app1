package org.example.app1.service;

import org.example.app1.domain.Maintenance;
import org.example.app1.web.dto.MaintenanceDTO;

import java.util.List;

public interface IMaintenanceService {
    Maintenance create(Maintenance maintenance);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    Maintenance update(Long id, Maintenance maintenance);
    void deleteById(Long id);

    // La méthode pour l'affectation avec le DTO
    Maintenance affecterMaintenance(MaintenanceDTO dto);

    // === ATELIER 7 : Keywords ===
    List<Maintenance> findByVehicule(Long idVehicule);

    // === ATELIER 8 : JPQL ===
    List<Maintenance> findByVehiculeJpql(Long idVehicule);
}
