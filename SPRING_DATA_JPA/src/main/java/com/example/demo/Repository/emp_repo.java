package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Entity.book3;

public interface emp_repo  extends JpaRepository<book3, String>{

	@Query(value = "SELECT * FROM book3  WHERE fullname LIKE CONCAT('%',?1)  ",nativeQuery = true)
	 public List<book3> getAll(String d);
	 
	 @Query(value = "SELECT COUNT(*) FROM book3 WHERE fullname LIKE CONCAT('%',?1 ) ",nativeQuery = true)
	 public Integer getTotal(String query);
	 
}
