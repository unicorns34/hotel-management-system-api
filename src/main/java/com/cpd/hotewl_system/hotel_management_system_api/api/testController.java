package com.cpd.hotewl_system.hotel_management_system_api.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//http://localhost:8081/hotel-management/api/v1/test/check

@RestController
@RequestMapping("/hotel-management/api/v1/test")
public class testController {
    @GetMapping("/check")
     public String TestController(){
         return "connected!.";
     }
}
