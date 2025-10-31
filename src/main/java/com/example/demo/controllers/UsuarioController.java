package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Persona;
import com.example.demo.model.Rol;
import com.example.demo.model.Usuario;
import com.example.demo.repository.PersonaRepository;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private RolRepository rolRepository;

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("persona", new Persona());
        List<Rol> roles = rolRepository.findAll();
        model.addAttribute("roles", roles);
        return "usuarioRegister";
    }

    @PostMapping("/registro")
    @Transactional
    public String registrarUsuario(
            @ModelAttribute("usuario") Usuario usuario,
            @ModelAttribute("persona") Persona persona,
            Model model) {

        Rol rolSeleccionado = rolRepository.findById(usuario.getRol().getId())
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));

        usuario.setRol(rolSeleccionado);
        usuario.setPersona(persona);
        persona.setUsuario(usuario);

        usuarioRepository.save(usuario);

        return "redirect:/usuario/usuarios";
    }

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        // List<Usuario> usuarios = usuarioRepository.findAll();
        List<Usuario> usuarios = usuarioRepository.findAllWithPersona();
        model.addAttribute("usuarios", usuarios);
        return "usuarioList";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
        List<Rol> roles = rolRepository.findAll();

        model.addAttribute("usuario", usuario);
        model.addAttribute("persona", usuario.getPersona());
        model.addAttribute("roles", roles);
        return "usuarioEdit";
    }

    @PostMapping("/usuarios/actualizar/{id}")
    @Transactional
    public String actualizarUsuario(
            @PathVariable Long id,
            @ModelAttribute("usuario") Usuario usuarioActualizado,
            @ModelAttribute("persona") Persona personaActualizada,
            Long rolId) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Persona persona = usuario.getPersona();

        persona.setNombre(personaActualizada.getNombre());
        persona.setApellidos(personaActualizada.getApellidos());
        persona.setDni(personaActualizada.getDni());
        persona.setFechaNacimiento(personaActualizada.getFechaNacimiento());

        usuario.setCorreo(usuarioActualizado.getCorreo());
        usuario.setContrasena(usuarioActualizado.getContrasena());
        usuario.setRol(rolRepository.findById(rolId)
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado")));

        personaRepository.save(persona);
        usuarioRepository.save(usuario);

        return "redirect:/usuario/usuarios";
    }

    @GetMapping("/usuarios/eliminar/{id}")
    @Transactional
    public String eliminarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Persona persona = usuario.getPersona();

        usuarioRepository.delete(usuario);
        if (persona != null) {
            personaRepository.delete(persona);
        }

        return "redirect:/usuario/usuarios";
    }
}