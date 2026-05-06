package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.ProvinciaDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.ProvinciaEntity;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class ProvinciaDAOImpl implements ProvinciaDAO {

    @PersistenceContext(unitName = "api-mtc-resteasy")
    private EntityManager em;

    @Override
    public List<ProvinciaEntity> getAll() throws PersistenceException {
        try {
            return em.createQuery(
                "SELECT p FROM ProvinciaEntity p WHERE p.estado = '1' ORDER BY p.nombre",
                ProvinciaEntity.class
            ).getResultList();
        } catch (PersistenceException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public List<ProvinciaEntity> findByDepartamento(String depCod) throws PersistenceException {
        try {
            return em.createQuery(
                "SELECT p FROM ProvinciaEntity p WHERE p.depCod = :depCod AND p.estado = '1' ORDER BY p.nombre",
                ProvinciaEntity.class
            ).setParameter("depCod", depCod).getResultList();
        } catch (PersistenceException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public ProvinciaEntity find(Object id) throws PersistenceException {
        return em.find(ProvinciaEntity.class, id);
    }

    @Override
    public boolean save(ProvinciaEntity t) throws PersistenceException {
        return false;
    }

    @Override
    public boolean remove(ProvinciaEntity t) throws PersistenceException {
        return false;
    }
}
