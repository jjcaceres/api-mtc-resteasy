package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.DepartamentoDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.DepartamentoService;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DepartamentoEntity;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class DepartamentoServiceImpl implements DepartamentoService {

    @EJB
    private DepartamentoDAO departamentoDAO;

    @Override
    public List<DepartamentoEntity> getAll() throws PersistenceException {
        return departamentoDAO.getAll();
    }

    @Override
    public DepartamentoEntity find(Object id) throws PersistenceException {
        return departamentoDAO.find(id);
    }

    @Override
    public boolean save(DepartamentoEntity t) throws PersistenceException {
        return departamentoDAO.save(t);
    }

    @Override
    public boolean remove(DepartamentoEntity t) throws PersistenceException {
        return departamentoDAO.remove(t);
    }
}
