package tn.esprit.backend.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.dto.IdRef;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

@ExtendWith(MockitoExtension.class)
class ControllersTest {

    @Mock
    IEntrepriseService entrepriseService;
    @Mock
    IEquipeService equipeService;
    @Mock
    IProjetService projetService;
    @Mock
    IProjetDetailleService projetDetailleService;

    @Test
    void entrepriseAddAndUpdate() {
        EntrepriseController c = new EntrepriseController(entrepriseService);
        EntrepriseDto dto = new EntrepriseDto(1L, "ESPRIT", "Tunis");
        c.addEntreprise(dto);
        c.updateEntreprise(dto);
        verify(entrepriseService).addEntreprise(any(Entreprise.class));
        verify(entrepriseService).updateEntreprise(any(Entreprise.class));
    }

    @Test
    void equipeAddAndUpdate() {
        EquipeController c = new EquipeController(equipeService);
        EquipeDto dto = new EquipeDto(1L, "Alpha", "Java", new IdRef(2L));
        c.addEquipe(dto);
        c.updateEquipe(dto);
        verify(equipeService).addEquipe(any(Equipe.class));
        verify(equipeService).updateEquipe(any(Equipe.class));
    }

    @Test
    void projetAddAndUpdate() {
        ProjetController c = new ProjetController(projetService);
        ProjetDto dto = new ProjetDto(1L, "Sujet");
        c.addProjet(dto);
        c.updateProjet(dto);
        verify(projetService).addProjet(any(Projet.class));
        verify(projetService).updateProjet(any(Projet.class));
    }

    @Test
    void projetDetailleAddAndUpdate() {
        ProjetDetailleController c = new ProjetDetailleController(projetDetailleService);
        ProjetDetailleDto dto = new ProjetDetailleDto(1L, "D", "T", 10.0, LocalDate.now(), new IdRef(3L));
        c.addProjetDetaille(dto);
        c.updateProjetDetaille(dto);
        verify(projetDetailleService).addProjetDetaille(any(ProjetDetaille.class));
        verify(projetDetailleService).updateProjetDetaille(any(ProjetDetaille.class));
    }
}
