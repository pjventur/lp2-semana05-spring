package com.example.demo.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.model.Proveedor;
import com.example.demo.service.CategoriaService;
import com.example.demo.service.ProductoService;
import com.example.demo.service.ProveedorService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

	@Autowired
    private CategoriaService categoriaService;
	
	@Autowired
    private ProveedorService proveedorService;
	
	@Autowired
    private ProductoService productoService;
	
	@GetMapping("/productos")
    public String listarProductos(Model model) {
        List<Producto> productos = 
        		productoService.getProductoListAll();
        model.addAttribute("productos", productos);
        return "productoList"; 
    }
	
	@GetMapping("/producto/registrar")
    public String mostrarFormularioRegistro(Model model) {
        List<Proveedor> proveedores = 
        		proveedorService.getProveedorListAll();
        List<Categoria> categorias = 
        		categoriaService.getCategoriaListAll();
        model.addAttribute("proveedores", proveedores);
        model.addAttribute("categorias", categorias);
        return "productoRegister";
    }
	
	@PostMapping("/producto/registrar")
    public String registrarProducto(
    		@RequestParam("nombre") String nombre,
            @RequestParam("precio") Double precio,
            @RequestParam("stock") int stock,
            @RequestParam("idCategoria") Long idCategoria,
            @RequestParam("idProveedor") Long idProveedor,
            @RequestParam("imagen") MultipartFile archivoImagen,
            Model model) {

        Categoria categoria = 
        		categoriaService.getCategoriaById(idCategoria);
        if (categoria == null) {
            model.addAttribute("error", "categoria no encontrada");
            return "error";
        }
        
        Proveedor proveedor = proveedorService.getProveedorById(idProveedor);
        if (proveedor == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);
        producto.setProveedor(proveedor);
        
        try {
            if (!archivoImagen.isEmpty()) {
                byte[] imagenBytes = archivoImagen.getBytes();
                producto.setImagen(imagenBytes);
            }
            productoService.register(producto);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // productoService.register(producto);

        List<Producto> productos = productoService.getProductoListAll();
        model.addAttribute("productos", productos);
        return "productoList";
    }
	
	@GetMapping("/producto/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Producto producto = productoService.getProductoById(id);
        if (producto == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }
        List<Proveedor> proveedores = proveedorService.getProveedorListAll();
        List<Categoria> categorias = categoriaService.getCategoriaListAll();
        model.addAttribute("proveedores", proveedores);
        model.addAttribute("categorias", categorias);
        model.addAttribute("producto", producto);
        return "productoEdit";
    }
	
	@PostMapping("/producto/editar")
    public String actualizarProducto(@RequestParam("id") Long id,
    		@RequestParam("nombre") String nombre,
            @RequestParam("precio") Double precio,
            @RequestParam("stock") int stock,
            @RequestParam("idCategoria") Long idCategoria,
            @RequestParam("idProveedor") Long idProveedor,
                                  Model model) {

		Producto producto = productoService.getProductoById(id);
        if (producto == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }

        Categoria categoria = categoriaService.getCategoriaById(idCategoria);
        if (categoria == null) {
            model.addAttribute("error", "categoria no encontrada");
            return "error";
        }
        
        Proveedor proveedor = proveedorService.getProveedorById(idProveedor);
        if (proveedor == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);
        producto.setProveedor(proveedor);

        productoService.update(producto);

        List<Producto> productos = productoService.getProductoListAll();
        model.addAttribute("productos", productos);
        return "productoList";
    }
	
	@GetMapping("/producto/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id, Model model) {
		productoService.eliminar(id);
		List<Producto> productos = productoService.getProductoListAll();
        model.addAttribute("productos", productos);
        return "productoList";
    }

	
	@GetMapping("/productos/imagen/{id}")
	@ResponseBody
	public ResponseEntity<byte[]> obtenerImagen(@PathVariable Long id) {
	    Producto producto = productoService.getProductoById(id);

	    if (producto != null && producto.getImagen() != null) {
	        byte[] imagen = producto.getImagen();

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.IMAGE_JPEG);

	        return new ResponseEntity<>(imagen, headers, HttpStatus.OK);
	    }

	    return ResponseEntity.notFound().build();
	}

	
	
}
