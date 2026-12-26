package org.example.app1.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record MaintenanceDTO(
        Long idMaintenance,

        @NotNull(message = "Le véhicule est requis")
        Long vehiculeId, // Notez le nom "vehiculeId" et non "idVehicule"

        @NotNull(message = "La date de début est requise")
        LocalDate dateDebut,

        @NotNull(message = "La date de fin est requise")
        LocalDate dateFin,

        @NotBlank(message = "La description est requise")
        String description
) {}