package com.esprit.autoloc.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.esprit.autoloc.dto.VehiculeDTO;
import com.esprit.autoloc.Services.IVehiculeService;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Rechercher les véhicules par marque")
    @GetMapping("/by-brand")
    public ResponseEntity<List<VehiculeDTO>> findByMarque(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.findByMarque(marque));
    }

    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne")
    @GetMapping("/by-brand-containing")
    public ResponseEntity<List<VehiculeDTO>> findByMarqueContaining(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.findByMarqueContaining(marque));
    }

    @Operation(summary = "Rechercher les véhicules dont le tarif journalier dépasse 100 DT")
    @GetMapping("/above-daily-rate")
    public ResponseEntity<List<VehiculeDTO>> findByTarifJournalierGreaterThan(
            @RequestParam(defaultValue = "100") BigDecimal tarifJournalier) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierGreaterThan(tarifJournalier));
    }

    @Operation(summary = "Rechercher les véhicules disponibles par marque")
    @GetMapping("/by-brand-and-available")
    public ResponseEntity<List<VehiculeDTO>> findByMarqueAndStatutDisponible(
            @RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.findByMarqueAndStatutDisponible(marque));
    }

    @Operation(summary = "Lister les véhicules disponibles par tarif journalier croissant")
    @GetMapping("/available/ordered-by-daily-rate")
    public ResponseEntity<List<VehiculeDTO>> findAvailableOrderByTarifJournalierAsc() {
        return ResponseEntity.ok(vehiculeService.findAvailableOrderByTarifJournalierAsc());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ressource trouvée"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable")
    })
    @GetMapping("/{id}")
    public VehiculeDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Ressource créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeService.create(vehiculeDTO);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ressource modifiée"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public VehiculeDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                        @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeService.update(id, vehiculeDTO);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Ressource supprimée"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public VehiculeDTO affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
