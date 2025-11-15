package ma.projet.graph.controllers;

import ma.projet.graph.entities.Compte;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
public class CompteResolver {
    
    @SchemaMapping(typeName = "Compte", field = "id")
    public String id(Compte compte) {
        return compte.getId() != null ? compte.getId().toString() : null;
    }
    
    @SchemaMapping(typeName = "Compte", field = "dateCreation")
    public String dateCreation(Compte compte) {
        Date date = compte.getDateCreation();
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }
}

