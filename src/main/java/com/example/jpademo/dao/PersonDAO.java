package com.example.jpademo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.jpademo.entity.Person;

@Repository
public interface PersonDAO extends JpaRepository<Person, Integer>{
	

}
