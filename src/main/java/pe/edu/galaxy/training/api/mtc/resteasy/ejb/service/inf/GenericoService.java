package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf;

import javax.persistence.PersistenceException;
import java.util.List;

public interface GenericoService<T> {

    List<T> getAll() throws PersistenceException;
    T find(Object id) throws PersistenceException;
    boolean save(T t) throws PersistenceException;
    boolean remove(T t) throws PersistenceException;
}
