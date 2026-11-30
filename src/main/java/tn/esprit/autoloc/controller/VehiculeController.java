package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;
import tn.esprit.autoloc.domain.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<Vehicule> ajouter(@RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.ajouterVehicule(vehicule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> modifier(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        if (vehiculeService.consulterVehiculeById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        vehicule.setIdVehicule(id);
        return ResponseEntity.ok(vehiculeService.modifierVehicule(vehicule));
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> consulterTous() {
        return ResponseEntity.ok(vehiculeService.consulterVehicules());
    }

    @GetMapping("/marque/{marque}")
    public ResponseEntity<List<Vehicule>> consulterParMarque(@PathVariable String marque) {
        return ResponseEntity.ok(vehiculeService.consulterVehiculesParMarque(marque));
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Vehicule>> consulterParMarqueContenant(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.consulterVehiculesParMarqueContenant(marque));
    }

    @GetMapping("/tarif-superieur")
    public ResponseEntity<List<Vehicule>> consulterParTarifJournalierSuperieur(
            @RequestParam BigDecimal tarif) {
        return ResponseEntity.ok(
                vehiculeService.consulterVehiculesAvecTarifJournalierSuperieur(tarif));
    }

    @GetMapping("/recherche-par-marque-et-statut")
    public ResponseEntity<List<Vehicule>> consulterParMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.consulterVehiculesParMarqueEtStatut(marque, statut));
    }

    @GetMapping("/disponibles-par-tarif")
    public ResponseEntity<List<Vehicule>> consulterDisponiblesTriesParTarif() {
        return ResponseEntity.ok(vehiculeService.consulterVehiculesDisponiblesTrieesParTarif());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> consulterParId(@PathVariable Long id) {
        Vehicule vehicule = vehiculeService.consulterVehiculeById(id);
        return vehicule == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(vehicule);
    }

    @PutMapping("/{id}/equipements/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(
            @PathVariable Long id,
            @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.affecterEquipement(id, idEquipement));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (vehiculeService.consulterVehiculeById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        vehiculeService.supprimerVehiculeById(id);
        return ResponseEntity.noContent().build();
    }
}
