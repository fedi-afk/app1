package org.example.app1.web.dto;

import jakarta.validation.constraints.NotNull;

public record EquipementDTO(
        @NotNull(message = "L'ID du véhicule est obligatoire")
        Long idVehicule,

        @NotNull(message = "L'ID de l'équipement est obligatoire")
        Long idEquipement
) {}