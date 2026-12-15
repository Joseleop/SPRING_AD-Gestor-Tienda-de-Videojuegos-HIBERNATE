package es.studium.videojuegos.modelo;

import jakarta.persistence.*;

@Entity
@Table(name= "videojuegos")
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "idVideojuego")
    private int idVideojuego;

    @Column(name= "tituloVideojuego")
    private String titulo;

    @Column(name= "plataformaVideojuego")
    private String plataforma;

    @Column(name= "precioVideojuego")
    private double precio;

    //public Videojuego(){}

    public Videojuego(){
        this.idVideojuego = 0;
        this.titulo = "";
        this.plataforma = "";
        this.precio = 0;
    }

    public Videojuego(String titulo, String plataforma, double precio){
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public Videojuego(int idVideojuego, String titulo, String plataforma, double precio){
        this.idVideojuego = idVideojuego;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "idVideojuego=" + idVideojuego +
                ", titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", precio=" + precio +
                '}';
    }
}
