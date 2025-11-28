package com.example.jpademo.repo;

import com.example.jpademo.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface stuRepo extends JpaRepository<Students,Integer> {

    List<Students> findByTech(String Tech);

    @Query(nativeQuery = true, value = "select * from students Where name=:name and tech=:tech")
    List<Students> findBynameAndTech(@Param("name") String name, @Param("tech") String tech);


}