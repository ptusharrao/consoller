package com.example.Service.Impl;

import com.example.Binding.ConsellorDto;
import com.example.Entity.Consellor;
import com.example.Repository.ConsellorRepo;
import com.example.Service.ConsellorService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsellorImpl implements ConsellorService {

    @Autowired
    private ConsellorRepo consellorRepo;


    @Override
    public ConsellorDto login(ConsellorDto consellorDto) {
        Consellor entity = consellorRepo.findByEmailAndPwd(consellorDto.getEmail(), consellorDto.getPwd());
           if(entity!=null){

               ConsellorDto dto = new ConsellorDto();
               BeanUtils.copyProperties(entity,dto);
               return dto;

           }

        return null;
    }

    @Override
    public boolean uniqueEmail(String email) {
        Consellor uniqueEmail = consellorRepo.findByEmail(email);

       return uniqueEmail==null;
    }


    @Override
    public Consellor register(ConsellorDto consellorDto) {

       Consellor entity = new Consellor();
       BeanUtils.copyProperties(consellorDto,entity);

        Consellor saveEntity = consellorRepo.save(entity);

        return saveEntity;


    }
}
