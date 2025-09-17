package projet.soa;


import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/myservice")
public class Ressources {
	
	@Autowired
	private CitoyenRepository citoyentRepository;
	
	
	
    @GET
    @Path("/citoyens")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Citoyen> getAllCitoyens() {
        // Utiliser la méthode findAll de votre repository pour récupérer tous les citoyens
        return citoyentRepository.findAll();

    }
	@GET
	@Path("/citoyens/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	
	public Citoyen getCitoyen(@PathParam("id")long id ) {
		Optional <Citoyen> citoyen=citoyentRepository.findById(id);
		if (citoyen.isPresent())
			return citoyen.get();
		else return null ;
	}
    @POST
    @Path("/citoyens")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Citoyen createCitoyen(Citoyen citoyen) {
       
        return citoyentRepository.save(citoyen);
    }
    
    
    
    
    @PUT
    @Path("/citoyens/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Citoyen updateCitoyen(@PathParam("id") long id, Citoyen updatedCitoyen) {
        Optional<Citoyen> existingCitoyen = citoyentRepository.findById(id);

        if (existingCitoyen.isPresent()) {
            Citoyen citoyenToUpdate = existingCitoyen.get();

            // Update fields based on the provided JSON example
            citoyenToUpdate.setCode(updatedCitoyen.getCode());
            citoyenToUpdate.setCinpere(updatedCitoyen.getCinpere());
            citoyenToUpdate.setNompere(updatedCitoyen.getNompere());
            citoyenToUpdate.setPrenom(updatedCitoyen.getPrenom());
            // Add other fields as needed

            return citoyentRepository.save(citoyenToUpdate);
        } else {
            // Handle not found case
            throw new NotFoundException("Citoyen with id " + id + " not found");
        }
    }

    
    
    @DELETE
    @Path("/citoyens/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteCitoyen(@PathParam("id") long id) {
        Optional<Citoyen> citoyen = citoyentRepository.findById(id);
        
        if (citoyen.isPresent()) {
            citoyentRepository.delete(citoyen.get());
            return Response.status(Response.Status.NO_CONTENT).entity("Delete operation successful").build();
        } else {
            // Handle not found case
            throw new NotFoundException("Citoyen with id " + id + " not found");
        }
    }


}
