package com.example.Service;

import com.example.Binding.DashboardResponseDto;
import com.example.Binding.EnqFilterDto;
import com.example.Binding.EnquiryDto;
import com.example.Entity.Enquiry;
import com.example.Repository.EnquiryRepo;

import java.util.List;

public interface EnquiryService {

    public DashboardResponseDto viewDasboard(Integer consellor_id);

    // make own
    public Enquiry addEnquiry(EnquiryDto enquiryDto, Integer consellor_id);

    public List<EnquiryDto> viewEnquiry(Integer consellor_id);
    public List<EnquiryDto> filterEnquiry(EnqFilterDto enqFilterDto, Integer consellor_id);

    public EnquiryDto editGetEnquiryById(Integer enq_id);
}
