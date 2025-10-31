package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Subject;
import com.example.demo.repository.SubjectRepository;

@Service
public class SubjectService {

	@Autowired // Inyección de dependencias 
	private SubjectRepository subjectRepository;
	
	public List<Subject> getSubjectListAll() {
		return subjectRepository.findAll();
	}
	
	public Subject register(Subject subject) {
		return subjectRepository.save(subject);
	}
	
	public Subject getSubjectById(int id) {
		return subjectRepository.findById(id).orElse(null);
	}
	
	public Subject update(Subject subject) {
		return subjectRepository.save(subject);
	}
	
}


