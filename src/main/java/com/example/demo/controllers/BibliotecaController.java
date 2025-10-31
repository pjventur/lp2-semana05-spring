package com.example.demo.controllers;


import com.example.demo.model.Libro;
import com.example.demo.model.Categoria;
import com.example.demo.model.Editorial;
import com.example.demo.service.BibliotecaService;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/biblioteca")
public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

  
    @GetMapping("/libros")
    public String listarLibros(Model model) {
        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList"; 
    }

 
    @GetMapping("/libros/registrar")
    public String mostrarFormularioRegistro(Model model) {
        List<Editorial> editoriales = bibliotecaService.listarEditoriales();
        model.addAttribute("editoriales", editoriales);
        return "libroRegister";
    }

    @PostMapping("/libros/registrar")
    public String registrarLibro(@RequestParam("titulo") String titulo,
                                 @RequestParam("autor") String autor,
                                 @RequestParam("anioPublicacion") int anio,
                                 @RequestParam("idEditorial") Long idEditorial,
                                 Model model) {

        Editorial editorial = bibliotecaService.buscarEditorialPorId(idEditorial).orElse(null);
        if (editorial == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setAnioPublicacion(anio);
        libro.setEditorial(editorial);

        bibliotecaService.guardarLibro(libro);

        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }

  
    @GetMapping("/libros/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Libro libro = bibliotecaService.buscarLibroPorId(id).orElse(null);
        if (libro == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }
        List<Editorial> editoriales = bibliotecaService.listarEditoriales();
        model.addAttribute("libro", libro);
        model.addAttribute("editoriales", editoriales);
        return "libroEdit";
    }

    @PostMapping("/libros/editar")
    public String actualizarLibro(@RequestParam("id") Long id,
                                  @RequestParam("titulo") String titulo,
                                  @RequestParam("autor") String autor,
                                  @RequestParam("anioPublicacion") int anio,
                                  @RequestParam("idEditorial") Long idEditorial,
                                  Model model) {

        Libro libro = bibliotecaService.buscarLibroPorId(id).orElse(null);
        if (libro == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }

        Editorial editorial = bibliotecaService.buscarEditorialPorId(idEditorial).orElse(null);
        if (editorial == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setAnioPublicacion(anio);
        libro.setEditorial(editorial);

        bibliotecaService.guardarLibro(libro);

        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }


    @GetMapping("/libros/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id, Model model) {
        bibliotecaService.eliminarLibro(id);
        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }
    
    @GetMapping("/reporteLibros")
    public void reporte(HttpServletResponse response) throws JRException, 
    	IOException {
    	
    	InputStream jasperStream = this.getClass().getResourceAsStream("/reportes/reporteProductos.jasper");
    	
    	Map<String, Object> params = new HashMap<>();
    	params.put("usuario", "Jorge Ventura");
    	    	
    	List<Libro>  listLibros = new ArrayList<>();
    	listLibros.add(new Libro("Diez años de soledad", "Gabriel Garcia", 
    			2000, null));
    	listLibros.add(new Libro("Diez años de soledad", "Gabriel Garcia", 
    			2000, null));
    	listLibros.add(new Libro("Diez años de soledad", "Gabriel Garcia", 
    			2000, null));
    	listLibros.add(new Libro("Diez años de soledad", "Gabriel Garcia", 
    			2000, null));
    	
    	JRBeanCollectionDataSource datasource = 
    			new JRBeanCollectionDataSource(listLibros);
    	
    	JasperReport jasperReport = (JasperReport) 
    			JRLoader.loadObject(jasperStream);
    	JasperPrint jasperPrint = 
    			JasperFillManager.fillReport(jasperReport, params, datasource);
    	
    	response.setContentType("application/x-pdf");
    	response.setHeader("Content-disposition", "filename=reporteLibros.pdf");
    	
    	final OutputStream outputStream = response.getOutputStream();
    	
    	JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream);
    	
    }
    
}

