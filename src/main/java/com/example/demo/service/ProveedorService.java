package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Proveedor;
import com.example.demo.repository.ProveedorRepository;

@Service
public class ProveedorService {

	@Autowired
    private ProveedorRepository proveedorRepository;
	
	public List<Proveedor> getProveedorListAll() {
		return proveedorRepository.findAll();
	}
	
	public Proveedor register(Proveedor proveedor) {
		return proveedorRepository.save(proveedor);
	}
	
	public Proveedor getProveedorById(Long id) {
		return proveedorRepository.findById(id).orElse(null);
	}
	
	public Proveedor update(Proveedor proveedor) {
		return proveedorRepository.save(proveedor);
	}
	
	public void eliminar(Long id) {
		proveedorRepository.deleteById(id);
    }
	
}
