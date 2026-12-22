package com.mahi;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
// Defining the path for the controller
@RequestMapping ("api/v1/Larper")
public class LarperController {
    // Use "Get"Mapping for GET requests
    @GetMapping("/getLarpers")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    public List<Larper> getLarpers(){
        return List.of( 
            new Larper(1, "Sigma", false),
            new Larper(2, "Mahi", true)
        );
    }
}
