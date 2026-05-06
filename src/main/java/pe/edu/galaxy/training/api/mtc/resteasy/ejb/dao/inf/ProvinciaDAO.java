package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf;

import pe.edu.galaxy.training.api.mtc.resteasy.entity.ProvinciaEntity;

import javax.persistence.PersistenceException;
import java.util.List;

public interface ProvinciaDAO extends GenericoDAO<ProvinciaEntity> {

    List<ProvinciaEntity> findByDepartamento(String depCod) throws PersistenceException;
}
