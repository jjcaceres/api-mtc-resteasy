package pe.edu.galaxy.training.api.mtc.resteasy.api;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.DepartamentoService;
import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.ProvinciaService;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DepartamentoEntity;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.ProvinciaEntity;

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

@Path("/departamentos")
public class DepartamentoREST {

    @EJB
    private DepartamentoService departamentoService;

    @EJB
    private ProvinciaService provinciaService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            List<DepartamentoEntity> lista = departamentoService.getAll();
            if (lista.isEmpty()) return Response.noContent().build();
            return Response.ok().entity(lista).build();
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> err = new HashMap<>();
            err.put("message", "Error interno");
            return Response.serverError().entity(err).build();
        }
    }

    @GET
    @Path("/{depCod}/provincias")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getProvinciasByDepartamento(@PathParam("depCod") String depCod) {
        try {
            List<ProvinciaEntity> lista = provinciaService.findByDepartamento(depCod);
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
