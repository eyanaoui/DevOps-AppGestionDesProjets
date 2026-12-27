package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.controller.*;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import tn.esprit.backend.service.*;
import tn.esprit.backend.service.impl.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceTest {

    @Mock EntrepriseRepository entrepriseRepository;
    @InjectMocks EntrepriseServiceImpl target;

    @Test
    void saveAndUpdate() {
        Entreprise e = new Entreprise();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertSame(e, target.addEntreprise(e));
        assertSame(e, target.updateEntreprise(e));
    }

    @Test
    void readAndDelete() {
        Entreprise e = new Entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findAll()).thenReturn(List.of(e));
        assertSame(e, target.getEntrepriseById(1L));
        assertEquals(List.of(e), target.getAllEntreprises());
        target.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }
}

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock IEntrepriseService entrepriseService;
    @InjectMocks EntrepriseController target;

    @Test
    void crud() {
        Entreprise e = new Entreprise();
        when(entrepriseService.addEntreprise(e)).thenReturn(e);
        when(entrepriseService.updateEntreprise(e)).thenReturn(e);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(e));
        assertSame(e, target.addEntreprise(e));
        assertSame(e, target.updateEntreprise(e));
        assertSame(e, target.getEntrepriseById(1L));
        assertEquals(List.of(e), target.getAllEntreprises());
        target.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }
}

@ExtendWith(MockitoExtension.class)
class EquipeServiceTest {

    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl target;

    @Test
    void saveAndUpdate() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, target.addEquipe(e));
        assertSame(e, target.updateEquipe(e));
    }

    @Test
    void readAndDelete() {
        Equipe e = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(equipeRepository.findAll()).thenReturn(List.of(e));
        assertSame(e, target.getEquipeById(1L));
        assertEquals(List.of(e), target.getAllEquipes());
        target.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void byEntreprise() {
        Equipe e = new Equipe();
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(e));
        assertEquals(List.of(e), target.getEquipesByEntreprise(2L));
    }

    @Test
    void assignments() {
        Equipe e = new Equipe();
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(entreprise, target.assignEquipeToEntreprise(1L, 2L).getEntreprise());
        assertTrue(target.assignEquipeToProjet(1L, 3L).getProjets().contains(projet));
    }
}

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock IEquipeService equipeService;
    @InjectMocks EquipeController target;

    @Test
    void crud() {
        Equipe e = new Equipe();
        when(equipeService.addEquipe(e)).thenReturn(e);
        when(equipeService.updateEquipe(e)).thenReturn(e);
        when(equipeService.getEquipeById(1L)).thenReturn(e);
        when(equipeService.getAllEquipes()).thenReturn(List.of(e));
        assertSame(e, target.addEquipe(e));
        assertSame(e, target.updateEquipe(e));
        assertSame(e, target.getEquipeById(1L));
        assertEquals(List.of(e), target.getAllEquipes());
        target.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void relations() {
        Equipe e = new Equipe();
        when(equipeService.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(e);
        assertEquals(List.of(e), target.getEquipesByEntreprise(2L));
        assertSame(e, target.assignEquipeToEntreprise(1L, 2L));
        assertSame(e, target.assignEquipeToProjet(1L, 3L));
    }
}

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {

    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetServiceImpl target;

    @Test
    void saveAndUpdate() {
        Projet e = new Projet();
        when(projetRepository.save(e)).thenReturn(e);
        assertSame(e, target.addProjet(e));
        assertSame(e, target.updateProjet(e));
    }

    @Test
    void readAndDelete() {
        Projet e = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findAll()).thenReturn(List.of(e));
        assertSame(e, target.getProjetById(1L));
        assertEquals(List.of(e), target.getAllProjets());
        target.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock IProjetService projetService;
    @InjectMocks ProjetController target;

    @Test
    void crud() {
        Projet e = new Projet();
        when(projetService.addProjet(e)).thenReturn(e);
        when(projetService.updateProjet(e)).thenReturn(e);
        when(projetService.getProjetById(1L)).thenReturn(e);
        when(projetService.getAllProjets()).thenReturn(List.of(e));
        assertSame(e, target.addProjet(e));
        assertSame(e, target.updateProjet(e));
        assertSame(e, target.getProjetById(1L));
        assertEquals(List.of(e), target.getAllProjets());
        target.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }
}

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceTest {

    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl target;

    @Test
    void saveAndUpdate() {
        ProjetDetaille e = new ProjetDetaille();
        when(projetDetailleRepository.save(e)).thenReturn(e);
        assertSame(e, target.addProjetDetaille(e));
        assertSame(e, target.updateProjetDetaille(e));
    }

    @Test
    void readAndDelete() {
        ProjetDetaille e = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetDetailleRepository.findAll()).thenReturn(List.of(e));
        assertSame(e, target.getProjetDetailleById(1L));
        assertEquals(List.of(e), target.getAllProjetsDetailles());
        target.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void byProjetAndAssign() {
        ProjetDetaille e = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findByProjetId(2L)).thenReturn(List.of(e));
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(e)).thenReturn(e);
        assertEquals(List.of(e), target.getProjetDetaillesByProjet(2L));
        assertSame(projet, target.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }
}

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock IProjetDetailleService projetDetailleService;
    @InjectMocks ProjetDetailleController target;

    @Test
    void crud() {
        ProjetDetaille e = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(e)).thenReturn(e);
        when(projetDetailleService.updateProjetDetaille(e)).thenReturn(e);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(e);
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(e));
        assertSame(e, target.addProjetDetaille(e));
        assertSame(e, target.updateProjetDetaille(e));
        assertSame(e, target.getProjetDetailleById(1L));
        assertEquals(List.of(e), target.getAllProjetsDetailles());
        target.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void relations() {
        ProjetDetaille e = new ProjetDetaille();
        when(projetDetailleService.getProjetDetaillesByProjet(2L)).thenReturn(List.of(e));
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(e);
        assertEquals(List.of(e), target.getProjetDetaillesByProjet(2L));
        assertSame(e, target.assignProjetDetailleToProjet(1L, 2L));
    }
}
