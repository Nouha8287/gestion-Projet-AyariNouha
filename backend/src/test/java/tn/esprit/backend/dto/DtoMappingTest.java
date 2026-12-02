package tn.esprit.backend.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

class DtoMappingTest {

    @Test
    void entrepriseDtoToEntity() {
        Entreprise e = new EntrepriseDto(1L, "ESPRIT", "Tunis").toEntity();
        assertEquals(1L, e.getId());
        assertEquals("ESPRIT", e.getNom());
        assertEquals("Tunis", e.getAdresse());
    }

    @Test
    void projetDtoToEntity() {
        Projet p = new ProjetDto(2L, "Gestion de projets").toEntity();
        assertEquals(2L, p.getId());
        assertEquals("Gestion de projets", p.getSujet());
    }

    @Test
    void equipeDtoWithEntreprise() {
        Equipe e = new EquipeDto(3L, "Alpha", "Java", new IdRef(5L)).toEntity();
        assertEquals(3L, e.getId());
        assertEquals("Alpha", e.getNom());
        assertEquals("Java", e.getSpecialite());
        assertEquals(5L, e.getEntreprise().getId());
    }

    @Test
    void equipeDtoWithoutEntreprise() {
        assertNull(new EquipeDto(null, "Beta", "DevOps", null).toEntity().getEntreprise());
        assertNull(new EquipeDto(null, "Beta", "DevOps", new IdRef(null)).toEntity().getEntreprise());
    }

    @Test
    void projetDetailleDtoWithProjet() {
        ProjetDetaille pd = new ProjetDetailleDto(4L, "Desc", "Spring", 1500.0,
                LocalDate.of(2026, 11, 26), new IdRef(7L)).toEntity();
        assertEquals(4L, pd.getId());
        assertEquals("Desc", pd.getDescription());
        assertEquals("Spring", pd.getTechnologie());
        assertEquals(1500.0, pd.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 11, 26), pd.getDateDebut());
        assertEquals(7L, pd.getProjet().getId());
    }

    @Test
    void projetDetailleDtoWithoutProjet() {
        assertNull(new ProjetDetailleDto(null, "D", "T", 1.0, null, null).toEntity().getProjet());
        assertNull(new ProjetDetailleDto(null, "D", "T", 1.0, null, new IdRef(null)).toEntity().getProjet());
    }
}
