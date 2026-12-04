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
        @NamedQuery(name = "Caja.buscarPorNumero", query = "SELECT c FROM Caja c WHERE c.numero = :numero"),
        @NamedQuery(name = "Caja.buscarPorEstado", query = "SELECT c FROM Caja c WHERE c.isAbierta = :isAbierta")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Caja.buscarPorNumeroNamedNative", query = "SELECT * FROM cajas c WHERE c.caja_numero = :numero", resultClass = Caja.class),
        @NamedNativeQuery(name = "Caja.buscarPorEstadoNamedNative", query = "SELECT * FROM cajas c WHERE c.caja_isAbierta = :isAbierta", resultClass = Caja.class)
})
@Entity
@Table(name = "cajas")
public class Caja {

    @Id
    @SequenceGenerator(name = "caja_seq", sequenceName = "caja_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caja_seq")
    @Column(name = "caja_id")
    private Integer id;

    @Column(name = "caja_numero")
    private String numero;

    @Column(name = "caja_saldoInicial")
    private double saldoInicial;

    @Column(name = "caja_saldoActual")
    private double saldoActual;

    @Column(name = "caja_isAbierta")
    private boolean isAbierta;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNumeroCaja() {
        return numero;
    }

    public void setNumeroCaja(String numeroCaja) {
        this.numero = numeroCaja;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }

    public boolean isAbierta() {
        return isAbierta;
    }

    public void setAbierta(boolean abierta) {
        this.isAbierta = abierta;
    }

    @Override
    public String toString() {
        return "Caja [id=" + id + ", numero=" + numero + ", saldoActual=" + saldoActual + ", isAbierta=" + isAbierta + "]";
    }
}