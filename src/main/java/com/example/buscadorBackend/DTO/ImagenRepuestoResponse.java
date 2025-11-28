package com.example.buscadorBackend.DTO;

import com.example.buscadorBackend.model.ImagenRepuesto;

public class ImagenRepuestoResponse {

    private Long id;
    private String nombreArchivo;
    private String tipoContenido;
    private String contenidoBase64;

    public static ImagenRepuestoResponse fromEntity(ImagenRepuesto imagen) {
        ImagenRepuestoResponse dto = new ImagenRepuestoResponse();
        dto.setId(imagen.getId());
        dto.setNombreArchivo(imagen.getNombreArchivo());
        dto.setTipoContenido(imagen.getTipoContenido());
        dto.setContenidoBase64(imagen.getContenidoBase64());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getTipoContenido() { return tipoContenido; }
    public void setTipoContenido(String tipoContenido) { this.tipoContenido = tipoContenido; }

    public String getContenidoBase64() { return contenidoBase64; }
    public void setContenidoBase64(String contenidoBase64) { this.contenidoBase64 = contenidoBase64; }
}
