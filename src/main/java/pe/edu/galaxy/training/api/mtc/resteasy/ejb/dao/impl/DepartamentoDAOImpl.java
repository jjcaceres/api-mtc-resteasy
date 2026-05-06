package pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.DepartamentoDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DepartamentoEntity;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class DepartamentoDAOImpl implements DepartamentoDAO {

    @PersistenceContext(unitName = "api-mtc-resteasy")
    private EntityManager em;

    @Override
    public List<DepartamentoEntity> getAll() throws PersistenceException {
        try {
            return em.createQuery(
                "SELECT d FROM DepartamentoEntity d WHERE d.estado = '1' ORDER BY d.nombre",
                DepartamentoEntity.class
            ).getResultList();
        } catch (PersistenceException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public DepartamentoEntity find(Object id) throws PersistenceException {
        return em.find(DepartamentoEntity.class, id);
    }

    @Override
    public boolean save(DepartamentoEntity t) throws PersistenceException {
        return false;
    }

    @Override
    public boolean remove(DepartamentoEntity t) throws PersistenceException {
        return false;
    }
}
