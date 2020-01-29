package com.example.jpademo.entity;

import java.util.Date;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
@Table(name = "Person")
public class Person {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	int id;
	
	@Embedded Name fullName;
	Date dateOfBirth;
	
	public Person(Name name, Date dateOfBirth) {
		this.fullName = name;
		this.dateOfBirth = dateOfBirth;
	}
	
}
