package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Subject;
import com.example.demo.service.SubjectService;

@Controller
@RequestMapping("/subject")
public class SubjectController {
	
	@Autowired
	private SubjectService subjectService;

	@GetMapping("/list")
	public String listar(Model model) {
		
		List<Subject> subjects = subjectService.getSubjectListAll();
		model.addAttribute("cursos", subjects);
		
		return "subjectList";
	}
	
	@GetMapping("/register")
	public String register() {
		return "subjectRegister";
	}
	
	
	@PostMapping("/register")
	public String createSubject(@RequestParam("nombreCurso") String nombre, 
			@RequestParam("codigoCurso") String codigo, Model model) {
		
		Subject subject = new Subject();
		subject.setNombre(nombre);
		subject.setCodigo(codigo);
		
		subjectService.register(subject);
		
		List<Subject> subjects = subjectService.getSubjectListAll();
		model.addAttribute("cursos", subjects);
		
		return "subjectList";
	}
	
	@GetMapping("/edit/{id}")
	public String getSubjectById(@PathVariable int id, Model model) {
		Subject subject = subjectService.getSubjectById(id);
		model.addAttribute("curso", subject);
		return "subjectEdit";
	}
	
	@PostMapping("/edit")
	public String updateSubject(@RequestParam("id") int id, 
			@RequestParam("nombreCurso") String nombre, 
			@RequestParam("codigoCurso") String codigo, Model model) {
		
		Subject subject = subjectService.getSubjectById(id);
		subject.setNombre(nombre);
		subject.setCodigo(codigo);
		
		subjectService.update(subject);
		
		List<Subject> subjects = subjectService.getSubjectListAll();
		model.addAttribute("cursos", subjects);
		
		return "subjectList";
	}
	
	
}
