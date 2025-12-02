package pe.edu.upc.dfinancehome.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "SimulacionCredito")
public class SimulacionCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSimulacion;

    @Column(nullable = false)
    private LocalDate fechaSimulacion;

    @Column(nullable = false)
    private double montoCredito;

    @Column(nullable = false)
    private double cuotaInicial;

    @Column(nullable = false)
    private double tasaAnual;

    @Column(nullable = false, length = 15)
    private String tipoTasa; // "Nominal" / "Efectiva"

    @Column(nullable = false)
    private int plazoMeses;

    @Column(nullable = false, length = 3)
    private String moneda; // "PEN" / "USD"

    @Column(nullable = false)
    private double tipoCambio;

    @Column(nullable = false)
    private double cuotaMensual;

    @Column
    private double van;

    @Column
    private double tir;

    @Column
    private double tcea;

    // Relaciones
    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idInmueble", nullable = false)
    private Inmueble inmueble;

    // Getters y setters
    public int getIdSimulacion() {
        return idSimulacion;
    }
    public void setIdSimulacion(int idSimulacion) {
        this.idSimulacion = idSimulacion;
    }
    public LocalDate getFechaSimulacion() {
        return fechaSimulacion;
    }
    public void setFechaSimulacion(LocalDate fechaSimulacion) {
        this.fechaSimulacion = fechaSimulacion;
    }
    public double getMontoCredito() {
        return montoCredito;
    }
    public void setMontoCredito(double montoCredito) {
        this.montoCredito = montoCredito;
    }
    public double getCuotaInicial() {
        return cuotaInicial;
    }
    public void setCuotaInicial(double cuotaInicial) {
        this.cuotaInicial = cuotaInicial;
    }
    public double getTasaAnual() {
        return tasaAnual;
    }
    public void setTasaAnual(double tasaAnual) {
        this.tasaAnual = tasaAnual;
    }
    public String getTipoTasa() {
        return tipoTasa;
    }
    public void setTipoTasa(String tipoTasa) {
        this.tipoTasa = tipoTasa;
    }
    public int getPlazoMeses() {
        return plazoMeses;
    }
    public void setPlazoMeses(int plazoMeses) {
        this.plazoMeses = plazoMeses;
    }
    public String getMoneda() {
        return moneda;
    }
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    public double getTipoCambio() {
        return tipoCambio;
    }
    public void setTipoCambio(double tipoCambio) {
        this.tipoCambio = tipoCambio;
    }
    public double getCuotaMensual() {
        return cuotaMensual;
    }
    public void setCuotaMensual(double cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }
    public double getVan() {
        return van;
    }
    public void setVan(double van) {
        this.van = van;
    }
    public double getTir() {
        return tir;
    }
    public void setTir(double tir) {
        this.tir = tir;
    }
    public double getTcea() {
        return tcea;
    }
    public void setTcea(double tcea) {
        this.tcea = tcea;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Inmueble getInmueble() {
        return inmueble;
    }
    public void setInmueble(Inmueble inmueble) {
        this.inmueble = inmueble;
    }
}
