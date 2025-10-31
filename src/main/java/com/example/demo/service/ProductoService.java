package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;

@Service
public class ProductoService {

	@Autowired
    private ProductoRepository productoRepository;
	
	public List<Producto> getProductoListAll() {
		return productoRepository.findAll();
	}
	
	public Producto register(Producto producto) {
		return productoRepository.save(producto);
	}
	
	public Producto getProductoById(Long id) {
		return productoRepository.findById(id).orElse(null);
	}
	
	public Producto update(Producto producto) {
		return productoRepository.save(producto);
	}
	
	public void eliminar(Long id) {
		productoRepository.deleteById(id);
    }
}
