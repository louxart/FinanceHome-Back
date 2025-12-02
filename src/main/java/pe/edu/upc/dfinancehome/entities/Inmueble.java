package pe.edu.upc.dfinancehome.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Inmueble")
public class Inmueble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idInmueble;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false, length = 150)
    private String ubicacion;

    @Column(nullable = false)
    private double precioVenta;

    @Column(nullable = false)
    private double areaConstruida;

    @Column(nullable = false)
    private int habitaciones;

    // Getters y setters
    public int getIdInmueble() {
        return idInmueble;
    }
    public void setIdInmueble(int idInmueble) {
        this.idInmueble = idInmueble;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getUbicacion() {
        return ubicacion;
    }
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    public double getPrecioVenta() {
        return precioVenta;
    }
    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }
    public double getAreaConstruida() {
        return areaConstruida;
    }
    public void setAreaConstruida(double areaConstruida) {
        this.areaConstruida = areaConstruida;
    }
    public int getHabitaciones() {
        return habitaciones;
    }
    public void setHabitaciones(int habitaciones) {
        this.habitaciones = habitaciones;
    }
}
