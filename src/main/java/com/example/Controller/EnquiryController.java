package com.example.Controller;

import com.example.Binding.EnqFilterDto;
import com.example.Binding.EnquiryDto;
import com.example.Entity.Consellor;
import com.example.Entity.Enquiry;
import com.example.Service.ConsellorService;
import com.example.Service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @Autowired
    private ConsellorService consellorService;

    @GetMapping("/enquiry-page")
    private String enquiryIndex(Model model){
        model.addAttribute("enquiry", new EnquiryDto());
        return "add-enquiry";

    }
    @PostMapping("/add-enquiry")
    private String addEnnquiry(HttpServletRequest req, @ModelAttribute("enquiry") EnquiryDto enquiry,
                               Model model){


        HttpSession session = req.getSession(false);
    Integer conId =(Integer) session.getAttribute("consellorId");

        Enquiry enquiry1 = enquiryService.addEnquiry(enquiry, conId);
        model.addAttribute("smsg","Enquiry saved");
        return "add-enquiry";

    }

    @GetMapping("/ViewAll")
    private String getAllEnquiry(HttpServletRequest req , Model  model){

        HttpSession session = req.getSession(false);
       Integer consellorId = (Integer) session.getAttribute("consellorId");

        List<EnquiryDto> enquiryDtos = enquiryService.viewEnquiry(consellorId);
        model.addAttribute("enquirylist", enquiryDtos);
        return "view";


    }
    @GetMapping("/editEnquiry")
    public String editEnquiry(@RequestParam("enqId") Integer enqId, Model model){

        EnquiryDto enquiryDto = enquiryService.editGetEnquiryById(enqId);
        model.addAttribute("enquiry",enquiryDto);
        return "add-enquiry";

    }



}
