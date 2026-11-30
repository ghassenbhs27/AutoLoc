package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    List<Vehicule> consulterVehiculesParMarque(String marque);
    List<Vehicule> consulterVehiculesParMarqueContenant(String marque);
    List<Vehicule> consulterVehiculesAvecTarifJournalierSuperieur(BigDecimal tarifJournalier);
    List<Vehicule> consulterVehiculesParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> consulterVehiculesDisponiblesTrieesParTarif();
    Vehicule consulterVehiculeById(Long idVehicule);
    void supprimerVehiculeById(Long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
