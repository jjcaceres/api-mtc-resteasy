package pe.edu.galaxy.training.api.mtc.resteasy.api;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.DistritoService;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DistritoEntity;

import javax.ejb.EJB;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/provincias")
public class ProvinciaREST {

    @EJB
    private DistritoService distritoService;

    @GET
    @Path("/{provCod}/distritos")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDistritosByProvincia(@PathParam("provCod") String provCod) {
        try {
            List<DistritoEntity> lista = distritoService.findByProvincia(provCod);
            if (lista.isEmpty()) return Response.noContent().build();
            return Response.ok().entity(lista).build();
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> err = new HashMap<>();
            err.put("message", "Error interno");
            return Response.serverError().entity(err).build();
        }
    }
}
