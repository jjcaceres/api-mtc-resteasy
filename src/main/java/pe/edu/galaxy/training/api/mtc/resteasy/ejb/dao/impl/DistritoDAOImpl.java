package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.DistritoDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DistritoEntity;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class DistritoDAOImpl implements DistritoDAO {

    @PersistenceContext(unitName = "api-mtc-resteasy")
    private EntityManager em;

    @Override
    public List<DistritoEntity> getAll() throws PersistenceException {
        try {
            return em.createQuery(
                "SELECT d FROM DistritoEntity d WHERE d.estado = '1' ORDER BY d.nombre",
                DistritoEntity.class
            ).getResultList();
        } catch (PersistenceException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public List<DistritoEntity> findByProvincia(String provCod) throws PersistenceException {
        try {
            return em.createQuery(
                "SELECT d FROM DistritoEntity d WHERE d.provCod = :provCod AND d.estado = '1' ORDER BY d.nombre",
                DistritoEntity.class
            ).setParameter("provCod", provCod).getResultList();
        } catch (PersistenceException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public DistritoEntity find(Object id) throws PersistenceException {
        return em.find(DistritoEntity.class, id);
    }

    @Override
    public boolean save(DistritoEntity t) throws PersistenceException {
        return false;
    }

    @Override
    public boolean remove(DistritoEntity t) throws PersistenceException {
        return false;
    }
}
