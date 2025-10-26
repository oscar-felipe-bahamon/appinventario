package com.inventary.cloud.service;

import com.inventary.cloud.dao.CategoriaDao;
import com.inventary.cloud.model.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaDao categoriaDao;
    
    public List<Categoria> findAll() {
        return categoriaDao.findAll();
    }
    
    public Optional<Categoria> findById(Long id) {
        return categoriaDao.findById(id);
    }
    
    public List<Categoria> findActivas() {
        return categoriaDao.findByActivoTrue();
    }
    
    public List<Categoria> buscarPorNombre(String nombre) {
        return categoriaDao.findByNombreContainingIgnoreCase(nombre);
    }
    
    public Categoria save(Categoria categoria) {
        return categoriaDao.save(categoria);
    }
    
    public void deleteById(Long id) {
        categoriaDao.deleteById(id);
    }
    
    public Categoria update(Long id, Categoria categoria) {
        if (categoriaDao.existsById(id)) {
            categoria.setId(id);
            return categoriaDao.save(categoria);
        }
        return null;
    }
}