package pe.edu.galaxy.training.api.mtc.resteasy.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_PROVINCIA")
public class ProvinciaEntity {

    @Id
    @Column(name = "PROV_COD")
    private String provCod;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "DEP_COD")
    private String depCod;

    @Column(name = "ESTADO")
    private String estado;

    public String getProvCod() { return provCod; }
    public void setProvCod(String provCod) { this.provCod = provCod; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDepCod() { return depCod; }
    public void setDepCod(String depCod) { this.depCod = depCod; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
