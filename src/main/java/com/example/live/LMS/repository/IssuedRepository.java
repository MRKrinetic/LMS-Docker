package com.example.live.LMS.repository;

import com.example.live.LMS.entity.Issued;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssuedRepository extends JpaRepository<Issued, Long> {
    List<Issued> findByBook_Isbn(String isbn);

}
