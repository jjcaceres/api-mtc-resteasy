package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf;

import pe.edu.galaxy.training.api.mtc.resteasy.entity.DistritoEntity;

import javax.persistence.PersistenceException;
import java.util.List;

public interface DistritoService extends GenericoService<DistritoEntity> {

    List<DistritoEntity> findByProvincia(String provCod) throws PersistenceException;
}
