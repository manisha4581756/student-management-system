package com.StudentManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagementSystem.entity.Students;
import com.StudentManagementSystem.service.StudentService;

@Service
public  class ServiceImpl implements StudentService {
	
	@Autowired
	com.StudentManagementSystem.repository.Studentrepository Studentrepository;
	
	@Override
	public List<Students> getAllStudents(){
		
		List<Students> list = Studentrepository.findAll();
		return  list;
	}
	
	@Override
	public Students saveStudent(Students student)
	{
		return Studentrepository.save(student);
	}

	@Override
	public Students getById(int id) {
		
		return Studentrepository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		
		Studentrepository.deleteById(id);
		
	}
	
	

}
