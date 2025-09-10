package com.example.Controller;

import com.example.Binding.ConsellorDto;

import com.example.Binding.DashboardResponseDto;
import com.example.Entity.Consellor;
import com.example.Service.ConsellorService;
import com.example.Service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConsellorController {

    @Autowired
    ConsellorService consellorService;

    @Autowired
    EnquiryService enquiryService;

    @GetMapping("/")
    public String index(Model model){

        ConsellorDto cdto = new ConsellorDto();
               model.addAttribute("consellor",cdto);
                return "index";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest req, Model model){

        HttpSession session = req.getSession(false);
        session.invalidate();

        model.addAttribute("consellor", new ConsellorDto());
        return "index";

    }
    @PostMapping("/login")
    public String handelLogin(HttpServletRequest req, ConsellorDto dto , Model model){
        ConsellorDto consellor = consellorService.login(dto);

        if(consellor == null){
            model.addAttribute("emsg","invalid credential");

            //binding object(for reload the same page)
            ConsellorDto cdto = new ConsellorDto();
            model.addAttribute("consellor",cdto);
            return "index"; // Return to the login page on failure

        }else{
            Integer consellorId = consellor.getconsellorId();
            System.out.println(consellor.toString()+"consellor ...Controller...= "+consellorId);
            // store the consellorid in http session obj
            HttpSession session = req.getSession(true);
            session.setAttribute("consellorId",consellorId);
            model.addAttribute("consellorId", consellorId);

            DashboardResponseDto dashboardResponseDto = enquiryService.viewDasboard(consellorId);
            model.addAttribute("dashboardDto", dashboardResponseDto);
            //System.out.println("Controller Response == "+dashboardResponseDto.toString());
            return "dashboard";
        }
    }

    @GetMapping("/register")
    public String register(Model model){

        model.addAttribute("consellor", new ConsellorDto());
        return "register";

    }

    @PostMapping("/register")
    public String handelRegister(@ModelAttribute("consellor") ConsellorDto dto , Model model){

        boolean unique = consellorService.uniqueEmail(dto.getEmail());

        if(unique) {
            Consellor register = consellorService.register(dto);

//            //Binding obj
//            model.addAttribute("consellor", new ConsellorDto());
//            return "register";

        }else{
         model.addAttribute("emsg", "enter the unique mail ID");
        }

           return "register";
    }

    @GetMapping("/Home")
    public String viewDashboard(HttpServletRequest req , Model model){

        HttpSession session = req.getSession(false);
       Integer conId=(Integer) session.getAttribute("consellorId");
       System.out.println("view-dashboard....."+conId);

        DashboardResponseDto dashboardResponseDto = enquiryService.viewDasboard(conId);
        model.addAttribute("dashboardDto", dashboardResponseDto);
        //System.out.println("Controller Response == "+dashboardResponseDto.toString());
        return "dashboard";
    }
}
