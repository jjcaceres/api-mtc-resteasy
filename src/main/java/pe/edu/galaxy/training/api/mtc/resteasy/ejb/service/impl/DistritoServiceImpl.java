package pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.impl;

import pe.edu.galaxy.training.api.mtc.resteasy.ejb.dao.inf.DistritoDAO;
import pe.edu.galaxy.training.api.mtc.resteasy.ejb.service.inf.DistritoService;
import pe.edu.galaxy.training.api.mtc.resteasy.entity.DistritoEntity;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.PersistenceException;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class DistritoServiceImpl implements DistritoService {

    @EJB
    private DistritoDAO distritoDAO;

    @Override
    public List<DistritoEntity> getAll() throws PersistenceException {
        return distritoDAO.getAll();
    }

    @Override
    public List<DistritoEntity> findByProvincia(String provCod) throws PersistenceException {
        return distritoDAO.findByProvincia(provCod);
    }

    @Override
    public DistritoEntity find(Object id) throws PersistenceException {
        return distritoDAO.find(id);
    }

    @Override
    public boolean save(DistritoEntity t) throws PersistenceException {
        return distritoDAO.save(t);
    }

    @Override
    public boolean remove(DistritoEntity t) throws PersistenceException {
        return distritoDAO.remove(t);
    }
}
