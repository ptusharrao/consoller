package com.example.Repository;

import com.example.Binding.EnquiryDto;
import com.example.Entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {

     List<Enquiry> findByConsellorConsellorId(Integer counsellorId);
}
