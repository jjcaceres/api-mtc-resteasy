package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf;

import pe.edu.galaxy.training.api.mtc.resteasy.entity.ProvinciaEntity;

import javax.persistence.PersistenceException;
import java.util.List;

public interface ProvinciaService extends GenericoService<ProvinciaEntity> {

    List<ProvinciaEntity> findByDepartamento(String depCod) throws PersistenceException;
}
