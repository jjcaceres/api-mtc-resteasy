package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf;

import javax.persistence.PersistenceException;
import java.util.List;

public interface GenericoDAO<T> {

    List<T> getAll() throws PersistenceException;
    T find(Object id) throws PersistenceException;
    boolean save(T t) throws PersistenceException;
    boolean remove(T t) throws PersistenceException;
}
