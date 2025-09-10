package com.example.Service;

import com.example.Binding.ConsellorDto;
import com.example.Binding.DashboardResponseDto;
import com.example.Binding.EnqFilterDto;
import com.example.Binding.EnquiryDto;
import com.example.Entity.Consellor;

import java.util.List;

public interface ConsellorService {

    public ConsellorDto login(ConsellorDto consellorDto);

    public boolean uniqueEmail(String email);

    public Consellor register(ConsellorDto consellorDto);

}
