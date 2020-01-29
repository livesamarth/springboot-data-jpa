package com.example.jpademo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.jpademo.entity.State;

@Repository
public interface StateRepository extends JpaRepository<State, Long>{

}
