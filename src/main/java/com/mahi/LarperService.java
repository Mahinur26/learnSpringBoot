package com.mahi;

import org.springframework.stereotype.Service;

@Service 
public class LarperService {
    
    private LarperRepository LarperRepository;

    //Constructor
    public LarperService(LarperRepository LarperRepository){
        this.LarperRepository = LarperRepository;
    }

    
}
