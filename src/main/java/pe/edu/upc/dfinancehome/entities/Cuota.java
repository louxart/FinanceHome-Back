package pe.edu.upc.dfinancehome.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Cuota")
public class Cuota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCuota;

    @Column(nullable = false)
    private int numeroCuota;

    @Column(nullable = false)
    private double saldoInicial;

    @Column(nullable = false)
    private double interes;

    @Column(nullable = false)
    private double amortizacion;

    @Column(nullable = false)
    private double cuotaFija;

    @Column(nullable = false)
    private double seguro;

    @Column(nullable = false)
    private double cuotaTotal;

    @Column(nullable = false)
    private double saldoFinal;

    @ManyToOne
    @JoinColumn(name = "idSimulacion", nullable = false)
    private SimulacionCredito simulacionCredito;

    // Getters y setters
    public int getIdCuota() {
        return idCuota;
    }
    public void setIdCuota(int idCuota) {
        this.idCuota = idCuota;
    }
    public int getNumeroCuota() {
        return numeroCuota;
    }
    public void setNumeroCuota(int numeroCuota) {
        this.numeroCuota = numeroCuota;
    }
    public double getSaldoInicial() {
        return saldoInicial;
    }
    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }
    public double getInteres() {
        return interes;
    }
    public void setInteres(double interes) {
        this.interes = interes;
    }
    public double getAmortizacion() {
        return amortizacion;
    }
    public void setAmortizacion(double amortizacion) {
        this.amortizacion = amortizacion;
    }
    public double getCuotaFija() {
        return cuotaFija;
    }
    public void setCuotaFija(double cuotaFija) {
        this.cuotaFija = cuotaFija;
    }
    public double getSeguro() {
        return seguro;
    }
    public void setSeguro(double seguro) {
        this.seguro = seguro;
    }
    public double getCuotaTotal() {
        return cuotaTotal;
    }
    public void setCuotaTotal(double cuotaTotal) {
        this.cuotaTotal = cuotaTotal;
    }
    public double getSaldoFinal() {
        return saldoFinal;
    }
    public void setSaldoFinal(double saldoFinal) {
        this.saldoFinal = saldoFinal;
    }
    public SimulacionCredito getSimulacionCredito() {
        return simulacionCredito;
    }
    public void setSimulacionCredito(SimulacionCredito simulacionCredito) {
        this.simulacionCredito = simulacionCredito;
    }
}
