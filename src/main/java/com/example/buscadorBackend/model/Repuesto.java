package com.example.buscadorBackend.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(
        name = "repuestos",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_repuesto_codigo", columnNames = "codigo")
        }
)
public class Repuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String codigo;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(name = "descripcion_tecnica", length = 2000)
    private String descripcionTecnica;

    private String dimensiones;

    private String materiales;

    private String compatibilidades;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne(optional = false)
    @JoinColumn(name = "marca_id")
    private Marca marca;

    // Opcional: a qué diagrama pertenece esta pieza
    @ManyToOne(optional = true)
    @JoinColumn(name = "diagrama_id", nullable = true)
    private Diagrama diagrama;

    // 🔴 NUEVO: relación con las imágenes del repuesto
    @OneToMany(mappedBy = "repuesto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenRepuesto> imagenes;

    public Repuesto() {
    }

    public Repuesto(Long id, String codigo, String nombre, String descripcionTecnica,
                    String dimensiones, String materiales, String compatibilidades,
                    Categoria categoria, Marca marca, Diagrama diagrama) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcionTecnica = descripcionTecnica;
        this.dimensiones = dimensiones;
        this.materiales = materiales;
        this.compatibilidades = compatibilidades;
        this.categoria = categoria;
        this.marca = marca;
        this.diagrama = diagrama;
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcionTecnica() {
        return descripcionTecnica;
    }

    public void setDescripcionTecnica(String descripcionTecnica) {
        this.descripcionTecnica = descripcionTecnica;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public void setDimensiones(String dimensiones) {
        this.dimensiones = dimensiones;
    }

    public String getMateriales() {
        return materiales;
    }

    public void setMateriales(String materiales) {
        this.materiales = materiales;
    }

    public String getCompatibilidades() {
        return compatibilidades;
    }

    public void setCompatibilidades(String compatibilidades) {
        this.compatibilidades = compatibilidades;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Diagrama getDiagrama() {
        return diagrama;
    }

    public void setDiagrama(Diagrama diagrama) {
        this.diagrama = diagrama;
    }

    // 🔴 NUEVOS getters/setters para imágenes
    public List<ImagenRepuesto> getImagenes() {
        return imagenes;
    }

    public void setImagenes(List<ImagenRepuesto> imagenes) {
        this.imagenes = imagenes;
    }
}
