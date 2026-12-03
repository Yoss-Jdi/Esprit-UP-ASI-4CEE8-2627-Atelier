package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Contrat;
import com.esprit.autoloc.Entities.Paiement;
import com.esprit.autoloc.dto.PaiementDTO;
import org.springframework.stereotype.Component;

@Component
public class PaiementMapperImpl implements PaiementMapper {
    @Override
    public PaiementDTO convertToDTO(Paiement paiement) {
        Long contratId = paiement.getContrat() == null
                ? null : paiement.getContrat().getIdContrat();
        return new PaiementDTO(paiement.getIdPaiement(), paiement.getMontant(),
                paiement.getDatePaiement(), paiement.getModePaiement(), contratId);
    }

    @Override
    public Paiement convertToEntity(PaiementDTO paiementDTO) {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(paiementDTO.getIdPaiement());
        paiement.setMontant(paiementDTO.getMontant());
        paiement.setDatePaiement(paiementDTO.getDatePaiement());
        paiement.setModePaiement(paiementDTO.getModePaiement());
        if (paiementDTO.getContratId() != null) {
            Contrat contrat = new Contrat();
            contrat.setIdContrat(paiementDTO.getContratId());
            paiement.setContrat(contrat);
        }
        return paiement;
    }
}
