package pe.edu.galaxy.training.api.mtc.resteasy.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_DEPARTAMENTO")
public class DepartamentoEntity {

    @Id
    @Column(name = "DEP_COD")
    private String depCod;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "ESTADO")
    private String estado;

    public String getDepCod() { return depCod; }
    public void setDepCod(String depCod) { this.depCod = depCod; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
