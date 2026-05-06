package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.ProvinciaDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.ProvinciaService;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.ProvinciaEntity;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class ProvinciaServiceImpl implements ProvinciaService {

    @EJB
    private ProvinciaDAO provinciaDAO;

    @Override
    public List<ProvinciaEntity> getAll() throws PersistenceException {
        return provinciaDAO.getAll();
    }

    @Override
    public List<ProvinciaEntity> findByDepartamento(String depCod) throws PersistenceException {
        return provinciaDAO.findByDepartamento(depCod);
    }

    @Override
    public ProvinciaEntity find(Object id) throws PersistenceException {
        return provinciaDAO.find(id);
    }

    @Override
    public boolean save(ProvinciaEntity t) throws PersistenceException {
        return provinciaDAO.save(t);
    }

    @Override
    public boolean remove(ProvinciaEntity t) throws PersistenceException {
        return provinciaDAO.remove(t);
    }
}
