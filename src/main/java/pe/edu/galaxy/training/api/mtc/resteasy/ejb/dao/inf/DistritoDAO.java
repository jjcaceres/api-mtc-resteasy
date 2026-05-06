package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf;

import pe.edu.galaxy.training.api.mtc.resteasy.entity.DistritoEntity;

import javax.persistence.PersistenceException;
import java.util.List;

public interface DistritoDAO extends GenericoDAO<DistritoEntity> {

    List<DistritoEntity> findByProvincia(String provCod) throws PersistenceException;
}
