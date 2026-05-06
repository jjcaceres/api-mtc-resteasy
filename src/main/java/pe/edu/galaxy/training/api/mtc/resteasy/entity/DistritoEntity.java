package pe.edu.galaxy.training.api.mtc.resteasy.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_DISTRITO")
public class DistritoEntity {

    @Id
    @Column(name = "DIST_COD")
    private String distCod;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "PROV_COD")
    private String provCod;

    @Column(name = "ESTADO")
    private String estado;

    public String getDistCod() { return distCod; }
    public void setDistCod(String distCod) { this.distCod = distCod; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getProvCod() { return provCod; }
    public void setProvCod(String provCod) { this.provCod = provCod; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
