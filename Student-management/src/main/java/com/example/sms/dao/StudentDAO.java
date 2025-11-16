package com.example.sms.dao;

import java.util.*;

import com.example.sms.model.Student;

public interface StudentDAO {
	public abstract Student save(Student s);
	public abstract Optional<Student> findById(int id);
	public abstract boolean update(Student s);
	public abstract boolean deleteById(int id);
	public abstract List<Student> findAll();
}
