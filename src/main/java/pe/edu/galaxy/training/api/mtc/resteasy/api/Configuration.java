package pe.edu.galaxy.training.api.mtc.resteasy.api;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath(value = "/*")
public class Configuration extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<Class<?>>();
        classes.add(DepartamentoREST.class);
        classes.add(ProvinciaREST.class);
        classes.add(CorsFilter.class);
        return classes;
    }
}
