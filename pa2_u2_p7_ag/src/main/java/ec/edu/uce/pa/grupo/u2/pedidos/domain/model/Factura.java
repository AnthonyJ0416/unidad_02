package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
        @NamedQuery(name = "Factura.buscarPorNumeroFactura", query = "SELECT f FROM Factura f WHERE f.numeroFactura = :numeroFactura"),
        @NamedQuery(name = "Factura.buscarPorNombreVendedor", query = "SELECT f FROM Factura f WHERE f.nombreVendedor = :nombreVendedor")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Factura.buscarPorNumeroFacturaNamedNative", query = "SELECT * FROM facturas f WHERE f.fact_numFactura = :numeroFactura", resultClass = Factura.class),
        @NamedNativeQuery(name = "Factura.buscarPorNombreVendedorNamedNative", query = "SELECT * FROM facturas f WHERE f.fact_nombreVendedor = :nombreVendedor", resultClass = Factura.class)
})
@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @SequenceGenerator(name = "factura_seq", sequenceName = "factura_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_seq")
    @Column(name = "fact_id")
    private Integer id;

    @Column(name = "fact_nombreVendedor")
    private String nombreVendedor;

    @Column(name = "fact_numFactura")
    private String numeroFactura;

    @Column(name = "fact_total")
    private double total;

    @Column(name = "fact_fecha")
    private String fecha;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreVendedor() {
        return nombreVendedor;
    }

    public void setNombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Factura [id=" + id + ", numeroFactura=" + numeroFactura + ", total=" + total + "]";
    }
}