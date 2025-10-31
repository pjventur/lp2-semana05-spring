package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Categoria;
import com.example.demo.repository.CategoriaRepository;

@Service
public class CategoriaService {

	@Autowired
    private CategoriaRepository categoriaRepository;
	
	public List<Categoria> getCategoriaListAll() {
		return categoriaRepository.findAll();
	}
	
	public Categoria register(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}
	
	public Categoria getCategoriaById(Long id) {
		return categoriaRepository.findById(id).orElse(null);
	}
	
	public Categoria update(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}
	
	public void eliminar(Long id) {
		categoriaRepository.deleteById(id);
    }
}
