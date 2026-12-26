package org.example.app1.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.app1.domain.Vehicule;
import org.example.app1.service.IVehiculeService;
import org.example.app1.web.dto.EquipementDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    // === ATELIER 6 : Route pour l'affectation ===
    @PostMapping("/affecter-equipement")
    public Vehicule affecterEquipement(@Valid @RequestBody EquipementDTO dto) {
        return vehiculeService.affecterEquipement(dto);
    }

    // === ATELIER 7 : Keywords ===
    @Operation(summary = "Lister les véhicules par ID contrat")
    @GetMapping("/contrat/{idContrat}")
    public List<Vehicule> findByContrat(@PathVariable Long idContrat) {
        return vehiculeService.findByContrat(idContrat);
    }

    @Operation(summary = "Lister les véhicules par ID maintenance (keyword)")
    @GetMapping("/maintenance/{idMaintenance}")
    public List<Vehicule> findByMaintenance(@PathVariable Long idMaintenance) {
        return vehiculeService.findByMaintenance(idMaintenance);
    }

    // === ATELIER 8 : JPQL / SQL ===
    @Operation(summary = "Lister les véhicules par ID maintenance (JPQL)")
    @GetMapping("/maintenance/{idMaintenance}/jpql")
    public List<Vehicule> findByMaintenanceJpql(@PathVariable Long idMaintenance) {
        return vehiculeService.findByMaintenanceJpql(idMaintenance);
    }

    @Operation(summary = "Lister les véhicules par ID maintenance (SQL natif)")
    @GetMapping("/maintenance/{idMaintenance}/sql")
    public List<Vehicule> findByMaintenanceSql(@PathVariable Long idMaintenance) {
        return vehiculeService.findByMaintenanceSql(idMaintenance);
    }
}
