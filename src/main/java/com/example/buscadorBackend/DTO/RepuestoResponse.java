package com.example.buscadorBackend.DTO;

import com.example.buscadorBackend.model.Repuesto;
import com.example.buscadorBackend.model.ImagenRepuesto;

import java.util.List;
import java.util.stream.Collectors;

public class RepuestoResponse {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcionTecnica;
    private String dimensiones;
    private String materiales;
    private String compatibilidades;

    private Long categoriaId;
    private String categoriaNombre;

    private Long marcaId;
    private String marcaNombre;

    private Long diagramaId;
    private String diagramaNombre;

    private String categoria;  // 👈
    private String marca;      // 👈
    private String diagrama;   // 👈

    private List<ImagenRepuestoResponse> imagenes;

    // ---------- MÉTODO DE MAPE0 DESDE ENTITY ----------
    public static RepuestoResponse fromEntity(Repuesto repuesto) {
        RepuestoResponse dto = new RepuestoResponse();

        dto.setId(repuesto.getId());
        dto.setCodigo(repuesto.getCodigo());
        dto.setNombre(repuesto.getNombre());
        dto.setDescripcionTecnica(repuesto.getDescripcionTecnica());
        dto.setDimensiones(repuesto.getDimensiones());
        dto.setMateriales(repuesto.getMateriales());
        dto.setCompatibilidades(repuesto.getCompatibilidades());

        if (repuesto.getCategoria() != null) {
            dto.setCategoriaId(repuesto.getCategoria().getId());
            dto.setCategoriaNombre(repuesto.getCategoria().getNombre());
        }

        if (repuesto.getMarca() != null) {
            dto.setMarcaId(repuesto.getMarca().getId());
            dto.setMarcaNombre(repuesto.getMarca().getNombre());
        }

        if (repuesto.getDiagrama() != null) {
            dto.setDiagramaId(repuesto.getDiagrama().getId());
            dto.setDiagramaNombre(repuesto.getDiagrama().getNombre());
        }

        if (repuesto.getImagenes() != null) {
            List<ImagenRepuestoResponse> imgs = repuesto.getImagenes()
                    .stream()
                    .map(ImagenRepuestoResponse::fromEntity)
                    .collect(Collectors.toList());
            dto.setImagenes(imgs);
        }

        return dto;
    }

    // ---------- GETTERS y SETTERS ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcionTecnica() { return descripcionTecnica; }
    public void setDescripcionTecnica(String descripcionTecnica) { this.descripcionTecnica = descripcionTecnica; }

    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }

    public String getMateriales() { return materiales; }
    public void setMateriales(String materiales) { this.materiales = materiales; }

    public String getCompatibilidades() { return compatibilidades; }
    public void setCompatibilidades(String compatibilidades) { this.compatibilidades = compatibilidades; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public String getCategoriaNombre() { return categoriaNombre; }
    public void setCategoriaNombre(String categoriaNombre) { this.categoriaNombre = categoriaNombre; }

    public Long getMarcaId() { return marcaId; }
    public void setMarcaId(Long marcaId) { this.marcaId = marcaId; }

    public String getMarcaNombre() { return marcaNombre; }
    public void setMarcaNombre(String marcaNombre) { this.marcaNombre = marcaNombre; }

    public Long getDiagramaId() { return diagramaId; }
    public void setDiagramaId(Long diagramaId) { this.diagramaId = diagramaId; }

    public String getDiagramaNombre() { return diagramaNombre; }
    public void setDiagramaNombre(String diagramaNombre) { this.diagramaNombre = diagramaNombre; }

    public List<ImagenRepuestoResponse> getImagenes() { return imagenes; }
    public void setImagenes(List<ImagenRepuestoResponse> imagenes) { this.imagenes = imagenes; }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getDiagrama() {
        return diagrama;
    }

    public void setDiagrama(String diagrama) {
        this.diagrama = diagrama;
    }
}
