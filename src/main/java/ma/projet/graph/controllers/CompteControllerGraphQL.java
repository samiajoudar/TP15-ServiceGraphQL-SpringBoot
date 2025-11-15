package ma.projet.graph.controllers;

import ma.projet.graph.entities.Compte;
import ma.projet.graph.entities.CompteRequest;
import ma.projet.graph.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
public class CompteControllerGraphQL {
    
    @Autowired
    private CompteRepository compteRepository;
    
    @QueryMapping
    public List<Compte> allComptes(){
        return compteRepository.findAll();
    }
    
    @QueryMapping
    public Compte compteById(@Argument Long id){
        Compte compte = compteRepository.findById(id).orElse(null);
        if(compte == null) throw new RuntimeException(String.format("Compte %s not found", id));
        else return compte;
    }
    
    @MutationMapping
    public Compte saveCompte(@Argument CompteRequest compte){
        Compte newCompte = new Compte();
        newCompte.setSolde(compte.getSolde() != null ? compte.getSolde() : 0.0);
        newCompte.setType(compte.getType());
        
        // Conversion de la date String en Date
        if (compte.getDateCreation() != null && !compte.getDateCreation().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(compte.getDateCreation());
                newCompte.setDateCreation(date);
            } catch (ParseException e) {
                throw new RuntimeException("Format de date invalide. Utilisez le format yyyy-MM-dd", e);
            }
        } else {
            newCompte.setDateCreation(new Date());
        }
        
        return compteRepository.save(newCompte);
    }
    
    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count(); 
        double sum = compteRepository.sumSoldes();
        double average = count > 0 ? sum / count : 0;
        
        return Map.of(
            "count", count,
            "sum", sum,
            "average", average
        );
    }
}

