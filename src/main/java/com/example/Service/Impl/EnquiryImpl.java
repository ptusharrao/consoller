package com.example.Service.Impl;

import com.example.Binding.DashboardResponseDto;
import com.example.Binding.EnqFilterDto;
import com.example.Binding.EnquiryDto;
import com.example.Entity.Consellor;
import com.example.Entity.Enquiry;
import com.example.Repository.ConsellorRepo;
import com.example.Repository.EnquiryRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EnquiryImpl implements com.example.Service.EnquiryService {

    @Autowired
    private EnquiryRepo enquiryRepo;

    @Autowired
    private ConsellorRepo consellorRepo;


    @Override
    public DashboardResponseDto viewDasboard(Integer consellorId) {
        List<Enquiry> enquiryList = enquiryRepo.findByConsellorConsellorId(consellorId);

       DashboardResponseDto enqDto = new DashboardResponseDto();

// using without stream
//       int openCnt = 0;
//       int enrolledCnt=0;
//       int lostCnt=0;
//
//       for(Enquiry entity : enquiryList) {
//           if (entity.getEnqStatus().equals("Open")) {
//               openCnt ++;
//           } else if (entity.getEnqStatus().equals("Enrolled")) {
//               enrolledCnt++;
//           } else if (entity.getEnqStatus().equals("Lost")) {
//               lostCnt++;
//           }
//
//       }





        int open = enquiryList.stream().filter(e -> e.getEnqStatus().
                equals("Open")).collect(Collectors.toList()).size();



        int enrolled = enquiryList.stream().filter(e -> e.getEnqStatus().
                equals("Enrolled")).collect(Collectors.toList()).size();


        int lost = enquiryList.stream().filter(e -> e.getEnqStatus().
                equals("Lost")).collect(Collectors.toList()).size();


        enqDto.setTotalEnqCnt(enquiryList.size());
        enqDto.setOpenEnqCnt(open);
        enqDto.setEnrolledEnqCnt(enrolled);
        enqDto.setLostEnqCnt(lost);




        return enqDto;


    }

    @Override
    public Enquiry addEnquiry(EnquiryDto enquiryDto, Integer consellorId) {
//


        Enquiry enqEntity = new Enquiry();
        BeanUtils.copyProperties(enquiryDto,enqEntity);

        Optional<Consellor> byId= consellorRepo.findById(consellorId);

        if(byId.isPresent()){
           Consellor consellor = byId.get();
           enqEntity.setConsellor(consellor);
       }
        return enquiryRepo.save(enqEntity);

    }

    @Override
    public List<EnquiryDto> viewEnquiry(Integer consellorId) {
        List<EnquiryDto> enq = new ArrayList<>();
        List<Enquiry> entitylst = enquiryRepo.findByConsellorConsellorId(consellorId);
        for(Enquiry entity : entitylst) {
            EnquiryDto dto = new EnquiryDto();
            BeanUtils.copyProperties(entity, dto);
            enq.add(dto);
        }
        return enq;
    }

    @Override
    public List<EnquiryDto> filterEnquiry(EnqFilterDto enqFilterDto, Integer consellorId) {

        Enquiry entityEnq = new Enquiry();

        if(enqFilterDto.getEnqStatus()!=null && !enqFilterDto.getEnqStatus().equals("")) {
            entityEnq.setEnqStatus(enqFilterDto.getEnqStatus());
        }

           if(enqFilterDto.getClassMode()!=null && !enqFilterDto.getClassMode().equals("")){
           entityEnq.setClassMode(enqFilterDto.getClassMode());
        }
           if(enqFilterDto.getCourse()!=null && enqFilterDto.getCourse().equals("")){
            entityEnq.setCourse(enqFilterDto.getCourse());

           }

        Consellor consellor = new Consellor();
        consellor.setConsellorId(consellorId);
        entityEnq.setConsellor(consellor);

        Example<Enquiry> of = Example.of(entityEnq);
        List<Enquiry> allEnq = enquiryRepo.findAll(of);
        List<EnquiryDto> enqDto = new ArrayList<>();
        for(Enquiry enq : allEnq){
            EnquiryDto dto = new EnquiryDto();
            BeanUtils.copyProperties(enq , dto);
            enqDto.add(dto);
        }


        return enqDto;
    }

    @Override
    public EnquiryDto editGetEnquiryById(Integer enqId) {
        Optional<Enquiry> byId = enquiryRepo.findById(enqId);

        if(byId.isPresent()){
            Enquiry enquiry = byId.get();
            EnquiryDto dto = new EnquiryDto();
            BeanUtils.copyProperties(enquiry,dto);
            return dto;
        }
        return null;
    }
}
