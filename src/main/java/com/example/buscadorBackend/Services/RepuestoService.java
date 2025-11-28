package com.example.buscadorBackend.Services;
import com.example.buscadorBackend.DTO.RepuestoRequest;
import com.example.buscadorBackend.model.ImagenRepuesto;
import com.example.buscadorBackend.model.Repuesto;

import java.util.List;
    public interface RepuestoService {

        Repuesto crearRepuesto(RepuestoRequest request);


        Repuesto actualizarRepuesto(Long repuestoId,
                                    Repuesto datos,
                                    Long categoriaId,
                                    Long marcaId,
                                    Long diagramaId,
                                    List<ImagenRepuesto> nuevasImagenes);

        Repuesto obtenerPorId(Long id);

        List<Repuesto> listarTodos();


        List<Repuesto> buscarPorCodigo(String codigo);


        List<Repuesto> buscarPorNombre(String nombre);

        void eliminar(Long id);
    }


