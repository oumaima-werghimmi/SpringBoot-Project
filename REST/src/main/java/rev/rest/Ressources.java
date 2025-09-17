package rev.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


@Path("/myservice")
public class Ressources {
	@Autowired
	private MedicamentRepository medicamentRepository ;
	
	@GET
	@Path("/medicaments/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Medicament getEtudinat(@PathParam("id")long id ) {
		Optional <Medicament> medicament=medicamentRepository.findById(id);
		if (medicament.isPresent())
			return medicament.get();
		else return null ;
	}
	@GET
	@Path("/medicaments/byNom/{nomMedicament}")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Medicament> getMedicamentByNom(@PathParam("nomMedicament") String nomMedicament) {
	    return medicamentRepository.findByNom(nomMedicament);
	}


}
