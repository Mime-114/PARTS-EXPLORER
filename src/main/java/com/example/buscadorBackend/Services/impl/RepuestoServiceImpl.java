package com.example.buscadorBackend.Services.impl;

import com.example.buscadorBackend.DTO.ImagenRepuestoRequest;
import com.example.buscadorBackend.DTO.RepuestoRequest;
import com.example.buscadorBackend.model.*;
import com.example.buscadorBackend.repository.*;
import com.example.buscadorBackend.Services.RepuestoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

    @Service
    public class RepuestoServiceImpl implements RepuestoService {

        private final RepuestoRepository repuestoRepository;
        private final CategoriaRepository categoriaRepository;
        private final MarcaRepository marcaRepository;
        private final DiagramaRepository diagramaRepository;
        private final ImagenRepuestoRepository imagenRepuestoRepository;

        public RepuestoServiceImpl(RepuestoRepository repuestoRepository,
                                   CategoriaRepository categoriaRepository,
                                   MarcaRepository marcaRepository,
                                   DiagramaRepository diagramaRepository,
                                   ImagenRepuestoRepository imagenRepuestoRepository) {
            this.repuestoRepository = repuestoRepository;
            this.categoriaRepository = categoriaRepository;
            this.marcaRepository = marcaRepository;
            this.diagramaRepository = diagramaRepository;
            this.imagenRepuestoRepository = imagenRepuestoRepository;
        }

        @Override
        @Transactional
        public Repuesto crearRepuesto(RepuestoRequest request) {

            // 1. Resolver o crear categoría
            Categoria categoria;
            if (request.getCategoriaId() != null) {
                categoria = categoriaRepository.findById(request.getCategoriaId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Categoría no encontrada con id: " + request.getCategoriaId()));
            } else if (request.getCategoriaNombre() != null) {
                categoria = new Categoria();
                categoria.setNombre(request.getCategoriaNombre());
                categoria.setDescripcion("Creada automáticamente desde repuesto");
                categoria = categoriaRepository.save(categoria);
            } else {
                throw new IllegalArgumentException("Debe enviar categoriaId o categoriaNombre");
            }

            // 2. Resolver o crear marca
            Marca marca;
            if (request.getMarcaId() != null) {
                marca = marcaRepository.findById(request.getMarcaId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Marca no encontrada con id: " + request.getMarcaId()));
            } else if (request.getMarcaNombre() != null) {
                marca = new Marca();
                marca.setNombre(request.getMarcaNombre());
                marca.setPaisOrigen("Desconocido");
                marca = marcaRepository.save(marca);
            } else {
                throw new IllegalArgumentException("Debe enviar marcaId o marcaNombre");
            }

            // 3. Resolver o crear diagrama (opcional)
            Diagrama diagrama = null;
            if (request.getDiagramaId() != null) {
                diagrama = diagramaRepository.findById(request.getDiagramaId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Diagrama no encontrado con id: " + request.getDiagramaId()));
            } else if (request.getDiagramaNombre() != null) {
                diagrama = new Diagrama();
                diagrama.setNombre(request.getDiagramaNombre());
                diagrama.setDescripcion(request.getDiagramaDescripcion());
                diagrama.setImagenBase64(request.getDiagramaImagenBase64());
                diagrama = diagramaRepository.save(diagrama);
            }

            // 4. Crear el repuesto con las relaciones ya resueltas
            Repuesto repuesto = new Repuesto();
            repuesto.setCodigo(request.getCodigo());
            repuesto.setNombre(request.getNombre());
            repuesto.setDescripcionTecnica(request.getDescripcionTecnica());
            repuesto.setDimensiones(request.getDimensiones());
            repuesto.setMateriales(request.getMateriales());
            repuesto.setCompatibilidades(request.getCompatibilidades());
            repuesto.setCategoria(categoria);
            repuesto.setMarca(marca);
            repuesto.setDiagrama(diagrama);

            Repuesto repuestoGuardado = repuestoRepository.save(repuesto);

            // 5. Imágenes (si las hay)
            if (request.getImagenes() != null) {
                for (ImagenRepuestoRequest imgReq : request.getImagenes()) {
                    ImagenRepuesto img = new ImagenRepuesto();
                    img.setNombreArchivo(imgReq.getNombreArchivo());
                    img.setTipoContenido(imgReq.getTipoContenido());
                    img.setContenidoBase64(imgReq.getContenidoBase64());
                    img.setRepuesto(repuestoGuardado);
                    imagenRepuestoRepository.save(img);
                }
            }

            return repuestoGuardado;
        }


        @Override
        @Transactional
        public Repuesto actualizarRepuesto(Long repuestoId,
                                           Repuesto datos,
                                           Long categoriaId,
                                           Long marcaId,
                                           Long diagramaId,
                                           List<ImagenRepuesto> nuevasImagenes) {

            Repuesto existente = repuestoRepository.findById(repuestoId)
                    .orElseThrow(() -> new IllegalArgumentException("Repuesto no encontrado"));

            existente.setCodigo(datos.getCodigo());
            existente.setNombre(datos.getNombre());
            existente.setDescripcionTecnica(datos.getDescripcionTecnica());
            existente.setDimensiones(datos.getDimensiones());
            existente.setMateriales(datos.getMateriales());
            existente.setCompatibilidades(datos.getCompatibilidades());

            if (categoriaId != null) {
                var categoria = categoriaRepository.findById(categoriaId)
                        .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
                existente.setCategoria(categoria);
            }

            if (marcaId != null) {
                var marca = marcaRepository.findById(marcaId)
                        .orElseThrow(() -> new IllegalArgumentException("Marca no encontrada"));
                existente.setMarca(marca);
            }

            if (diagramaId != null) {
                var diagrama = diagramaRepository.findById(diagramaId)
                        .orElseThrow(() -> new IllegalArgumentException("Diagrama no encontrado"));
                existente.setDiagrama(diagrama);
            } else {
                existente.setDiagrama(null); // opcional: quitar diagrama
            }

            Repuesto actualizado = repuestoRepository.save(existente);

            if (nuevasImagenes != null) {
                imagenRepuestoRepository.deleteByRepuestoId(actualizado.getId());

                for (ImagenRepuesto img : nuevasImagenes) {
                    img.setRepuesto(actualizado);
                    imagenRepuestoRepository.save(img);
                }
            }

            return actualizado;
        }

        @Override
        @Transactional(readOnly = true)
        public Repuesto obtenerPorId(Long id) {
            return repuestoRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Repuesto no encontrado"));
        }

        @Override
        @Transactional(readOnly = true)
        public List<Repuesto> listarTodos() {
            return repuestoRepository.findAll();
        }

        @Override
        @Transactional(readOnly = true)
        public List<Repuesto> buscarPorCodigo(String codigo) {
            if (codigo == null || codigo.isBlank()) {
                return repuestoRepository.findAll();
            }
            return repuestoRepository.findByCodigoContainingIgnoreCase(codigo);
        }

        @Override
        @Transactional(readOnly = true)
        public List<Repuesto> buscarPorNombre(String nombre) {
            if (nombre == null || nombre.isBlank()) {
                return repuestoRepository.findAll();
            }
            return repuestoRepository.findByNombreContainingIgnoreCase(nombre);
        }


        @Override
        @Transactional
        public void eliminar(Long id) {
            imagenRepuestoRepository.deleteByRepuestoId(id);
            repuestoRepository.deleteById(id);
        }


    }


