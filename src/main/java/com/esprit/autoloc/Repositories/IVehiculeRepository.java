package com.esprit.autoloc.Repositories;

import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.Entities.StatutVehicule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByMarqueContaining(String marque);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarifJournalier);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}
